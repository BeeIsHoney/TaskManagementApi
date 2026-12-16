package org.example.testmanagementapi.service;

import lombok.RequiredArgsConstructor;
import org.example.testmanagementapi.dao.AppUserDao;
import org.example.testmanagementapi.dto.RegisterRequest;
import org.example.testmanagementapi.dto.UserResponse;
import org.example.testmanagementapi.entity.AppUser;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AppUserDao appUserDao;
    private final PasswordEncoder passwordEncoder;

    public UserResponse register(RegisterRequest request){
        if(appUserDao.existsByUserName(request.username())){
            throw new RuntimeException("user already exist");
        }
        if(appUserDao.existsByEmail(request.email())){
            throw new RuntimeException("email already exist");
        }
        AppUser  user = new AppUser();
        user.setUserName(request.username());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));

        AppUser savedUser = appUserDao.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getUserName(),
                savedUser.getEmail(),
                savedUser.getRole()
        );



    }
}
