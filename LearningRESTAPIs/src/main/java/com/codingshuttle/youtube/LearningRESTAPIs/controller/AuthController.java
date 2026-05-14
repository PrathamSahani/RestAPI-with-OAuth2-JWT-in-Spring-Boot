package com.codingshuttle.youtube.LearningRESTAPIs.controller;


import com.codingshuttle.youtube.LearningRESTAPIs.dto.LoginRequestDto;
import com.codingshuttle.youtube.LearningRESTAPIs.dto.LoginResponseDto;
import com.codingshuttle.youtube.LearningRESTAPIs.dto.SignupRequestDto;
import com.codingshuttle.youtube.LearningRESTAPIs.dto.SignupResponseDto;
import com.codingshuttle.youtube.LearningRESTAPIs.security.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.ok(authService.login(loginRequestDto));

    }
    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody SignupRequestDto signupRequestDto) {
        return ResponseEntity.ok(authService.signup(signupRequestDto));
    }
}
