package com.example.UserService.services;

import com.example.UserService.models.Token;
import com.example.UserService.models.User;

public interface UserService {

    public User signup(String name , String email , String password);

    public Token login(String email , String password);

    public User validate(String token);

    public void logout(String token);
}

