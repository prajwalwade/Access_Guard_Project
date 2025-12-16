package com.accessGuard.services;

import com.accessGuard.entity.User;
import com.accessGuard.exceptions.UserExitException;
import com.accessGuard.payloads.LoginDto;
import com.accessGuard.repositories.UserRepository;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{
    private UserRepository userRepository;
    private JWTService jwtService;

    public UserServiceImpl(UserRepository userRepository, JWTService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }


    @Override
    public User userSignIn(User user) {
        Optional<User> byUsername = userRepository.findByUsername(user.getUsername());
        if (byUsername.isPresent()){
            throw new UserExitException("User Exit With This Username");
        }
        Optional<User> byEmailId = userRepository.findByEmailId(user.getEmailId());
        if (byEmailId.isPresent()){
            throw new UserExitException("User Exit With This EmailId");
        }
        String hashpw = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt(10));
        user.setPassword(hashpw);
        User savedUser = userRepository.save(user);

        return savedUser;
    }

    @Override
    public String verifyUserSignIn(LoginDto loginDto) {
        Optional<User> byUsername = userRepository.findByUsername(loginDto.getUsername());
        if (byUsername.isPresent()){
            User user = byUsername.get();
            if (BCrypt.checkpw(loginDto.getPassword(),user.getPassword())){
                return jwtService.generateToken(user.getUsername());
            }
        }
        return "User Not Present With This Username/Password";
    }
}
