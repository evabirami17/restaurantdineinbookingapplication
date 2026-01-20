package com.restaurant.service;
import com.restaurant.entity.PasswordResetToken;
import com.restaurant.entity.User;
import com.restaurant.exception.BadRequestException;
import com.restaurant.repository.PasswordResetTokenRepository;
import com.restaurant.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;
@Service

public class PasswordResetService {

    private final UserRepository userRepository;

    private final PasswordResetTokenRepository tokenRepository;

    private final PasswordEncoder passwordEncoder;

    public PasswordResetService(

            UserRepository userRepository,

            PasswordResetTokenRepository tokenRepository,

            PasswordEncoder passwordEncoder

    ) {

        this.userRepository = userRepository;

        this.tokenRepository = tokenRepository;

        this.passwordEncoder = passwordEncoder;

    }

    public void sendResetLink(String email) {

        User user = userRepository.findByEmail(email)

                .orElseThrow(() -> new BadRequestException("User not found"));

        // delete old token if exists

        tokenRepository.deleteByUserId(user.getId());

        PasswordResetToken token = new PasswordResetToken();

        token.setToken(UUID.randomUUID().toString());

        token.setUser(user);

        token.setExpiryTime(LocalDateTime.now().plusMinutes(15));

        tokenRepository.save(token);

        // Simulated email

        System.out.println("RESET TOKEN: " + token.getToken());

    }

    public void resetPassword(String tokenValue, String newPassword) {

        PasswordResetToken token = tokenRepository.findByToken(tokenValue)

                .orElseThrow(() -> new BadRequestException("Invalid token"));

        if (token.getExpiryTime().isBefore(LocalDateTime.now())) {

            throw new BadRequestException("Token expired");

        }

        User user = token.getUser();

        user.setPassword(passwordEncoder.encode(newPassword));

        userRepository.save(user);

        tokenRepository.delete(token);

    }

}
 