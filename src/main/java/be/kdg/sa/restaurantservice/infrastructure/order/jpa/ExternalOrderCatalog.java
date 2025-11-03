package be.kdg.sa.restaurantservice.infrastructure.order.jpa;

import be.kdg.sa.restaurantservice.domain.order.OrderCatalog;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class ExternalOrderCatalog implements OrderCatalog {
    private final RestClient restClient;

    protected ExternalOrderCatalog(RestClient restClient) {
        this.restClient = restClient;
    }


}
