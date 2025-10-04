package com.AIChat.User.DTO;

import java.time.LocalDateTime;

public record UserRequest(String id, String username, String password, LocalDateTime created_at,LocalDateTime updated_at) {
}
