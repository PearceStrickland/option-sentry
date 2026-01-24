package com.pearcestock.option_sentry.alertrule.domain;

import com.pearcestock.option_sentry.watchlist.domain.WatchlistItem;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(
        name = "alert_rule",
        indexes = {
                @Index(name = "ix_alert_rule_item_enabled", columnList = "watchlist_item_id, enabled")
        }
)
public class AlertRule {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "watchlist_item_id", nullable = false)
    private WatchlistItem watchlistItem;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private AlertMetric metric;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private AlertRuleType type;

    /**
     * For CHANGE_* rules:
     *   UP   => today - baseline >= threshold
     *   DOWN => baseline - today >= threshold
     *   ANY  => abs(today - baseline) >= threshold
     *
     * For ABOVE/BELOW rules:
     *   direction is ignored (can leave as ANY)
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 8)
    private AlertDirection direction = AlertDirection.ANY;

    /**
     * Threshold meaning:
     * - ABOVE/BELOW: absolute metric level (e.g. delta >= 0.40)
     * - CHANGE_ABS: absolute change in metric units (e.g. delta changed by 0.10)
     * - CHANGE_PCT: percent change as a fraction (recommended)
     *      e.g. 0.10 = 10% change
     */
    @Column(nullable = false, precision = 19, scale = 8)
    private BigDecimal threshold;

    /**
     * PREVIOUS = compare to previous snapshot (recommended MVP default)
     * SINCE_CREATED = compare to baseline snapshot captured when rule created (v2)
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private BaselineMode baselineMode = BaselineMode.PREVIOUS;

    @Column(nullable = false)
    private boolean enabled = true;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected AlertRule() {}

    public AlertRule(
            WatchlistItem watchlistItem,
            AlertMetric metric,
            AlertRuleType type,
            AlertDirection direction,
            BigDecimal threshold
    ) {
        this.watchlistItem = watchlistItem;
        this.metric = metric;
        this.type = type;
        this.direction = (direction == null ? AlertDirection.ANY : direction);
        this.threshold = threshold;
    }

    // getters
    public Long getId() { return id; }
    public WatchlistItem getWatchlistItem() { return watchlistItem; }
    public AlertMetric getMetric() { return metric; }
    public AlertRuleType getType() { return type; }
    public AlertDirection getDirection() { return direction; }
    public BigDecimal getThreshold() { return threshold; }
    public BaselineMode getBaselineMode() { return baselineMode; }
    public boolean isEnabled() { return enabled; }
    public Instant getCreatedAt() { return createdAt; }

    // minimal setters for PATCH
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public void setThreshold(BigDecimal threshold) { this.threshold = threshold; }
    public void setBaselineMode(BaselineMode baselineMode) { this.baselineMode = baselineMode; }
    public void setDirection(AlertDirection direction) { this.direction = direction; }
}
