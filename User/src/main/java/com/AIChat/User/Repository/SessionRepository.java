package com.AIChat.User.Repository;

import com.AIChat.User.Model.SessionModel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface SessionRepository extends MongoRepository<SessionModel,String> {
    List<SessionModel> findByUserId(String userId);
}
