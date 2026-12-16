package org.example.testmanagementapi.config;

import lombok.RequiredArgsConstructor;
import org.example.testmanagementapi.dao.AppUserDao;
import org.example.testmanagementapi.entity.AppUser;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final AppUserDao userDao;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        AppUser user = userDao.findByUserName(username)
        return null;
    }
}
