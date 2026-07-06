package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class User {
    private String id;
    private String ref;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String phone;
    private UserStatus status;


}