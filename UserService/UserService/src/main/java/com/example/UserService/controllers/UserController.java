package com.example.UserService.controllers;

import com.example.UserService.dtos.*;
import com.example.UserService.models.Token;
import com.example.UserService.models.User;
import com.example.UserService.services.UserService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping ("/users")
public class UserController     {
    private UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/signup")
    public SignUpResponseDto signup(@RequestBody SignUpRequestDto requestDto){
        User user = userService.signup(
                requestDto.getName(),
                requestDto.getEmail(),
                requestDto.getPassword()

        );
        SignUpResponseDto responseDto = new SignUpResponseDto();
        responseDto.setUser(user);
        return responseDto;
    }

    @PostMapping("/login")
    public LoginResponseDto login(@RequestBody LoginRequestDto loginRequestDto){
         Token token = userService.login(loginRequestDto.getEmail(),loginRequestDto.getPassword());
         LoginResponseDto responseDto = new LoginResponseDto();
         responseDto.setToken(token);

         return responseDto;

    }

    @PostMapping("/validate")
    public UserDto validate(@RequestHeader("Authorization") String token ){
        User user = userService.validate(token);
        return UserDto.fromUser(user);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestBody LogoutRequestDto logoutRequestDto){
         userService.logout(logoutRequestDto.getToken());
         return new ResponseEntity<>(HttpStatus.OK);
    }
}
