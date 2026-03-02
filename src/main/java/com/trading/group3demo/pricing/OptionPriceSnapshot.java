package com.trading.group3demo.pricing;

import java.time.Instant;

public record OptionPriceSnapshot(String symbol, double S, double K, double r, double sigma, double T,
                                 double call, double put, Instant eventTime) {}
