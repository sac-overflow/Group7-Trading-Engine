# How to Demo Tomorrow

## 1. Run the app
```bash
cd group3demo
./mvnw spring-boot:run
```
App starts on **http://localhost:8081**

## 2. Edit marketdata.csv to trigger updates
- Edit `data/marketdata.csv` (relative to project root)
- Change any `last` value for a symbol
- Save file
- Within 5 seconds: `MarketDataUpdated` in logs and WebSocket `/topic/marketdata` events

## 3. Verify DB trade_audit_log growing
- Connect to MySQL `trading_demo` (root/root)
- Run: `SELECT * FROM trade_audit_log ORDER BY created_at DESC LIMIT 20;`
- Trades appear every 3 seconds from the simulator

## 4. Verify WebSocket topics
- Open **http://localhost:8081/ws-test.html**
- Click **Connect**
- You should see:
  - **TRADE:** JSON every ~3s
  - **MARKET:** JSON when marketdata.csv changes
  - **OPTION:** JSON after each trade (throttled 200ms/symbol)
