    package com.eventora.platform.u20211c201.billing.infrastructure.hashing.bcrypt;

import com.eventora.platform.u20211c201.billing.application.internal.outboundservices.hashing.HashingService;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Marker interface for the BCrypt hashing service.
 * It extends the {@link HashingService} and {@link PasswordEncoder} interfaces.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public interface BCryptHashingService extends HashingService, PasswordEncoder {
}
