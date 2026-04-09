package com.sdk.checker.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sdk.checker.dto.request.UserPayload;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.sdk.checker.domain.Provider;
import com.sdk.checker.dto.response.ProviderResponse;
import com.sdk.checker.service.RegistrationService;
import com.sdk.checker.service.ProviderService;
import lombok.RequiredArgsConstructor;
import java.net.URI;


@RestController
@RequestMapping("/api/auth/register")
@RequiredArgsConstructor
public class RegistrationController {

    private final RegistrationService registrationService;

    private final ProviderService providerService;
    
    @PostMapping
    public ResponseEntity<?> register(@RequestBody UserPayload userPayload) {

        if(providerService.findProviderByEmail(userPayload.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        
        Provider registeredProvider = registrationService.registerUser(userPayload);

        return ResponseEntity.created(URI.create("/api/providers/" + registeredProvider.getId()))
                .body(new ProviderResponse(registeredProvider.getId(), registeredProvider.getFullName()));
    }
}
