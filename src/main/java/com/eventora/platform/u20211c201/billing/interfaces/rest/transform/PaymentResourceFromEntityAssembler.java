package com.eventora.platform.u20211c201.billing.interfaces.rest.transform;

import com.eventora.platform.u20211c201.billing.domain.model.aggregates.Payment;
import com.eventora.platform.u20211c201.billing.interfaces.rest.resources.PaymentResource;

import java.time.format.DateTimeFormatter;

/**
 * Assembler to convert a {@link Payment} to a {@link PaymentResource}.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
public class PaymentResourceFromEntityAssembler {
    /**
     * Converts a Payment to a PaymentResource.
     *
     * @param entity the {@link Payment} to convert
     * @return the {@link PaymentResource} that results from the conversion
     */
    public static PaymentResource toResourceFromEntity(Payment entity) {
        return new PaymentResource(
                entity.getId(),
                entity.getTicketId().value(),
                entity.getAmount(),
                entity.getCardHash(),
                entity.getPaidAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
    }
}
