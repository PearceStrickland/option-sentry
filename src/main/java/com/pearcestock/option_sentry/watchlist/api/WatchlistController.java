package com.pearcestock.option_sentry.watchlist.api;

import com.pearcestock.option_sentry.watchlist.service.WatchlistService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/watchlists")
public class WatchlistController {

    private final WatchlistService service;

    public WatchlistController(WatchlistService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WatchlistResponse create(@Valid @RequestBody CreateWatchlistRequest req) {
        return service.create(req);
    }

    @GetMapping
    public List<WatchlistResponse> list(@RequestParam Long userId) {
        return service.listByUser(userId);
    }

    @PostMapping("/{watchlistId}/items")
    @ResponseStatus(HttpStatus.CREATED)
    public WatchlistItemResponse addItem(
            @RequestParam Long userId,
            @PathVariable Long watchlistId,
            @Valid @RequestBody AddWatchlistItemRequest req
    ) {
        return service.addItem(userId, watchlistId, req);
    }

    @GetMapping("/{watchlistId}")
    public WatchlistResponse get(@RequestParam Long userId, @PathVariable Long watchlistId) {
        return service.get(userId, watchlistId);
    }
}