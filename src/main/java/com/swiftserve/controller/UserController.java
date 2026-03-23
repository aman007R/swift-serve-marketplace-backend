package com.swiftserve.controller;

import com.swiftserve.dto.request.CreateUserRequest;
import com.swiftserve.dto.response.CreateUserResponse;
import com.swiftserve.entity.UserDetails;
import com.swiftserve.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = {"api/user"})
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping()
    public ResponseEntity<CreateUserResponse> createUser(@Valid @RequestBody CreateUserRequest createUserRequest){
       return ResponseEntity.ok(userService.createUser(createUserRequest));
    }

    @GetMapping(path = {"/{id}"})
    public ResponseEntity<UserDetails> getUserById(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(userService.getUserById(id));
    }
}
