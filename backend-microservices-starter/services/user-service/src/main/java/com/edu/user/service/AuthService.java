package com.edu.user.service;
import com.edu.user.domain.*;
import com.edu.user.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;

@Service @RequiredArgsConstructor
public class AuthService {
  private final UserRepository userRepository;
  private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

  @Transactional
  public SignupResponse signup(SignupRequest req) {
    if (req.getEmail() != null && userRepository.findByEmail(req.getEmail()).isPresent()) {
      throw new IllegalArgumentException("Email already in use");
    }

    User parent = User.builder()
        .email(req.getEmail())
        .passwordHash(passwordEncoder.encode(req.getPassword()))
        .name(req.getName())
        .role(resolveRole(req.getAccountType()))
        .status("PENDING_VERIFICATION")
        .createdAt(LocalDateTime.now())
        .build();
    parent = userRepository.save(parent);

    if ("PARENT".equalsIgnoreCase(req.getAccountType()) && req.getChildren() != null) {
      for (var c : req.getChildren()) {
        User child = User.builder()
            .email(null)
            .passwordHash(null)
            .name(c.getName())
            .role("CHILD")
            .parentId(parent.getId())
            .status("ACTIVE")
            .createdAt(LocalDateTime.now())
            .build();
        userRepository.save(child);
      }
    }

    // TODO: send email verification to parent.getEmail()

    return new SignupResponse(parent.getId(), "Signup successful. Verify your email to activate.");
  }

  private String resolveRole(String accountType) {
    return switch (accountType.toUpperCase()) {
      case "PARENT" -> "PARENT";
      case "INDIVIDUAL" -> "INDIVIDUAL";
      case "INSTITUTIONAL_ADMIN" -> "ADMIN";
      default -> throw new IllegalArgumentException("Unsupported accountType");
    };
  }
}
