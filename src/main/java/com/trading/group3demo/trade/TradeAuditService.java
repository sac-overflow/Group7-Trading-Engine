package com.trading.group3demo.trade;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.Instant;

@Service
public class TradeAuditService {

    private final JdbcTemplate jdbcTemplate;
    private static final String INSERT_SQL = """
            INSERT INTO trade_audit_log (trade_id, symbol, price, qty, source, event_time)
            VALUES (?, ?, ?, ?, ?, ?)
            ON DUPLICATE KEY UPDATE trade_id = trade_id
            """;

    public TradeAuditService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void recordTrade(String tradeId, String symbol, BigDecimal price, int qty, String source, Instant eventTime) {
        jdbcTemplate.update(INSERT_SQL, tradeId, symbol, price, qty, source, Timestamp.from(eventTime));
    }

    public long countTrades() {
        Long c = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM trade_audit_log", Long.class);
        return c != null ? c : 0;
    }

    public Instant getLastTradeTime() {
        try {
            Timestamp ts = jdbcTemplate.queryForObject("SELECT MAX(created_at) FROM trade_audit_log", Timestamp.class);
            return ts != null ? ts.toInstant() : null;
        } catch (Exception e) {
            return null;
        }
    }
}
