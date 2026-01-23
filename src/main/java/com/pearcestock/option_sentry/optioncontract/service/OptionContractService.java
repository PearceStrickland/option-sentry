package com.pearcestock.option_sentry.optioncontract.service;

import com.pearcestock.option_sentry.optioncontract.domain.OptionContract;
import com.pearcestock.option_sentry.optioncontract.domain.OptionType;
import com.pearcestock.option_sentry.optioncontract.repo.OptionContractRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class OptionContractService {

    private final OptionContractRepository optionContractRepository;

    public OptionContractService(OptionContractRepository optionContractRepository) {
        this.optionContractRepository = optionContractRepository;
    }

    @Transactional
    public OptionContract findOrCreate(String symbol, LocalDate expiration, BigDecimal strike, OptionType optionType) {
        String normalizedSymbol = symbol.trim().toUpperCase();

        return optionContractRepository
                .findBySymbolAndExpirationAndStrikeAndOptionType(normalizedSymbol, expiration, strike, optionType)
                .orElseGet(() -> {
                    try {
                        return optionContractRepository.save(
                                new OptionContract(normalizedSymbol, expiration, strike, optionType)
                        );
                    } catch (DataIntegrityViolationException e) {
                        // Someone else inserted the same contract concurrently
                        return optionContractRepository
                                .findBySymbolAndExpirationAndStrikeAndOptionType(normalizedSymbol, expiration, strike, optionType)
                                .orElseThrow(() -> e);
                    }
                });
    }
}