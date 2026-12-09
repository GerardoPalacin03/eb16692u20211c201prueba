package com.eventora.platform.u20211c201.billing.application.internal.queryservices;

import com.eventora.platform.u20211c201.billing.application.queryservices.PaymentQueryService;
import com.eventora.platform.u20211c201.billing.domain.model.aggregates.Payment;
import com.eventora.platform.u20211c201.billing.domain.model.queries.GetPaymentByIdQuery;
import com.eventora.platform.u20211c201.billing.domain.repositories.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Application service that resolves payment read queries.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Service
public class PaymentQueryServiceImpl implements PaymentQueryService {
    private final PaymentRepository paymentRepository;

    /**
     * Constructor.
     *
     * @param paymentRepository the {@link PaymentRepository} instance
     */
    public PaymentQueryServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Override
    public Optional<Payment> handle(GetPaymentByIdQuery query) {
        return paymentRepository.findById(query.paymentId());
    }
}
