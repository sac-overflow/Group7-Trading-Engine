package com.trading.group3demo.reference;

import java.math.BigDecimal;

public record Security(String symbol, String name, String type, BigDecimal tickSize, int lotSize) {}
