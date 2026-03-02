package com.trading.group3demo.reference;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ReferenceDataService {

    private static final Logger log = LoggerFactory.getLogger(ReferenceDataService.class);

    private final JdbcTemplate jdbcTemplate;
    private final ConcurrentHashMap<String, Security> securityCache = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Customer> customerCache = new ConcurrentHashMap<>();

    public ReferenceDataService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostConstruct
    public void loadReferenceData() {
        List<Security> securities = jdbcTemplate.query(
                "SELECT symbol, name, type, tick_size, lot_size FROM security_master",
                (rs, rn) -> new Security(rs.getString("symbol"), rs.getString("name"), rs.getString("type"),
                        rs.getBigDecimal("tick_size"), rs.getInt("lot_size")));
        securities.forEach(s -> securityCache.put(s.symbol(), s));
        log.info("Loaded {} securities into cache", securityCache.size());

        List<Customer> customers = jdbcTemplate.query(
                "SELECT customer_id, name, account_type, status FROM customer_master",
                (rs, rn) -> new Customer(rs.getString("customer_id"), rs.getString("name"),
                        rs.getString("account_type"), rs.getString("status")));
        customers.forEach(c -> customerCache.put(c.customerId(), c));
        log.info("Loaded {} customers into cache", customerCache.size());
    }

    public Security getSecurity(String symbol) { return securityCache.get(symbol); }
    public List<String> getAllSymbols() { return List.copyOf(securityCache.keySet()); }
    public Customer getCustomer(String customerId) { return customerCache.get(customerId); }
}
