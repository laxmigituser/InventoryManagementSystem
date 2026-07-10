package com.lns.inventory.service;

import com.lns.inventory.dto.request.LoginRequestDTO;
import com.lns.inventory.dto.request.RegisterRequestDTO;
import com.lns.inventory.dto.response.AuthResponseDTO;
import com.lns.inventory.entity.User;
import com.lns.inventory.exception.InvalidCredentialsException;
import com.lns.inventory.exception.UsernameAlreadyExistsException;
import com.lns.inventory.mapper.UserMapper;
import com.lns.inventory.repository.UserRepository;
import com.lns.inventory.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    public void register(RegisterRequestDTO request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new UsernameAlreadyExistsException(
                    request.getUsername());
        }

        User user = UserMapper.toEntity(request);

        user.setPassword(
                passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);
    }

    public AuthResponseDTO login(LoginRequestDTO request) {

        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()));

        } catch (AuthenticationException ex) {
            throw new InvalidCredentialsException();
        }

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(InvalidCredentialsException::new);

        String token = jwtService.generateToken(user.getUsername());

        return AuthResponseDTO.builder()
                .token(token)
                .expiresIn(86400L)
                .build();
    }
}