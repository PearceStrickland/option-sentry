package com.pearcestock.option_sentry.watchlist.service;

import com.pearcestock.option_sentry.optioncontract.domain.OptionContract;
import com.pearcestock.option_sentry.optioncontract.service.OptionContractService;
import com.pearcestock.option_sentry.watchlist.api.*;
import com.pearcestock.option_sentry.watchlist.domain.Watchlist;
import com.pearcestock.option_sentry.watchlist.domain.WatchlistItem;
import com.pearcestock.option_sentry.watchlist.repo.WatchlistItemRepository;
import com.pearcestock.option_sentry.watchlist.repo.WatchlistRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class WatchlistService {

    private final WatchlistRepository watchlistRepository;
    private final WatchlistItemRepository itemRepository;
    private final OptionContractService optionContractService;

    public WatchlistService(
            WatchlistRepository watchlistRepository,
            WatchlistItemRepository itemRepository,
            OptionContractService optionContractService
    ) {
        this.watchlistRepository = watchlistRepository;
        this.itemRepository = itemRepository;
        this.optionContractService = optionContractService;
    }

    @Transactional
    public WatchlistResponse create(CreateWatchlistRequest req) {
        Watchlist saved = watchlistRepository.save(new Watchlist(req.userId(), req.name()));
        return new WatchlistResponse(saved.getId(), saved.getUserId(), saved.getName(), saved.getCreatedAt(), List.of());
    }

    @Transactional(readOnly = true)
    public List<WatchlistResponse> listByUser(Long userId) {
        return watchlistRepository.findAllByUserId(userId).stream()
                .map(w -> new WatchlistResponse(w.getId(), w.getUserId(), w.getName(), w.getCreatedAt(), List.of()))
                .toList();
    }

    @Transactional
    public WatchlistItemResponse addItem(Long userId, Long watchlistId, AddWatchlistItemRequest req) {
        Watchlist w = watchlistRepository.findByIdAndUserId(watchlistId, userId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Watchlist not found"));

        OptionContract contract = optionContractService.findOrCreate(
                req.symbol(), req.expiration(), req.strike(), req.optionType()
        );

        try {
            WatchlistItem saved = itemRepository.save(new WatchlistItem(w, contract));

            return new WatchlistItemResponse(
                    saved.getId(),
                    saved.getContract().getSymbol(),
                    saved.getContract().getExpiration(),
                    saved.getContract().getStrike(),
                    saved.getContract().getOptionType(),
                    saved.getCreatedAt()
            );
        } catch (DataIntegrityViolationException e) {
            // Violates uk_watchlist_item_watchlist_contract (already in this watchlist)
            throw new ResponseStatusException(CONFLICT, "Item already exists in watchlist");
        }
    }

    @Transactional(readOnly = true)
    public WatchlistResponse get(Long userId, Long watchlistId) {
        Watchlist w = watchlistRepository.findByIdAndUserId(watchlistId, userId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Watchlist not found"));

        return new WatchlistResponse(w.getId(), w.getUserId(), w.getName(), w.getCreatedAt(), List.of());
    }
}
