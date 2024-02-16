package com.arya.hibernatevalidator.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private String uniqueId;
    private String name;

    private String address;

    private String phoneNo;

    private String college;

    private String email;

    private String username;
}
