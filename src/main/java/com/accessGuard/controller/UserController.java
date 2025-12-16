package com.accessGuard.controller;

import com.accessGuard.entity.User;
import com.accessGuard.payloads.LoginDto;
import com.accessGuard.services.UserService;
import com.accessGuard.services.UserServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class UserController {
    private UserService userService;

    public UserController(UserServiceImpl userService) {
        this.userService = userService;
    }
    @PostMapping("/signUp")
    public ResponseEntity<Object>createUserSignIn(@RequestBody User user){
        User savedUser = userService.userSignIn(user);
        return new ResponseEntity<>("User Saved Successfully", HttpStatus.CREATED);
    }
    @PostMapping("/signIn")
    public ResponseEntity<Object>userSignIn(@RequestBody LoginDto loginDto){
        String jwtToken = userService.verifyUserSignIn(loginDto);
        if (jwtToken!=null){
            return new ResponseEntity<>(jwtToken,HttpStatus.OK);
        }
        return new ResponseEntity<>("Invalid",HttpStatus.UNAUTHORIZED);

    }
}
