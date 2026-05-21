package com.study.user.controller;

import com.study.user.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger log =
            LoggerFactory.getLogger(UserController.class);

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {

        log.info("Fetching user with id={}", id);

        return new User(
                id,
                "Naroth",
                "naroth@example.com"
        );
    }
}
