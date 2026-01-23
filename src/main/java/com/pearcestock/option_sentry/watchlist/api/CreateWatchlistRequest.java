package com.pearcestock.option_sentry.watchlist.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateWatchlistRequest(
        @NotNull Long userId,
        @NotBlank String name
) {}