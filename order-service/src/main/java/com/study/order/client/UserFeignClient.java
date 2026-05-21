package com.study.order.client;

import com.study.order.model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "user-service", url = "http://localhost:8081")
public interface UserFeignClient {

    @GetMapping("/api/users/{id}")
    User getUser(@PathVariable("id") Long id);
}
