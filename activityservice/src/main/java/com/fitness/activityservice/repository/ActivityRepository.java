package com.fitness.activityservice.repository;

import com.fitness.activityservice.model.Activity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @Repository interface for accessing {@link Activity} documents in MongoDB.
 *
 * Marked with {@link Repository} to indicate that it is a DAO component,
 * enabling Spring to perform exception translation and component scanning.
 *
 */

@Repository
public interface ActivityRepository extends MongoRepository<Activity, String> {
    List<Activity> findByUserId(String userId);
}
