package com.trading.group3demo.pricing;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PricingService {

    private static final Logger log = LoggerFactory.getLogger(PricingService.class);
    private static final double R = 0.05, SIGMA = 0.20, T = 0.5;
    private static final long THROTTLE_MS = 200;

    private final ConcurrentHashMap<String, OptionPriceSnapshot> priceStore = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Long> lastSentTs = new ConcurrentHashMap<>();
    private volatile long optionUpdatesCount = 0;
    private volatile Instant lastOptionUpdateTime;
    private final SimpMessagingTemplate messaging;

    public PricingService(SimpMessagingTemplate messaging) {
        this.messaging = messaging;
    }

    public void onTradeRecorded(String symbol, BigDecimal price, Instant eventTime) {
        double S = price.doubleValue();
        double K = Math.max(100, Math.round(S / 10.0) * 10.0);

        long now = System.currentTimeMillis();
        Long last = lastSentTs.get(symbol);
        if (last != null && (now - last) < THROTTLE_MS) return;
        lastSentTs.put(symbol, now);

        double call = BlackScholesEngine.callPrice(S, K, R, SIGMA, T);
        double put = BlackScholesEngine.putPrice(S, K, R, SIGMA, T);

        OptionPriceSnapshot snap = new OptionPriceSnapshot(symbol, S, K, R, SIGMA, T, call, put, eventTime);
        priceStore.put(symbol, snap);
        optionUpdatesCount++;
        lastOptionUpdateTime = eventTime;

        log.info("OptionPriceUpdated symbol={} S={} K={} call={} put={} eventTime={}", symbol, S, K, call, put, eventTime);

        messaging.convertAndSend("/topic/options", new OptionPayload(symbol, S, K, R, SIGMA, T, call, put, eventTime.toString()));
    }

    public long getOptionUpdatesCount() { return optionUpdatesCount; }
    public Instant getLastOptionUpdateTime() { return lastOptionUpdateTime; }

    public record OptionPayload(String symbol, double S, double K, double r, double sigma, double T, double call, double put, String eventTime) {}
}
