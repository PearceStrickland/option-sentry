package com.pearcestock.option_sentry.optioncontract.repo;

import com.pearcestock.option_sentry.optioncontract.domain.OptionContract;
import com.pearcestock.option_sentry.optioncontract.domain.OptionType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

public interface OptionContractRepository extends JpaRepository<OptionContract, Long> {

    Optional<OptionContract> findBySymbolAndExpirationAndStrikeAndOptionType(
            String symbol,
            LocalDate expiration,
            BigDecimal strike,
            OptionType optionType
    );
}