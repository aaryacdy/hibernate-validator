package com.arya.hibernatevalidator.controller;

import com.arya.hibernatevalidator.dto.request.UserRequest;
import com.arya.hibernatevalidator.dto.response.UserResponse;
import com.arya.hibernatevalidator.service.UserService;
import com.arya.hibernatevalidator.util.Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;


    @PostMapping("/save")
    @ResponseStatus(HttpStatus.CREATED)
    public void saveUser(@RequestBody UserRequest userRequest) {
        userService.saveUser(userRequest);
    }

    @PostMapping("/save/v2")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Response> saveUserV2(@RequestBody UserRequest userRequest) {
        Response response = userService.saveUserV2(userRequest);
        if (response.isSuccess()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<UserResponse> getAllUsers() {
        return userService.getAllUsers();
    }
}
