package com.edu.user.domain;
import jakarta.persistence.*;
import lombok.*;
import java.time.*;

@Entity @Table(name = "users")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(unique = true, nullable = true)
  private String email; // nullable for CHILD

  private String passwordHash; // BCrypt
  private String name;

  @Column(nullable = false)
  private String role; // PARENT, CHILD, INDIVIDUAL, ADMIN

  private Long parentId; // for CHILD
  private String status; // ACTIVE, PENDING_VERIFICATION
  private LocalDateTime createdAt;
}
