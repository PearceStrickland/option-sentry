package com.pearcestock.option_sentry.user.api;

import java.time.Instant;

public record UserResponse(
        Long id,
        String email,
        Instant createdAt
) {}