package com.arya.hibernatevalidator.service.serviceimpl;

import com.arya.hibernatevalidator.domain.User;
import com.arya.hibernatevalidator.dto.request.UserRequest;
import com.arya.hibernatevalidator.dto.response.UserResponse;
import com.arya.hibernatevalidator.repository.UserRepository;
import com.arya.hibernatevalidator.service.UserService;
import com.arya.hibernatevalidator.util.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public void saveUser(UserRequest userRequest) {
        var uuid = UUID.randomUUID().toString();
        var user = User.builder()
                .uniqueId(uuid)
                .name(userRequest.getName())
                .address(userRequest.getAddress())
                .phoneNo(userRequest.getPhoneNo())
                .college(userRequest.getCollege())
                .email(userRequest.getEmail())
                .username(userRequest.getUsername())
                .build();

        userRepository.save(user);
    }

    @Transactional
    @Override
    public Response saveUserV2(UserRequest userRequest) {
        var email = userRequest.getEmail();
        if (isEmailUnique(email)) {
            return Response.builder()
                    .message("Email already exists.")
                    .success(false)
                    .build();
        }

        var username = userRequest.getUsername();
        if (userRepository.existsByUsername(username)) {
            return Response.builder()
                    .message("Username already exists.")
                    .success(false)
                    .build();
        }

        try {
            var uuid = UUID.randomUUID().toString();
            var user = User.builder()
                    .uniqueId(uuid)
                    .name(userRequest.getName())
                    .address(userRequest.getAddress())
                    .phoneNo(userRequest.getPhoneNo())
                    .college(userRequest.getCollege())
                    .email(userRequest.getEmail())
                    .username(userRequest.getUsername())
                    .build();
            userRepository.save(user);
            return Response.builder()
                    .message("User saved successfully.")
                    .success(true)
                    .build();
        } catch (DataIntegrityViolationException e) {
            // Handle data integrity violation (e.g., duplicate key) gracefully
            return Response.builder()
                    .message("Failed to save user. Data integrity violation.")
                    .success(false)
                    .build();
        } catch (Exception e) {
            // Handle other exceptions gracefully
            return Response.builder()
                    .message("Failed to save user.")
                    .success(false)
                    .build();
        }
    }

    @Override
    public List<UserResponse> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream().map(this::mapToUserResponse).toList();
    }

    public UserResponse mapToUserResponse(User user) {
        return UserResponse.builder()
                .uniqueId(user.getUniqueId())
                .name(user.getName())
                .address(user.getAddress())
                .phoneNo(user.getPhoneNo())
                .college(user.getCollege())
                .email(user.getEmail())
                .username(user.getUsername())
                .build();
    }

    @Override
    public boolean isEmailUnique(String email) {
        return userRepository.existsByEmail(email);
    }
}
