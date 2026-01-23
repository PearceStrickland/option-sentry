package com.pearcestock.option_sentry.optioncontract.domain;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(
        name = "option_contract",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_option_contract_identity",
                columnNames = {"symbol", "expiration", "strike", "option_type"}
        ),
        indexes = {
                @Index(
                        name = "ix_option_contract_symbol_exp",
                        columnList = "symbol,expiration"
                )
        }
)
public class OptionContract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 16)
    private String symbol;

    @Column(nullable = false)
    private LocalDate expiration;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal strike;

    @Enumerated(EnumType.STRING)
    @Column(name = "option_type", nullable = false, length = 4)
    private OptionType optionType;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected OptionContract() {}

    public OptionContract(String symbol, LocalDate expiration, BigDecimal strike, OptionType optionType) {
        this.symbol = symbol;
        this.expiration = expiration;
        this.strike = strike;
        this.optionType = optionType;
    }

    public Long getId() { return id; }
    public String getSymbol() { return symbol; }
    public LocalDate getExpiration() { return expiration; }
    public BigDecimal getStrike() { return strike; }
    public OptionType getOptionType() { return optionType; }
    public Instant getCreatedAt() { return createdAt; }
}