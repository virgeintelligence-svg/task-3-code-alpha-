// StockMarket.java
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class StockMarket {
    private Map<String, Stock> stocks;
    private Random random;

    public StockMarket() {
        stocks = new HashMap<>();
        random = new Random();
        initializeStocks();
    }

    private void initializeStocks() {
        stocks.put("AAPL", new Stock("AAPL", "Apple Inc.", 175.34));
        stocks.put("GOOGL", new Stock("GOOGL", "Alphabet Inc.", 141.80));
        stocks.put("MSFT", new Stock("MSFT", "Microsoft Corp.", 378.91));
        stocks.put("AMZN", new Stock("AMZN", "Amazon.com Inc.", 185.20));
        stocks.put("TSLA", new Stock("TSLA", "Tesla Inc.", 245.60));
        stocks.put("META", new Stock("META", "Meta Platforms", 505.95));
        stocks.put("NFLX", new Stock("NFLX", "Netflix Inc.", 625.30));
        stocks.put("NVDA", new Stock("NVDA", "NVIDIA Corp.", 850.45));
    }

    public void simulateMarketMovement() {
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║        MARKET UPDATE                  ║");
        System.out.println("╚═══════════════════════════════════════╝");
        
        for (Stock stock : stocks.values()) {
            double change = (random.nextDouble() - 0.5) * 8;
            double newPrice = stock.getCurrentPrice() * (1 + change / 100);
            newPrice = Math.round(newPrice * 100.0) / 100.0; // Round to 2 decimal places
            stock.updatePrice(newPrice);
        }
        displayMarketData();
    }

    public void displayMarketData() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════════╗");
        System.out.println("║                         MARKET DATA                            ║");
        System.out.println("╠══════════════════════════════════════════════════════════════════╣");
        System.out.println("║ Symbol  Name                 Price     Change  Volume           ║");
        System.out.println("╠══════════════════════════════════════════════════════════════════╣");
        
        for (Stock stock : stocks.values()) {
            String changeStr = String.format("%+6.2f%%", stock.getPriceChange());
            System.out.printf("║ %-6s %-20s $%-8.2f %-8s %-6d ║%n", 
                stock.getSymbol(), stock.getName(), stock.getCurrentPrice(), 
                changeStr, stock.getVolume());
        }
        System.out.println("╚══════════════════════════════════════════════════════════════════╝\n");
    }

    public Stock getStock(String symbol) {
        if (symbol == null) return null;
        return stocks.get(symbol.toUpperCase());
    }

    public void displayAllStocks() {
        displayMarketData();
    }
    
    public Map<String, Stock> getAllStocks() {
        return stocks;
    }
}