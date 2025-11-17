package com.example.Actuator.health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class CustomHealthIndicator implements HealthIndicator {

    @Override
    public Health health() {
        boolean externalSystemRunning = checkExternalSystem();
        if (externalSystemRunning) {
            return Health.up()
                    .withDetail("ExternalService", "Available")
                    .withDetail("ResponseTime(ms)", 120)
                    .build();
        } else {
            return Health.down()
                    .withDetail("ExternalService", "Not Reachable")
                    .build();
        }
    }

    private boolean checkExternalSystem() {
        // just a simulation — in real use, call an API or DB
        return true;
    }
}
