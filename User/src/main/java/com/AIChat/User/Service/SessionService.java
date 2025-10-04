package com.AIChat.User.Service;

import com.AIChat.User.Model.SessionModel;
import com.AIChat.User.Repository.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SessionService {
    private final SessionRepository sessionRepository;

    public SessionModel createSession(String userId, String refreshToken, long ttlMillis) {
        String hash = BCrypt.hashpw(refreshToken, BCrypt.gensalt());
        SessionModel session = SessionModel.builder()
                .user_id(userId)
                .refresh_token_hash(hash)
                .expires_at(LocalDateTime.now().plus(Duration.ofMillis(ttlMillis)))
                .build();
        return sessionRepository.save(session);
    }

    public Optional<SessionModel> validateRefreshToken(String refreshToken) {
        return sessionRepository.findAll().stream()
                .filter(s -> !s.isRevoked() && BCrypt.checkpw(refreshToken, s.getRefresh_token_hash()))
                .findFirst();
    }

    public void revokeSession(SessionModel sessionModel) {
        sessionModel.setRevoked(true);
        sessionRepository.save(sessionModel);
    }

    public void revokeAll(String userId) {
        List<SessionModel> sessions = sessionRepository.findByUserId(userId);
        for (SessionModel s : sessions) {
            s.setRevoked(true);
        }
        sessionRepository.saveAll(sessions);
    }
}
