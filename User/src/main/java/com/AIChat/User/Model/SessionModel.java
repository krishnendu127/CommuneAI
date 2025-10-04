package com.AIChat.User.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SessionModel {
    String session_id;
    String user_id;
    String refresh_token_hash;
    String device_info;
    LocalDateTime expires_at;
    boolean revoked;
}
