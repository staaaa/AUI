package com.aui.gateway;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }
    @Bean
    public RouteLocator routeLocator(
            RouteLocatorBuilder builder,
            @Value("${elements.uri}") String elementsUri,
            @Value("${category.uri}") String categoryUri,
            @Value("${host.uri}") String hostUri
    ) {
        return builder
                .routes()
                .route("category_service", route -> route
                        .path(
                                "/api/farmers/**",
                                "/api/farmers"
                        )
                        .uri(categoryUri)
                )
                .route("element_service", route -> route
                        .path(
                                "/api/animals",
                                "/api/animals/**"
                        )
                        .uri(elementsUri)
                )
                .build();
    }
}
