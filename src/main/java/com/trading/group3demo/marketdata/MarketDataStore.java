package com.trading.group3demo.marketdata;

import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;

@Component
public class MarketDataStore {

    private final ConcurrentHashMap<String, MarketDataSnapshot> store = new ConcurrentHashMap<>();

    public void put(String symbol, MarketDataSnapshot snap) { store.put(symbol, snap); }
    public MarketDataSnapshot get(String symbol) { return store.get(symbol); }
}
