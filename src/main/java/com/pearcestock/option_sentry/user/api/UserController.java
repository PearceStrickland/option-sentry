package com.pearcestock.option_sentry.user.api;

import com.pearcestock.option_sentry.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponse> create(
            @Valid @RequestBody CreateUserRequest req) {

        UserResponse created = userService.create(req);
        URI location = URI.create("/api/users/" + created.id());

        return ResponseEntity
                .created(location)   // sets 201 + Location header
                .body(created);      // response body
    }

    @GetMapping("/{id}")
    public UserResponse get(@PathVariable long id) {
        return userService.getById(id);
    }
}