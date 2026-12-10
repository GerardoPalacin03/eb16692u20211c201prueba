package com.eventora.platform.u20211c201.ticketing.domain.model.valueobjects;

import org.jspecify.annotations.NullMarked;

import java.util.UUID;

/**
 * Value object representing the identifier of an event.
 *
 * <p>The event is managed outside the ticketing context, so a ticket references it only by identity.
 * The identifier must be a valid UUID version 4.</p>
 *
 * @param value the event UUID. Cannot be null and must be version 4.
 * @author Palacin Lazo Gerardo Valentin
 */
@NullMarked
public record EventId(UUID value) {

    /**
     * Compact constructor for {@link EventId}.
     *
     * @param value the event UUID.
     * @throws IllegalArgumentException if the value is null or is not a UUID version 4.
     */
    public EventId {
        if (value == null) {
            throw new IllegalArgumentException("Event id cannot be null");
        }
        if (value.version() != 4) {
            throw new IllegalArgumentException("Event id must be a valid UUID version 4");
        }
    }

    /**
     * Creates an event id from its text representation.
     *
     * @param value the UUID as text.
     * @return the event id value object.
     * @throws IllegalArgumentException if the text is null, blank, malformed or not a UUID version 4.
     */
    public static EventId fromString(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Event id cannot be null or blank");
        }
        UUID uuid;
        try {
            uuid = UUID.fromString(value);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Event id must be a valid UUID version 4");
        }
        return new EventId(uuid);
    }
}
