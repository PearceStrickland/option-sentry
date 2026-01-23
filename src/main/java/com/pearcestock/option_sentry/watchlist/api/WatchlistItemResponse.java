package com.pearcestock.option_sentry.watchlist.api;

import com.pearcestock.option_sentry.optioncontract.domain.OptionType;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

public record WatchlistItemResponse(
        Long id,
        String symbol,
        LocalDate expiration,
        BigDecimal strike,
        OptionType optionType,
        Instant createdAt
) {}