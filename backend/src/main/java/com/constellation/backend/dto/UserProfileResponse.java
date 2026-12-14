package com.constellation.backend.dto;

import com.constellation.backend.model.User;

import java.time.LocalDateTime;

public record UserProfileResponse(
    Long id,
    String username,
    String displayName,
    String modifier,
    String bio,
    String avatarUrl,
    String bannerUrl,
    String themeColor,
    Boolean isLibraryPrivate,
    LocalDateTime createdAt
) {
    public static UserProfileResponse from(User user) {
        return new UserProfileResponse(
            user.getId(),
            user.getUsername(),
            user.getDisplayName(),
            user.getModifier(),
            user.getBio(),
            user.getAvatarUrl(),
            user.getBannerUrl(),
            user.getThemeColor(),
            user.getIsLibraryPrivate(),
            user.getCreatedAt()
        );
    }
}