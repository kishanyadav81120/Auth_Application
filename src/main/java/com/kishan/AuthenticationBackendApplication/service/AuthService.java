package com.kishan.AuthenticationBackendApplication.service;

import com.kishan.AuthenticationBackendApplication.DTO.UserDto;

public interface AuthService
{
    UserDto registerUser(UserDto userDto);
}
