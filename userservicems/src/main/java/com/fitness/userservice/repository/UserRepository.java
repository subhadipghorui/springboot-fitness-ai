package com.fitness.userservice.repository;

import com.fitness.userservice.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @Repository
 * Marks a class or interface as a Spring Data repository, responsible for data access. Enables exception translation (converts database exceptions into Spring’s DataAccessException).
 * Used on DAO classes or Spring Data repository interfaces like MongoRepository or JpaRepository.
 */
@Repository
public interface UserRepository extends JpaRepository<User, String> {

    /**
     * JPA will auto create function for below method defination
     * @param email
     * @return
     */
    Boolean existsByEmail(String email);

    Boolean existsByKeycloakId(String userId);

    User findByEmail(String email);
}
