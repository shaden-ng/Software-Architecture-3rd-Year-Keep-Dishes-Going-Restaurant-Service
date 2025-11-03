package be.kdg.sa.restaurantservice.infrastructure.order.jpa;

import be.kdg.sa.restaurantservice.domain.order.Order;
import be.kdg.sa.restaurantservice.domain.order.OrderCatalog;
import be.kdg.sa.restaurantservice.domain.order.OrderedDish;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Component
public class ExternalOrderCatalog implements OrderCatalog {
    private final RestClient restClient;

    protected ExternalOrderCatalog(RestClient restClient) {
        this.restClient = restClient;
    }


}
