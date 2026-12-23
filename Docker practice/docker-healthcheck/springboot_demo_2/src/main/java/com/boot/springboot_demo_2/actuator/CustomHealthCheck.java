package com.boot.springboot_demo_2.actuator;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class CustomHealthCheck implements HealthIndicator {

    @Override
    public Health health() {
       long timeTaken = timeTaking();

      return Health.up().
              withDetail("Time Taken for 10000 iterations",timeTaken).
              build();
    }

    public long timeTaking(){
       long start  = System.currentTimeMillis();

        for (int i = 0; i <= 10000 ; i++) {
            System.out.println(" --> "+i);
        }
        long end  = System.currentTimeMillis();

        long timeTaken = (end-start);
        System.out.println("time taken for 10000 iterations: "+timeTaken+" ms");
        return timeTaken;
    }
}
