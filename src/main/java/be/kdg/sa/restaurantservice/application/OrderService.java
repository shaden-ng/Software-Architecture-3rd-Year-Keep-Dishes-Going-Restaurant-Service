package be.kdg.sa.restaurantservice.application;

import be.kdg.sa.restaurantservice.domain.order.OrderCatalog;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderCatalog orderCatalog;

    public OrderService(OrderCatalog orderCatalog) {
        this.orderCatalog = orderCatalog;
    }
}
