package com.eventora.platform.u20211c201.ticketing.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Ticket response. The audit attributes are intentionally not exposed.
 *
 * @param id          the ticket identifier
 * @param eventId     the event identifier
 * @param buyerName   the name of the buyer
 * @param buyerEmail  the email of the buyer
 * @param price       the price paid for the ticket
 * @param purchasedAt the purchase date and time in ISO-8601 format
 * @author Palacin Lazo Gerardo Valentin
 */
@Schema(
        name = "TicketResponse",
        description = "Ticket information response",
        example = "{\"id\": 4, \"eventId\": \"3fa85f64-5717-4562-b3fc-2c963f66afa6\", \"buyerName\": \"Ana Gómez\", \"buyerEmail\": \"ana.gomez@email.com\", \"price\": 30.0, \"purchasedAt\": \"2025-07-01T10:45:00\"}"
)
public record TicketResource(
        @Schema(description = "Ticket unique identifier", example = "4")
        Long id,

        @Schema(description = "Event identifier", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
        String eventId,

        @Schema(description = "Name of the buyer", example = "Ana Gómez")
        String buyerName,

        @Schema(description = "Email of the buyer", example = "ana.gomez@email.com")
        String buyerEmail,

        @Schema(description = "Price paid for the ticket", example = "30.0")
        Double price,

        @Schema(description = "Date and time of the purchase", example = "2025-07-01T10:45:00")
        String purchasedAt
) {
}
