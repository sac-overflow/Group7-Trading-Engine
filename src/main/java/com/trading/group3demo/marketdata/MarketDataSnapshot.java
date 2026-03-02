package com.trading.group3demo.marketdata;

import java.math.BigDecimal;
import java.time.Instant;

public record MarketDataSnapshot(String symbol, BigDecimal bid, BigDecimal ask, BigDecimal last, BigDecimal close, Instant eventTime) {}
