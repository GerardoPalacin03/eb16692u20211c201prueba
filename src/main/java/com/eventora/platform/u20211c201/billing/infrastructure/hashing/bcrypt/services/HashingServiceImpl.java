package com.eventora.platform.u20211c201.billing.infrastructure.hashing.bcrypt.services;

import com.eventora.platform.u20211c201.billing.infrastructure.hashing.bcrypt.BCryptHashingService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Implementation of {@link BCryptHashingService} that hashes values with the BCrypt algorithm.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Service
public class HashingServiceImpl implements BCryptHashingService {
    private final BCryptPasswordEncoder passwordEncoder;

    /**
     * Constructor. Creates the BCrypt encoder with its default strength.
     */
    HashingServiceImpl() {
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    /**
     * Hashes a raw value using the BCrypt algorithm.
     *
     * @param rawValue the value to hash
     * @return the hashed value
     */
    @Override
    public String encode(CharSequence rawValue) {
        return passwordEncoder.encode(rawValue);
    }

    /**
     * Checks if a raw value matches a hashed value.
     *
     * @param rawValue     the raw value
     * @param encodedValue the hashed value
     * @return true if the raw value matches the hashed value, false otherwise
     */
    @Override
    public boolean matches(CharSequence rawValue, String encodedValue) {
        return passwordEncoder.matches(rawValue, encodedValue);
    }
}
