package com.eventora.platform.u20211c201.billing.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

/**
 * Request payload for creating a payment. The client sends the card number; the system never stores
 * it, and {@link #toString()} masks it so it cannot be written to a log.
 *
 * @param ticketId   the identifier of the ticket being paid
 * @param amount     the amount paid
 * @param cardNumber the card number, from 13 to 19 digits
 * @author Palacin Lazo Gerardo Valentin
 */
@Schema(
        name = "CreatePaymentRequest",
        description = "Request payload for creating a new payment",
        example = "{\"ticketId\": 1, \"amount\": 30.00, \"cardNumber\": \"4111111111111111\"}"
)
public record CreatePaymentResource(
        @NotNull(message = "{validation.not-null}")
        @Positive(message = "{validation.positive}")
        @Schema(description = "Identifier of the ticket being paid", example = "1")
        Long ticketId,

        @NotNull(message = "{validation.not-null}")
        @Positive(message = "{validation.positive}")
        @Schema(description = "Amount paid. It must be exactly the price of the ticket.", example = "30.00")
        Double amount,

        @NotBlank(message = "{validation.not-blank}")
        @Pattern(regexp = "^[0-9]{13,19}$", message = "{validation.card-number}")
        @Schema(description = "Card number used to pay. It is hashed and never stored or returned.", example = "4111111111111111", accessMode = Schema.AccessMode.WRITE_ONLY)
        String cardNumber
) {

    /**
     * Returns a representation of the resource that hides the card number.
     *
     * @return the masked text representation
     */
    @Override
    public String toString() {
        return "CreatePaymentResource[ticketId=%s, amount=%s, cardNumber=****]".formatted(ticketId, amount);
    }
}
