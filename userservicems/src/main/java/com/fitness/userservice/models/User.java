package com.fitness.userservice.models;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * @Entity Marks the class as a JPA entity mapped to a database table.	Use on classes representing relational database tables.
 * @Table(name = "users")	Specifies the table name in the database for this entity.	Default is class name; override with this annotation.
 * @Data Lombok annotation to generate getters, setters, toString(), equals(), and hashCode() automatically.	Commonly used on JPA entities or DTOs to reduce boilerplate.
 * @GeneratedValue(strategy = GenerationType.UUID)	Configures automatic generation of primary key values using UUID strategy.	Typically used on @Id fields for unique identifiers.
 * @Column(nullable = false)	Marks the database column as NOT NULL.	Used to enforce non-null constraints on fields.
 * @Enumerated Specifies that an enum field should be persisted as STRING or ORDINAL.	Required when storing enums in a database.
 * @CreationTimestamp Hibernate annotation to automatically populate the field with the creation timestamp when the entity is saved.	Typically used on LocalDateTime or Date fields.
 * @UpdateTimestamp Hibernate annotation to automatically update the field with the last modified timestamp whenever the entity is updated.	Typically used on LocalDateTime or Date fields.
 *
 */
@Entity
@Table(name = "users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String keycloakId;

    @Column(unique = true)
    private String email;

    @Column(nullable = false)
    private String password;
    private String firstName;
    private String lastName;

    @Enumerated(EnumType.STRING)
    private UserRole role = UserRole.USER;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
