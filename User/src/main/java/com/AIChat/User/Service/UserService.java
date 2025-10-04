package com.AIChat.User.Service;

import com.AIChat.User.DTO.UserRequest;
import com.AIChat.User.DTO.UserResponse;
import com.AIChat.User.Model.UserModel;
import com.AIChat.User.Repository.UserRepository;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    public ResponseEntity<?> createUser(UserRequest userRequest){
        UserModel userModel = UserModel.builder()
                .id(userRequest.id())
                .password(userRequest.password())
                .created_at(userRequest.created_at())
                .updated_at(userRequest.updated_at())
                .username(userRequest.username())
                .build();
        userRepository.save(userModel);
        return ResponseEntity.ok(userModel);
    }
    public UserResponse getUserById(String userId){
        Optional<UserModel> userModel = userRepository.findById(userId);
        if(userModel.isEmpty()){
            throw new RuntimeException("User not found with given id: "+userId);
        }
        UserResponse userResponse = UserResponse.builder()
                .id(userModel.get().getId())
                .created_at(userModel.get().getCreated_at())
                .password(userModel.get().getPassword())
                .username(userModel.get().getUsername())
                .updated_at(userModel.get().getUpdated_at())
                .build();
        return userResponse;
    }
    public ResponseEntity<?> updateUser(String userId, Map<String,Object> updates){
        Optional<UserModel> userModel = userRepository.findById(userId);
        if(userModel.isEmpty()){
            throw new RuntimeException("User not found with given id: "+userId);
        }
        UserModel existingUser = userModel.get();
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        updates.forEach((key,value) -> {
                    switch (key){
                        case "username":
                            existingUser.setUsername((String) value);
                            break;
                        case "password":
                            existingUser.setPassword((String) value);
                    }
                });
        UserModel updatedUser = userRepository.save(existingUser);
        return ResponseEntity.ok(updatedUser);
    }
    public ResponseEntity<UserModel> validateUser(String username, String password){
        Optional<UserModel> userModel = userRepository.findByUsername(username);
        if(userModel.isEmpty()){
            throw new RuntimeException("User not found with given username: "+username);
        }
        UserModel existingUser = userModel.get();
        if(!password.equals(existingUser.getPassword())){
            throw new RuntimeException("invalid password");
        }
        return ResponseEntity.ok(existingUser);
    }
    public ResponseEntity<UserModel> signupUser(String username, String password){
        UserModel userModel = UserModel.builder()
                .username(username)
                .password(password)
                .build();
        return ResponseEntity.ok(userModel);
    }
}
