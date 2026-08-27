package com.example.UserService.dtos;

import com.example.UserService.models.User;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignUpResponseDto {
    private User user; // TODO: Remove user model and use email and password
}
