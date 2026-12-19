package com.meetDotun.authBackend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

// implementing a password character validations: lenght, using special character

@Entity
@Table(name = "password_reset_token")
public class PasswordResetToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false, unique = true)
    private String token;

    @ManyToOne
    @JoinColumn(name = "userID", nullable = false)
    private User user;

    @Column(nullable = false)
    private LocalDateTime expiryDate;

    public PasswordResetToken(){}

    public PasswordResetToken(String token, User user, LocalDateTime expiryDate){
        this.token = token;
        this.user = user;
        this.expiryDate = expiryDate;
    }

    public String getToken(){
        return token;
    }

    public User getUser(){
        return user;
    }

    public LocalDateTime getExpiryDate(){
        return expiryDate;
    }
}
