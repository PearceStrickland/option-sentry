package com.pearcestock.option_sentry.watchlist.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;

@Entity
public class WatchlistItem {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "watchlist_id", nullable = false)
    private Watchlist watchlist;

    @Column(nullable = false)
    private String symbol;

    private LocalDate expiration;
    private Double strike;
    private String optionType; // "CALL" / "PUT"

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    protected WatchlistItem() {}

    public WatchlistItem(Watchlist watchlist, String symbol, LocalDate expiration, Double strike, String optionType) {
        this.watchlist = watchlist;
        this.symbol = symbol;
        this.expiration = expiration;
        this.strike = strike;
        this.optionType = optionType;
    }

    public Long getId() { return id; }
    public String getSymbol() { return symbol; }
    public LocalDate getExpiration() { return expiration; }
    public Double getStrike() { return strike; }
    public String getOptionType() { return optionType; }
    public Instant getCreatedAt() { return createdAt; }
}