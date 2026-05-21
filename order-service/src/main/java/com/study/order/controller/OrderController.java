package com.study.order.controller;

import com.study.order.client.UserFeignClient;
import com.study.order.model.Order;
import com.study.order.model.User;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final UserFeignClient userFeignClient;

    private static final Logger log =
            LoggerFactory.getLogger(OrderController.class);

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {

        log.info("Fetching order with id={}", id);

        User user = userFeignClient.getUser(id);

        return new Order(
                id,
                user.getId(),
                "Gaming Laptop",
                user
        );
    }
}
