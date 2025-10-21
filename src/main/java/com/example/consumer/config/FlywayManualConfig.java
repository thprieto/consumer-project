package com.example.consumer.config;

import org.flywaydb.core.Flyway;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class FlywayManualConfig {

    @Bean
    CommandLineRunner runFlyway(DataSource dataSource) {
        return args -> {
            try {
                Flyway flyway = Flyway.configure()
                        .dataSource(dataSource)
                        .baselineOnMigrate(true)
                        .locations("classpath:db/migration")
                        .load();

                flyway.migrate();
                System.out.println("Flyway migrations applied successfully!");
            } catch (Exception e) {
                System.err.println("Flyway failed: " + e.getMessage());
            }
        };
    }
}
