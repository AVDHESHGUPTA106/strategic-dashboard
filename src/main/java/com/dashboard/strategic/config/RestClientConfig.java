package com.dashboard.strategic.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

/**
 * Configures a Spring 6 RestClient bean pointing at this application's own
 * base URL.  Services can inject it to consume internal API endpoints.
 */
@Configuration
public class RestClientConfig {

    @Bean
    public RestClient internalRestClient() {
        return RestClient.builder()
                .baseUrl("http://localhost:8080")
                .defaultHeader("Accept", "application/json")
                .build();
    }
}
