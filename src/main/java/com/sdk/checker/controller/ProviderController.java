package com.sdk.checker.controller;

import com.sdk.checker.domain.Provider;
import com.sdk.checker.dto.response.ProviderResponse;
import com.sdk.checker.service.ProviderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/providers")
@RequiredArgsConstructor
public class ProviderController {

    private final ProviderService providerService;

    @GetMapping("/me")
    public ResponseEntity<ProviderResponse> getMe(@AuthenticationPrincipal UserDetails userDetails) {
        Provider provider = providerService.findProviderByEmail(userDetails.getUsername())
                .orElseThrow();

        ProviderResponse response = new ProviderResponse();
        response.setId(provider.getId());
        response.setFullName(provider.getFullName());
        response.setEmail(provider.getEmail());
        response.setRole(provider.getRole());
        response.setStatus(provider.getStatus());
        response.setCreatedAt(provider.getCreatedAt());

        return ResponseEntity.ok(response);
    }
}
