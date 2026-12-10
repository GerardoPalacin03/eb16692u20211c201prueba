package com.eventora.platform.u20211c201.billing.application.internal.outboundservices.hashing;

/**
 * Outbound port for hashing operations required by the Billing application layer.
 * It is the only component allowed to produce the card hash of a payment.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public interface HashingService {
    /**
     * Encodes a raw value, such as a card number, with a one-way hash.
     *
     * @param rawValue raw value to hash
     * @return the hashed representation
     */
    String encode(CharSequence rawValue);

    /**
     * Verifies whether a raw value matches a hashed value.
     *
     * @param rawValue     raw value
     * @param encodedValue hashed representation
     * @return {@code true} when both values match; otherwise {@code false}
     */
    boolean matches(CharSequence rawValue, String encodedValue);
}
