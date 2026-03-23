package com.swiftserve.service;


import com.swiftserve.dto.request.CreateUserRequest;
import com.swiftserve.dto.response.CreateUserResponse;
import com.swiftserve.entity.UserDetails;

public interface UserService {

    CreateUserResponse createUser(CreateUserRequest createUserRequest);

    UserDetails getUserById(Long userId) throws Exception;
}
