package com.akshay.filepipeline.service;

import com.akshay.filepipeline.entity.User;

public interface UserService {

    User registerUser(String username, String password);

    User getUserByUsername(String username);
}