package com.sdk.checker.service.impl;

import com.sdk.checker.domain.Provider;
import com.sdk.checker.repository.ProviderRepository;
import com.sdk.checker.service.ProviderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProviderServiceImpl implements ProviderService {

    private final ProviderRepository providerRepository;

    @Override
    @Transactional(readOnly = true)
    public Optional<Provider> findProviderByEmail(String email) {
        return providerRepository.findByEmail(email);
    }
}
