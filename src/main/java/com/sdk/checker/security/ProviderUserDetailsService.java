package com.sdk.checker.security;

import com.sdk.checker.repository.ProviderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProviderUserDetailsService implements UserDetailsService {

    private final ProviderRepository providerRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return providerRepository.findByEmail(email)
                .map(provider -> User.builder()
                        .username(provider.getEmail())
                        .password(provider.getPassword())
                        .authorities(List.of(new SimpleGrantedAuthority("ROLE_" + provider.getRole().name())))
                        .build())
                .orElseThrow(() -> new UsernameNotFoundException("Provider not found: " + email));
    }
}
