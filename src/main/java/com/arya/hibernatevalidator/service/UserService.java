package com.arya.hibernatevalidator.service;

import com.arya.hibernatevalidator.dto.request.UserRequest;
import com.arya.hibernatevalidator.dto.response.UserResponse;
import com.arya.hibernatevalidator.util.Response;

import java.util.List;
import java.util.UUID;

public interface UserService{

    void saveUser(UserRequest userRequest);

    Response saveUserV2(UserRequest userRequest);


    List<UserResponse> getAllUsers();

    boolean isEmailUnique(String email);
}
