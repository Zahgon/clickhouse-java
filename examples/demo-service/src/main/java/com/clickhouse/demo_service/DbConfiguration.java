package com.clickhouse.demo_service;

import com.clickhouse.client.api.Client;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories
@EnableTransactionManagement
public class DbConfiguration {

    @Bean
    public Client chDirectClient(MeterRegistry meterRegistry, @Value("${db.url}") String dbUrl, @Value("${db.user}") String dbUser, @Value("${db.pass}") String dbPassword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
    // JPA configured via application.properties
}
