package com.sdk.checker.service;

import com.sdk.checker.domain.Provider;

import java.util.Optional;

public interface ProviderService {
    Optional<Provider> findProviderByEmail(String email);
}