package com.sdk.checker.service;

import com.sdk.checker.domain.Provider;
import com.sdk.checker.dto.request.UserPayload;
public interface RegistrationService {
    Provider registerUser(UserPayload userPayload);
}
