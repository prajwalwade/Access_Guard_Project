package com.accessGuard.services;

import com.accessGuard.entity.User;
import com.accessGuard.payloads.LoginDto;

public interface UserService {
    User userSignIn(User user);

    String verifyUserSignIn(LoginDto loginDto);
}
