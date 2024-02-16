package com.arya.hibernatevalidator.domain;

import com.arya.hibernatevalidator.annotation.UniqueEmail;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "tbl_user")
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //to store uuid
    @NotNull(message = "Please enter your unique ID.")
    @NotEmpty(message = "Please enter your unique ID.")
    private String uniqueId;

    @NotNull(message = "Please enter your name.")
    @Size(max = 20, min = 3, message = "Invalid name. Size should be between 3 to 20.")
    @NotEmpty(message = "Please enter your name.")
    private String name;

    @NotNull(message = "Please enter your address.")
    @Size(max = 20, min = 3, message = "Invalid address. Size should be between 3 to 20.")
    @NotEmpty(message = "Please enter your address.")
    private String address;

    @NotNull(message = "Please enter your phone number.")
    @Size(min = 6, max = 10, message = "Phone number should be between 6 and 10")
    @Column(unique = true)
    private String phoneNo;

    @NotNull(message = "Please enter your college name.")
    @Size(max = 100, min = 3, message = "Invalid college name. Size should be between 3 to 20.")
    private String college;

    @NotNull
    @Email
    @NotEmpty
//    @UniqueEmail
    @Column(unique = true)
    private String email;

    @NotNull(message = "Please enter your username.")
    @NotEmpty(message = "Please enter your username.")
    @Pattern(regexp = "^[A-Za-z0-9]+$")
    @Column(unique = true)
    private String username;
}
