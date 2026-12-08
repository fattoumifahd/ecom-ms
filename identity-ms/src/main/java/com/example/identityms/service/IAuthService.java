package com.example.identityms.service;

import com.example.identityms.payload.request.AuthenticationRequest;
import com.example.identityms.payload.request.RegisterRequest;
import com.example.identityms.payload.response.AuthenticationResponse;

public interface IAuthService {
    public AuthenticationResponse authenticate(AuthenticationRequest request);
    public void register (RegisterRequest registerRequest);
    

}
