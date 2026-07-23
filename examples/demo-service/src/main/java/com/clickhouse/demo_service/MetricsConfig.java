package com.clickhouse.demo_service;

import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.logging.LoggingMeterRegistry;
import io.micrometer.core.instrument.logging.LoggingRegistryConfig;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import java.time.Duration;

@Configuration
public class MetricsConfig {

    // Define a simple config for the logging registry
    @Bean
    public LoggingRegistryConfig loggingRegistryConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Create the LoggingMeterRegistry bean.
    @Bean
    @ConditionalOnProperty("app.log_metrics")
    public LoggingMeterRegistry loggingMeterRegistry(LoggingRegistryConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean
    @ConditionalOnProperty(value = "app.log_metrics", havingValue = "false")
    public SimpleMeterRegistry simpleMeterRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
