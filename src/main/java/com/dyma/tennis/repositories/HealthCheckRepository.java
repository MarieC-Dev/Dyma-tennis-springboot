package com.dyma.tennis.repositories;

import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class HealthCheckRepository {
    @Autowired
    private EntityManager entityManager;

    public Long countApplicationConnections() {
        String appConnectionsQuery = "SELECT COUNT(*) FROM performance_schema.processlist WHERE DB = 'tennis';";
        return (Long) entityManager.createNativeQuery(appConnectionsQuery).getSingleResult();
    }
}
