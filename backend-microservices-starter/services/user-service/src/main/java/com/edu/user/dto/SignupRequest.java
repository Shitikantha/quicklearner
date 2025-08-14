package com.edu.user.dto;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class SignupRequest {
  @NotBlank
  private String accountType; // PARENT | INDIVIDUAL | INSTITUTIONAL_ADMIN

  @Email(message = "Invalid email")
  private String email; // optional for CHILD

  @Size(min = 8)
  private String password;

  @NotBlank
  private String name;

  private List<ChildRequest> children; // for PARENT
  private String institutionName;      // for INSTITUTIONAL_ADMIN
}

@Data @NoArgsConstructor @AllArgsConstructor
class ChildRequest { private String name; private Integer age; }
