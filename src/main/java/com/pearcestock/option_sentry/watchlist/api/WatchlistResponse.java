package com.pearcestock.option_sentry.watchlist.api;

import java.time.Instant;
import java.util.List;

public record WatchlistResponse(
        Long id,
        Long userId,
        String name,
        Instant createdAt,
        List<WatchlistItemResponse> items
) {}