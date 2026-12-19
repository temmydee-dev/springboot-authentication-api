package com.meetDotun.authBackend.service;

import com.meetDotun.authBackend.dto.ForgotPasswordRequest;
import com.meetDotun.authBackend.dto.LoginRequest;
import com.meetDotun.authBackend.dto.SignupRequest;
import com.meetDotun.authBackend.model.PasswordResetToken;
import com.meetDotun.authBackend.model.User;
import com.meetDotun.authBackend.repository.PasswordResetTokenRepository;
import com.meetDotun.authBackend.repository.UserRepository;
import com.meetDotun.authBackend.security.JwtService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.meetDotun.authBackend.dto.ResetPasswordRequest;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final PasswordResetTokenRepository tokenRepository;

    public AuthService(UserRepository userRepository,
                       JwtService jwtService, PasswordResetTokenRepository tokenRepository) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = new BCryptPasswordEncoder();
        this.tokenRepository = tokenRepository;
    }

    public void signup(SignupRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        String encryptedPassword =
                passwordEncoder.encode(request.getPassword());

        User user = new User(
                request.getEmail(),
                encryptedPassword
        );

        userRepository.save(user);
    }

    public String login(LoginRequest request){
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() ->
                new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(
            request.getPassword(), user.getPassword())){
            throw  new RuntimeException("Invalid email or password");
        }
        return jwtService.generateToken(user.getEmail());
    }

    public String forgotPassword(ForgotPasswordRequest request){
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = UUID.randomUUID().toString();

        PasswordResetToken resetToken = new PasswordResetToken(
                token, user, LocalDateTime.now().plusMinutes(15)
        );

        tokenRepository.save(resetToken);
        return token;
    }

    @Transactional
    public String resetPassword(ResetPasswordRequest request){
        PasswordResetToken resetToken = tokenRepository
                .findByToken(request.getToken())
                .orElseThrow(() ->
                        new RuntimeException("Invalid rest token"));

        // Check if token has expired
        if (resetToken.getExpiryDate().isBefore(LocalDateTime.now())){
            tokenRepository.delete(resetToken);
            throw new RuntimeException("Reset token has expired");
        }

        // Get the user associated with the token
        User user = resetToken.getUser();

        // hash the new password
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));

        // save the updated user
        userRepository.save(user);

        // delete the token to prevent resuse
        tokenRepository.deleteByUser(user);

        return "Password reset successfully!";

    }
}