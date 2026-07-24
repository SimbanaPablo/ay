package com.programacion.distribuida.customers.health;

import org.jspecify.annotations.Nullable;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component("customersReadiness")
public class BooksReadinessCheck implements HealthIndicator {
    @Override
    public @Nullable Health health() {
        return Health.up()
                .withDetail("message", "customers-app-readiness")
                .build();
    }
}
