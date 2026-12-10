package com.eventora.platform.u20211c201.billing.application.internal.commandservices;

import com.eventora.platform.u20211c201.billing.application.commandservices.PaymentCommandService;
import com.eventora.platform.u20211c201.billing.application.internal.outboundservices.acl.ExternalTicketingService;
import com.eventora.platform.u20211c201.billing.application.internal.outboundservices.hashing.HashingService;
import com.eventora.platform.u20211c201.billing.domain.model.aggregates.Payment;
import com.eventora.platform.u20211c201.billing.domain.model.commands.CreatePaymentCommand;
import com.eventora.platform.u20211c201.billing.domain.repositories.PaymentRepository;
import com.eventora.platform.u20211c201.shared.application.result.ApplicationError;
import com.eventora.platform.u20211c201.shared.application.result.Result;
import org.springframework.stereotype.Service;

/**
 * Application service that executes payment commands.
 *
 * <p>Every business rule violation is reported as a validation error, which the interfaces layer
 * translates to HTTP 400.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Service
public class PaymentCommandServiceImpl implements PaymentCommandService {
    private final PaymentRepository paymentRepository;
    private final ExternalTicketingService externalTicketingService;
    private final HashingService hashingService;

    /**
     * Constructor.
     *
     * @param paymentRepository        the {@link PaymentRepository} instance
     * @param externalTicketingService the ACL service to reach the ticketing context
     * @param hashingService           the service that hashes the card number
     */
    public PaymentCommandServiceImpl(
            PaymentRepository paymentRepository,
            ExternalTicketingService externalTicketingService,
            HashingService hashingService) {
        this.paymentRepository = paymentRepository;
        this.externalTicketingService = externalTicketingService;
        this.hashingService = hashingService;
    }

    /**
     * Registers a payment after checking that the ticket exists, that it has no payment yet and that
     * the amount equals the ticket price. The card number is only used to compute the hash.
     *
     * @param command the {@link CreatePaymentCommand} with the payment data
     * @return the created payment id, or a validation error when a business rule is violated
     */
    @Override
    public Result<Long, ApplicationError> handle(CreatePaymentCommand command) {
        var ticketPrice = externalTicketingService.fetchTicketPriceById(command.ticketId());
        if (ticketPrice.isEmpty()) {
            return Result.failure(ApplicationError.validationError(
                    "ticketId", "Ticket with id '%s' does not exist".formatted(command.ticketId().value())));
        }
        if (paymentRepository.existsByTicketId(command.ticketId())) {
            return Result.failure(ApplicationError.validationError(
                    "ticketId", "Ticket with id '%s' already has a payment".formatted(command.ticketId().value())));
        }
        if (Double.compare(command.amount(), ticketPrice.get()) != 0) {
            return Result.failure(ApplicationError.validationError(
                    "amount", "Amount %s must match the ticket price %s".formatted(command.amount(), ticketPrice.get())));
        }
        var cardHash = hashingService.encode(command.cardNumber());
        var payment = new Payment(command.ticketId(), command.amount(), cardHash);
        try {
            payment = paymentRepository.save(payment);
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("create-payment", e.getMessage()));
        }
        return Result.success(payment.getId());
    }
}
