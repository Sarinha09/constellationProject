package com.constellation.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity //essa classe representa uma tabela no banco
@Table(name = "users") //tabela do postgree
@Getter 
@Setter 
@NoArgsConstructor 
public class User {

    @Id //chave primeira
    @GeneratedValue(strategy = GenerationType.IDENTITY)//big serial postgress
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;
    
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate(){
        this.createdAt = LocalDateTime.now();
    }

    @Column(name = "display_name", length = 100)
    private String displayName;

    @Column(length = 150)
    private String modifier;

    @Column(columnDefinition = "TEXT")
    private String bio;

    @Column(name = "avatar_url", length = 500)
    private String avatarUrl;

    @Column(name = "banner_url", length = 500)
    private String bannerUrl;

    @Column(name = "theme_color", length = 20)
    private String themeColor = "#B9A6FF";

    @Column(name = "is_library_private")
    private Boolean isLibraryPrivate = false;

}
