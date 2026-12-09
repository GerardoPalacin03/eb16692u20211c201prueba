package com.eventora.platform.u20211c201.billing.application.queryservices;

import com.eventora.platform.u20211c201.billing.domain.model.aggregates.Payment;
import com.eventora.platform.u20211c201.billing.domain.model.queries.GetPaymentByIdQuery;

import java.util.Optional;

/**
 * Application service contract for payment read queries.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public interface PaymentQueryService {
    /**
     * Handles retrieval of a payment by id.
     *
     * @param query payment-id query
     * @return matching payment, if found
     * @see GetPaymentByIdQuery
     */
    Optional<Payment> handle(GetPaymentByIdQuery query);
}
