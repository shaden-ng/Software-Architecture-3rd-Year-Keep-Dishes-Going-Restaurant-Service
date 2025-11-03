package be.kdg.sa.restaurantservice.api;

import be.kdg.sa.restaurantservice.application.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

//    public ResponseEntity<Void> acceptOrder(){ TODO
//        orderService.acceptOrder;
//        return new ResponseEntity.ok();
//    }
}
