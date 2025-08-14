package com.edu.user.dto;
import lombok.*;

@Data @AllArgsConstructor
public class SignupResponse {
  private Long userId;
  private String message;
}
