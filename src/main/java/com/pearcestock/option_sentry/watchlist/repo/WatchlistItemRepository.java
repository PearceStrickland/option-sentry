package com.pearcestock.option_sentry.watchlist.repo;

import com.pearcestock.option_sentry.watchlist.domain.WatchlistItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WatchlistItemRepository extends JpaRepository<WatchlistItem, Long> {}
