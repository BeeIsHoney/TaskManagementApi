package org.example.testmanagementapi.service;

import lombok.RequiredArgsConstructor;
import org.example.testmanagementapi.dao.AppUserDao;
import org.example.testmanagementapi.entity.AppUser;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CurrentUserService {

    private final AppUserDao userDao;

    public AppUser requireUser(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            throw new AccessDeniedException("Authentication required");
        }

        return userDao.findByUserName(authentication.getName())
                .filter(user -> Boolean.TRUE.equals(user.getEnabled()))
                .orElseThrow(() -> new AccessDeniedException("User is not available"));
    }
}
