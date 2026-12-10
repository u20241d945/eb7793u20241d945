package com.coldchain.storage.platform.u20241d945.shared.infrastructure.persistence.jpa.configuration.strategy;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategySnakeCaseImpl;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

import static io.github.encryptorcode.pluralize.Pluralize.pluralize;

/** Uses Hibernate's snake case conversion and pluralizes logical table names. */
public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy extends PhysicalNamingStrategySnakeCaseImpl {
    @Override
    public Identifier toPhysicalTableName(Identifier name, JdbcEnvironment environment) {
        var snakeCaseName = super.toPhysicalTableName(name, environment);
        if (snakeCaseName == null || snakeCaseName.isQuoted()) {
            return snakeCaseName;
        }
        return Identifier.toIdentifier(pluralize(snakeCaseName.getText()));
    }
}
