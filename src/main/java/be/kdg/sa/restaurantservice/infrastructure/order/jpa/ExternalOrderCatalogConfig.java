package be.kdg.sa.restaurantservice.infrastructure.order.jpa;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ExternalOrderCatalogConfig {
    @Bean("orderCatalogApi")
    RestClient restaurantCatalogRestTemplate(@Value("http://localhost:8085/api/orders") final String url) {
        return RestClient.create(url);
    }
}

