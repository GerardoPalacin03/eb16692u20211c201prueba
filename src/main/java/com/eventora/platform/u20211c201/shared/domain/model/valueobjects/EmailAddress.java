package com.eventora.platform.u20211c201.shared.domain.model.valueobjects;

import org.jspecify.annotations.NullMarked;

import java.util.regex.Pattern;

/**
 * Value object representing an email address.
 *
 * <p>It lives in the shared kernel because several bounded contexts of the Eventora ecosystem
 * can reuse it. The format is validated when the value object is created, so an invalid email
 * can never exist inside the domain.</p>
 *
 * @param address the email address. Cannot be null, blank or have an invalid format.
 * @author Palacin Lazo Gerardo Valentin
 */
@NullMarked
public record EmailAddress(String address) {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    /**
     * Compact constructor for {@link EmailAddress}.
     *
     * @param address the email address.
     * @throws IllegalArgumentException if the address is null, blank or does not have a valid format.
     */
    public EmailAddress {
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Email address cannot be null or blank");
        }
        if (!EMAIL_PATTERN.matcher(address).matches()) {
            throw new IllegalArgumentException("Email address must have a valid format");
        }
    }
}
