package com.eventora.platform.u20211c201.billing.domain.model.queries;

/**
 * Query to get a payment by id.
 *
 * @param paymentId the id of the payment to retrieve. Cannot be null or less than 1.
 * @author Palacin Lazo Gerardo Valentin
 */
public record GetPaymentByIdQuery(Long paymentId) {

    /**
     * Compact constructor for {@link GetPaymentByIdQuery}.
     *
     * @throws IllegalArgumentException if the payment id is null or less than 1.
     */
    public GetPaymentByIdQuery {
        if (paymentId == null || paymentId <= 0) {
            throw new IllegalArgumentException("Payment id is required");
        }
    }
}
