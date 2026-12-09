package com.eventora.platform.u20211c201.billing.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Payment response. The audit attributes are intentionally not exposed, and the card number is
 * never part of the response.
 *
 * @param id       the payment identifier
 * @param ticketId the identifier of the paid ticket
 * @param amount   the amount paid
 * @param cardHash the one-way hash of the card number
 * @param paidAt   the payment date and time in ISO-8601 format
 * @author Palacin Lazo Gerardo Valentin
 */
@Schema(
        name = "PaymentResponse",
        description = "Payment information response",
        example = "{\"id\": 1, \"ticketId\": 1, \"amount\": 30.0, \"cardHash\": \"$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5BUmCn1VZ0kK1m3mQe5eQeJ1Q8B3S\", \"paidAt\": \"2025-07-01T10:50:00\"}"
)
public record PaymentResource(
        @Schema(description = "Payment unique identifier", example = "1")
        Long id,

        @Schema(description = "Identifier of the paid ticket", example = "1")
        Long ticketId,

        @Schema(description = "Amount paid", example = "30.0")
        Double amount,

        @Schema(description = "One-way hash of the card number", example = "$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5BUmCn1VZ0kK1m3mQe5eQeJ1Q8B3S")
        String cardHash,

        @Schema(description = "Date and time of the payment", example = "2025-07-01T10:50:00")
        String paidAt
) {
}
