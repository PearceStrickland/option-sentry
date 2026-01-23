package com.pearcestock.option_sentry.watchlist.api;

import com.pearcestock.option_sentry.optioncontract.domain.OptionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AddWatchlistItemRequest(
        @NotBlank String symbol,
        @NotNull LocalDate expiration,
        @NotNull BigDecimal strike,
        @NotNull OptionType optionType
) {}