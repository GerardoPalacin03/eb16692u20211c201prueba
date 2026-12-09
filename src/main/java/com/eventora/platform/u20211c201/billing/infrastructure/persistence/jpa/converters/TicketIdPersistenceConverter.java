package com.eventora.platform.u20211c201.billing.infrastructure.persistence.jpa.converters;

import com.eventora.platform.u20211c201.billing.domain.model.valueobjects.TicketId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts ticket ids between the domain model and persistence column values.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Converter(autoApply = false)
public class TicketIdPersistenceConverter implements AttributeConverter<TicketId, Long> {

    /**
     * Converts a ticket id to its database column value.
     *
     * @param attribute the ticket id value object
     * @return the plain id, or {@code null} when the attribute is null
     */
    @Override
    public Long convertToDatabaseColumn(TicketId attribute) {
        return attribute == null ? null : attribute.value();
    }

    /**
     * Converts a database column value to a ticket id.
     *
     * @param dbData the stored id
     * @return the ticket id value object, or {@code null} when the column is null
     */
    @Override
    public TicketId convertToEntityAttribute(Long dbData) {
        return dbData == null ? null : new TicketId(dbData);
    }
}
