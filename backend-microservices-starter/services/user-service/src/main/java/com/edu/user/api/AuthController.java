package com.edu.user.api;
import com.edu.user.dto.*;
import com.edu.user.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
  private final AuthService authService;

  @PostMapping("/signup")
  public ResponseEntity<SignupResponse> signup(@RequestBody @Validated SignupRequest req) {
    var res = authService.signup(req);
    return ResponseEntity.status(HttpStatus.CREATED).body(res);
  }
}
