package com.example.identityms.controller;

import com.example.identityms.payload.request.AuthenticationRequest;
import com.example.identityms.payload.request.RegisterRequest;
import com.example.identityms.payload.request.RegisterResponse;
import com.example.identityms.payload.response.AuthenticationResponse;
import com.example.identityms.service.impl.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import oracle.net.ano.AuthenticationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest registerRequest) {
        authService.register(registerRequest);
        return new ResponseEntity<>(new RegisterResponse("User has been registered successfully"), HttpStatus.CREATED);

    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> authenticate(@RequestBody AuthenticationRequest authenticationRequest) {
        System.out.println("We are inside authenticate");
        return new ResponseEntity<>(authService.authenticate(authenticationRequest), HttpStatus.ACCEPTED);
    }

    @PostMapping("/register/staff")
    public ResponseEntity<RegisterResponse> authenticationResponse(@RequestBody RegisterRequest request) {
        authService.registerStaff(request);
        return new ResponseEntity<>(new RegisterResponse("User has been authenticated successfully"), HttpStatus.CREATED);
    }


}
