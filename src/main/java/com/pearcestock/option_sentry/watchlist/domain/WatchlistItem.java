package com.pearcestock.option_sentry.watchlist.domain;

import com.pearcestock.option_sentry.optioncontract.domain.OptionContract;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(
        name = "watchlist_item",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_watchlist_item_watchlist_contract",
                columnNames = {"watchlist_id", "contract_id"}
        )

)
public class WatchlistItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "watchlist_id", nullable = false)
    private Watchlist watchlist;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "contract_id", nullable = false)
    private OptionContract contract;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected WatchlistItem() {}

    public WatchlistItem(Watchlist watchlist, OptionContract contract) {
        this.watchlist = watchlist;
        this.contract = contract;
    }

    public Long getId() { return id; }
    public Watchlist getWatchlist() { return watchlist; }
    public OptionContract getContract() { return contract; }
    public Instant getCreatedAt() { return createdAt; }
}