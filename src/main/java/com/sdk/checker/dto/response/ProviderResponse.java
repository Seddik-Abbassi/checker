package com.sdk.checker.dto.response;

import com.sdk.checker.domain.Role;
import com.sdk.checker.domain.Status;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProviderResponse {
    private UUID id;
    private String fullName;
    private String email;
    private Role role;
    private Status status;
    private Instant createdAt;

    public ProviderResponse(UUID id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }
}
