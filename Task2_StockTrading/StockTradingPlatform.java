package Task2_StockTrading;

import java.util.*;

public class StockTradingPlatform {
    private static HashMap<String, Stock> market = new HashMap<>();
    private static Portfolio portfolio;
    private static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        initializeMarket();
        portfolio = new Portfolio(10000);
        
        while (true) {
            System.out.println("\n=== STOCK TRADING PLATFORM ===");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            
            int choice;

try {
    choice = sc.nextInt();
} catch (Exception e) {
    System.out.println("❌ Please enter a valid number!");
    sc.nextLine();
    continue;
}
            switch (choice) {
                case 1: viewMarket(); break;
                case 2: buyStock(); break;
                case 3: sellStock(); break;
                case 4: portfolio.displayPortfolio(); break;
                case 5: System.out.println("Goodbye!"); System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void initializeMarket() {
        market.put("AAPL", new Stock("AAPL", "Apple Inc.", 175.50));
        market.put("GOOGL", new Stock("GOOGL", "Google", 138.25));
        market.put("MSFT", new Stock("MSFT", "Microsoft", 330.80));
        market.put("AMZN", new Stock("AMZN", "Amazon", 145.90));
        
        // Simulate random price changes
        Random rand = new Random();
        for (Stock s : market.values()) {
            double change = (rand.nextDouble() - 0.5) * 10;
            s.updatePrice(s.getPrice() + change);
        }
    }
    
    private static void viewMarket() {
        System.out.println("\n📊 MARKET DATA");
        for (Stock s : market.values()) {
            s.display();
        }
    }
    
    private static void buyStock() {
        viewMarket();
        System.out.print("\nEnter stock symbol: ");
        String symbol = sc.next().toUpperCase();
        System.out.print("Number of shares: ");
        int shares = sc.nextInt();
        
        Stock stock = market.get(symbol);
        if (stock != null) {
            portfolio.buy(stock, shares);
        } else {
            System.out.println("❌ Invalid symbol! Try: AAPL, GOOGL, MSFT, AMZN");
        }
    }
    
    private static void sellStock() {
        System.out.print("Enter stock symbol: ");
        String symbol = sc.next().toUpperCase();
        System.out.print("Number of shares: ");
        int shares = sc.nextInt();
        
        Stock stock = market.get(symbol);
        if (stock != null) {
            portfolio.sell(stock, shares);
        } else {
            System.out.println("❌ Invalid symbol!");
        }
    }
}
