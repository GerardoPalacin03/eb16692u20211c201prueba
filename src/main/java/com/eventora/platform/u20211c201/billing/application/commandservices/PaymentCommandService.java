package com.eventora.platform.u20211c201.billing.application.commandservices;

import com.eventora.platform.u20211c201.billing.domain.model.commands.CreatePaymentCommand;
import com.eventora.platform.u20211c201.shared.application.result.ApplicationError;
import com.eventora.platform.u20211c201.shared.application.result.Result;

/**
 * Application service contract for commands over the Payment aggregate.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public interface PaymentCommandService {
    /**
     * Handles payment creation.
     *
     * @param command command containing the payment data
     * @return created payment identifier or an application error
     * @see CreatePaymentCommand
     */
    Result<Long, ApplicationError> handle(CreatePaymentCommand command);
}
