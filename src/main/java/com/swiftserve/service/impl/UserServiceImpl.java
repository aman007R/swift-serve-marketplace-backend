package com.swiftserve.service.impl;

import com.swiftserve.dto.request.CreateUserRequest;
import com.swiftserve.dto.response.CreateUserResponse;
import com.swiftserve.entity.UserDetails;
import com.swiftserve.exception.ResourceNotFoundException;
import com.swiftserve.repository.UserDetailRepository;
import com.swiftserve.service.UserService;
import org.hibernate.service.spi.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserDetailRepository userRepository;

    @Autowired
    public UserServiceImpl(UserDetailRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public CreateUserResponse createUser(CreateUserRequest createUserRequest) {
        LOGGER.info("method :: {createUser} :: Request :: {}", createUserRequest);

        UserDetails userDetails = new UserDetails();
        userDetails.setFirstName(createUserRequest.getFirstName());
        userDetails.setLastName(createUserRequest.getLastName());
        userDetails.setEmail(createUserRequest.getEmail());
        userDetails.setMobileNo(createUserRequest.getMobileNo());
        userRepository.save(userDetails);

        CreateUserResponse createUserResponse = new CreateUserResponse();

        createUserResponse.setId(userDetails.getId());
        createUserResponse.setMessage("User created successfully");

        return createUserResponse;
    }

    @Override
    public UserDetails getUserById(Long userId) throws Exception {
        if (Objects.isNull(userId)){
            throw new Exception("userId can not be empty or null");
        }
        Optional<UserDetails> userDetails = userRepository.findById(userId);
        if (!userDetails.isPresent()){
            throw new ResourceNotFoundException("userDetails not found against id " + userId);
        }
        return userDetails.get();
    }
}
