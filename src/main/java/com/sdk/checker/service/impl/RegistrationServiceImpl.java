package com.sdk.checker.service.impl;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.sdk.checker.domain.Provider;
import com.sdk.checker.domain.Status;
import com.sdk.checker.dto.request.UserPayload;
import com.sdk.checker.service.RegistrationService;
import com.sdk.checker.repository.ProviderRepository;
import lombok.RequiredArgsConstructor;
import com.sdk.checker.domain.Role;

@Service
@RequiredArgsConstructor
public class RegistrationServiceImpl implements RegistrationService {

    private final ProviderRepository providerRepository;
    
    @Override
    public Provider registerUser(UserPayload userPayload) {
        String password = userPayload.getPassword();

        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String hashedPassword = passwordEncoder.encode(password);

        Provider provider = new Provider();
        provider.setFullName(userPayload.getUsername());
        provider.setEmail(userPayload.getEmail());
        provider.setPassword(hashedPassword);
        provider.setStatus(Status.PENDING_CHECK);
        provider.setRole(Role.PROVIDER);
        Provider savedProvider = providerRepository.save(provider);

        return savedProvider;
    }
}
