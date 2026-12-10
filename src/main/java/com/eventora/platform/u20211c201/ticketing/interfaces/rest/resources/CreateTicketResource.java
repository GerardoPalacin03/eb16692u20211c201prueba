package com.eventora.platform.u20211c201.ticketing.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

/**
 * Request payload for creating a ticket.
 *
 * @param eventId    the event identifier as a UUID version 4 text
 * @param buyerName  the name of the buyer
 * @param buyerEmail the email of the buyer
 * @param price      the price paid for the ticket
 * @author Palacin Lazo Gerardo Valentin
 */
@Schema(
        name = "CreateTicketRequest",
        description = "Request payload for creating a new ticket",
        example = "{\"eventId\": \"3fa85f64-5717-4562-b3fc-2c963f66afa6\", \"buyerName\": \"Ana Gómez\", \"buyerEmail\": \"ana.gomez@email.com\", \"price\": 30.00}"
)
public record CreateTicketResource(
        @NotBlank(message = "{validation.not-blank}")
        @Pattern(
                regexp = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-4[0-9a-fA-F]{3}-[89abAB][0-9a-fA-F]{3}-[0-9a-fA-F]{12}$",
                message = "{validation.uuid-v4}")
        @Schema(description = "Event identifier. It must be a valid UUID version 4.", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
        String eventId,

        @NotBlank(message = "{validation.not-blank}")
        @Schema(description = "Name of the buyer", example = "Ana Gómez")
        String buyerName,

        @NotBlank(message = "{validation.not-blank}")
        @Email(message = "{validation.email}")
        @Schema(description = "Email of the buyer", example = "ana.gomez@email.com")
        String buyerEmail,

        @NotNull(message = "{validation.not-null}")
        @Positive(message = "{validation.positive}")
        @Schema(description = "Price paid for the ticket. It must be greater than zero.", example = "30.00")
        Double price
) {
}
