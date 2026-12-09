package com.eventora.platform.u20211c201.shared.infrastructure.persistence.jpa.converters;

import com.eventora.platform.u20211c201.shared.domain.model.valueobjects.EmailAddress;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * Converts email addresses between the domain model and persistence column values.
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Converter(autoApply = false)
public class EmailAddressPersistenceConverter implements AttributeConverter<EmailAddress, String> {

    /**
     * Converts an email address to its database column value.
     *
     * @param attribute the email address value object
     * @return the plain email string, or {@code null} when the attribute is null
     */
    @Override
    public String convertToDatabaseColumn(EmailAddress attribute) {
        return attribute == null ? null : attribute.address();
    }

    /**
     * Converts a database column value to an email address.
     *
     * @param dbData the stored email string
     * @return the email address value object, or {@code null} when the column is null
     */
    @Override
    public EmailAddress convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new EmailAddress(dbData);
    }
}
