package com.sdk.checker.dto.request;

import lombok.Data;

@Data
public class UserPayload {
    private String firstName;
    private String lastName;
    private String username;
    private String email;
    private String password;
}
