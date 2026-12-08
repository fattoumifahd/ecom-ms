package com.example.identityms.service.impl;

import com.example.identityms.exception.AuthenticationException;
import com.example.identityms.exception.EmailExistsException;
import com.example.identityms.exception.UserNotFoundException;
import com.example.identityms.model.Role;
import com.example.identityms.model.User;
import com.example.identityms.model.enums.UserRole;
import com.example.identityms.model.enums.UserStatus;
import com.example.identityms.payload.request.AuthenticationRequest;
import com.example.identityms.payload.request.RegisterRequest;
import com.example.identityms.payload.response.AuthenticationResponse;
import com.example.identityms.repo.RoleRepo;
import com.example.identityms.repo.UserRepo;
import com.example.identityms.service.IAuthService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bouncycastle.util.Exceptions;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService implements IAuthService {

    @Autowired
    private PasswordEncoder encoder;
    @Autowired
    private ModelMapper mapper;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private RoleRepo roleRepo;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private static final Logger LOG =  LoggerFactory.getLogger(AuthService.class);

    @Override
    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        User user = userRepo.findByEmail(request.getEmail()).orElseThrow(AuthenticationException::new);
        if (!encoder.matches(request.getPassword(), user.getPassword())) throw new AuthenticationException();
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", user.getRole().getName());

        return AuthenticationResponse.builder()
                .accessToken(jwtService.generateToken(claims, user))
                .refreshToken(refreshTokenService.generateRefreshToken(user.getId()).getToken())
                .build();

    }

    @Override
    public void register(RegisterRequest registerRequest) {
        if (userRepo.findByEmail(registerRequest.getEmail()).isPresent())
            throw new EmailExistsException();
        User user = mapper.map(registerRequest, User.class);
        user.setPassword(encoder.encode(registerRequest.getPassword()));
        user.setStatus(UserStatus.ACTIVE);
        user.setRole(roleRepo.findByName(UserRole.USER));
        user.setCreatedAt(LocalDateTime.now());

        userRepo.save(user);
    }


    public void registerStaff(RegisterRequest registerRequest) {
//        if (userRepo.existsByEmail(registerRequest.getEmail())) throw new EmailExistsException();
        User user = mapper.map(registerRequest, User.class);
        user.setPassword(encoder.encode(registerRequest.getPassword()));
        user.setStatus(UserStatus.INACTIVE);
        user.setCreatedAt(LocalDateTime.now());
        LOG.info("return statement of role {}",roleRepo.findByName(UserRole.SELLER).toString());
        Role role = roleRepo.findByName(UserRole.SELLER);
        user.setRole(role);
        userRepo.save(user);
    }
}
