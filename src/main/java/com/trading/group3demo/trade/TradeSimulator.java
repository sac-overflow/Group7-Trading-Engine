package com.trading.group3demo.trade;

import com.trading.group3demo.pricing.PricingService;
import com.trading.group3demo.reference.ReferenceDataService;
import com.trading.group3demo.reference.Security;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class TradeSimulator {

    private static final Logger log = LoggerFactory.getLogger(TradeSimulator.class);
    private static final Map<String, Double> BASE_PRICES = Map.of(
            "AAPL", 175.0, "GOOGL", 140.0, "MSFT", 380.0, "AMZN", 178.0, "NVDA", 880.0,
            "TSLA", 245.0, "META", 495.0, "JPM", 195.0, "V", 270.0, "US10Y", 4.2);

    private final ReferenceDataService referenceDataService;
    private final TradeAuditService tradeAuditService;
    private final PricingService pricingService;
    private final SimpMessagingTemplate messaging;
    private final AtomicLong tradeCounter = new AtomicLong(0);

    public TradeSimulator(ReferenceDataService referenceDataService, TradeAuditService tradeAuditService,
                          PricingService pricingService, SimpMessagingTemplate messaging) {
        this.referenceDataService = referenceDataService;
        this.tradeAuditService = tradeAuditService;
        this.pricingService = pricingService;
        this.messaging = messaging;
    }

    @Scheduled(fixedRate = 3000)
    public void generateTrade() {
        List<String> symbols = referenceDataService.getAllSymbols();
        if (symbols.isEmpty()) return;

        String symbol = symbols.get((int) (Math.random() * symbols.size()));
        Security security = referenceDataService.getSecurity(symbol);
        if (security == null) return;

        String tradeId = "T-" + System.currentTimeMillis() + "-" + tradeCounter.incrementAndGet();
        Instant eventTime = Instant.now();
        double basePrice = BASE_PRICES.getOrDefault(symbol, 100.0);
        double variation = 0.98 + Math.random() * 0.04;
        BigDecimal price = BigDecimal.valueOf(basePrice * variation).setScale(6, RoundingMode.HALF_UP);
        int qty = security.lotSize() * (1 + (int) (Math.random() * 10));

        tradeAuditService.recordTrade(tradeId, symbol, price, qty, "SIMULATOR", eventTime);
        pricingService.onTradeRecorded(symbol, price, eventTime);

        messaging.convertAndSend("/topic/trades", new TradePayload(tradeId, symbol, price, qty, "SIMULATOR", eventTime.toString()));

        log.info("TradeRecorded tradeId={} symbol={} price={} qty={} eventTime={}", tradeId, symbol, price, qty, eventTime);
    }

    public record TradePayload(String tradeId, String symbol, BigDecimal price, int qty, String source, String eventTime) {}
}
