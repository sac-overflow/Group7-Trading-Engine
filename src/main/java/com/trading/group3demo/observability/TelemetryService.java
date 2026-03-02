package com.trading.group3demo.observability;

import com.trading.group3demo.marketdata.MarketDataPoller;
import com.trading.group3demo.pricing.PricingService;
import com.trading.group3demo.trade.TradeAuditService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class TelemetryService {

    private static final Logger log = LoggerFactory.getLogger(TelemetryService.class);

    private final TradeAuditService tradeAuditService;
    private final MarketDataPoller marketDataPoller;
    private final PricingService pricingService;

    public TelemetryService(TradeAuditService tradeAuditService, MarketDataPoller marketDataPoller, PricingService pricingService) {
        this.tradeAuditService = tradeAuditService;
        this.marketDataPoller = marketDataPoller;
        this.pricingService = pricingService;
    }

    @Scheduled(fixedRate = 10000)
    public void logTelemetry() {
        long totalTrades = tradeAuditService.countTrades();
        var lastTrade = tradeAuditService.getLastTradeTime();
        long marketUpdates = marketDataPoller.getMarketUpdatesCount();
        long optionUpdates = pricingService.getOptionUpdatesCount();
        var lastMarket = marketDataPoller.getLastMarketUpdateTime();
        var lastOption = pricingService.getLastOptionUpdateTime();

        String lastT = lastTrade != null ? lastTrade.toString() : "N/A";
        String lastM = lastMarket != null ? lastMarket.toString() : "N/A";
        String lastO = lastOption != null ? lastOption.toString() : "N/A";

        log.info("Telemetry: totalTrades={} lastTradeTime={} marketUpdatesCount={} optionUpdatesCount={} lastMarketUpdateTime={} lastOptionUpdateTime={}",
                totalTrades, lastT, marketUpdates, optionUpdates, lastM, lastO);
    }
}
