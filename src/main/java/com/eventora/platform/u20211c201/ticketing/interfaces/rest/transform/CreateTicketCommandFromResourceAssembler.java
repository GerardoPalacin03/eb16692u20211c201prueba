package com.eventora.platform.u20211c201.ticketing.interfaces.rest.transform;

import com.eventora.platform.u20211c201.shared.domain.model.valueobjects.EmailAddress;
import com.eventora.platform.u20211c201.ticketing.domain.model.commands.CreateTicketCommand;
import com.eventora.platform.u20211c201.ticketing.domain.model.valueobjects.EventId;
import com.eventora.platform.u20211c201.ticketing.interfaces.rest.resources.CreateTicketResource;

/**
 * Assembler to convert a {@link CreateTicketResource} to a {@link CreateTicketCommand}.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public class CreateTicketCommandFromResourceAssembler {
    /**
     * Converts a CreateTicketResource to a CreateTicketCommand, building the value objects
     * from the primitive fields of the resource.
     *
     * @param resource the {@link CreateTicketResource} to convert
     * @return the {@link CreateTicketCommand} that results from the conversion
     */
    public static CreateTicketCommand toCommandFromResource(CreateTicketResource resource) {
        return new CreateTicketCommand(
                EventId.fromString(resource.eventId()),
                resource.buyerName(),
                new EmailAddress(resource.buyerEmail()),
                resource.price());
    }
}
