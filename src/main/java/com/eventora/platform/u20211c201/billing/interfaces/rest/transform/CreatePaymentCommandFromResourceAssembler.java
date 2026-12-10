package com.eventora.platform.u20211c201.billing.interfaces.rest.transform;

import com.eventora.platform.u20211c201.billing.domain.model.commands.CreatePaymentCommand;
import com.eventora.platform.u20211c201.billing.domain.model.valueobjects.TicketId;
import com.eventora.platform.u20211c201.billing.interfaces.rest.resources.CreatePaymentResource;

/**
 * Assembler to convert a {@link CreatePaymentResource} to a {@link CreatePaymentCommand}.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public class CreatePaymentCommandFromResourceAssembler {
    /**
     * Converts a CreatePaymentResource to a CreatePaymentCommand, building the value objects
     * from the primitive fields of the resource.
     *
     * @param resource the {@link CreatePaymentResource} to convert
     * @return the {@link CreatePaymentCommand} that results from the conversion
     */
    public static CreatePaymentCommand toCommandFromResource(CreatePaymentResource resource) {
        return new CreatePaymentCommand(
                new TicketId(resource.ticketId()),
                resource.amount(),
                resource.cardNumber());
    }
}
