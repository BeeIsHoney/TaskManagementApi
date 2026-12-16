package org.example.testmanagementapi.config;

import lombok.RequiredArgsConstructor;
import org.example.testmanagementapi.dao.AppUserDao;
import org.example.testmanagementapi.entity.AppUser;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final AppUserDao userDao;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        AppUser user = userDao.findByUserName(username).orElseThrow(() ->  new UsernameNotFoundException("Can't find userName"));

        return User.withUsername(user.getUserName())
                .password(user.getPassword())
                .roles(user.getRole().name())
                .disabled(!Boolean.TRUE.equals(user.getEnabled()))
                .build();
    }
}
