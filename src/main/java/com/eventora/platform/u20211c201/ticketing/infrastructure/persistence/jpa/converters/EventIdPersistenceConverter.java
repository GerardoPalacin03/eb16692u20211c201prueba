package com.eventora.platform.u20211c201.ticketing.infrastructure.persistence.jpa.converters;

import com.eventora.platform.u20211c201.ticketing.domain.model.valueobjects.EventId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.UUID;

/**
 * Converts event ids between the domain model and persistence column values.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Converter(autoApply = false)
public class EventIdPersistenceConverter implements AttributeConverter<EventId, String> {

    /**
     * Converts an event id to its database column value.
     *
     * @param attribute the event id value object
     * @return the UUID as text, or {@code null} when the attribute is null
     */
    @Override
    public String convertToDatabaseColumn(EventId attribute) {
        return attribute == null ? null : attribute.value().toString();
    }

    /**
     * Converts a database column value to an event id.
     *
     * @param dbData the stored UUID text
     * @return the event id value object, or {@code null} when the column is null
     */
    @Override
    public EventId convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new EventId(UUID.fromString(dbData));
    }
}
