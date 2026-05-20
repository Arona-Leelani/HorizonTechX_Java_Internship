package Task2_StockTrading;

import java.util.*;

class Holding {
    Stock stock;
    int shares;
    
    Holding(Stock stock, int shares) {
        this.stock = stock;
        this.shares = shares;
    }
    
    double getValue() { return stock.getPrice() * shares; }
}

public class Portfolio {
    private ArrayList<Holding> holdings = new ArrayList<>();
    private double cashBalance;
    
    public Portfolio(double initialCash) {
        this.cashBalance = initialCash;
    }
    
    public void buy(Stock stock, int shares) {
        double cost = stock.getPrice() * shares;
        if (cost > cashBalance) {
            System.out.println("❌ Insufficient funds! Need $" + cost);
            return;
        }
        
        cashBalance -= cost;
        for (Holding h : holdings) {
            if (h.stock.getSymbol().equals(stock.getSymbol())) {
                h.shares += shares;
                System.out.println("✅ Added " + shares + " shares to " + stock.getSymbol());
                return;
            }
        }
        holdings.add(new Holding(stock, shares));
        System.out.println("✅ Bought " + shares + " shares of " + stock.getSymbol());
    }
    
    public void sell(Stock stock, int shares) {
        for (Holding h : holdings) {
            if (h.stock.getSymbol().equals(stock.getSymbol())) {
                if (h.shares < shares) {
                    System.out.println("❌ You only have " + h.shares + " shares!");
                    return;
                }
                h.shares -= shares;
                cashBalance += stock.getPrice() * shares;
                System.out.println("✅ Sold " + shares + " shares of " + stock.getSymbol());
                if (h.shares == 0) holdings.remove(h);
                return;
            }
        }
        System.out.println("❌ You don't own any " + stock.getSymbol());
    }
    
    public void displayPortfolio() {
        System.out.println("\n📈 YOUR PORTFOLIO");
        System.out.println("Cash: $" + String.format("%.2f", cashBalance));
        System.out.println("Holdings:");
        double totalValue = cashBalance;
        if (holdings.isEmpty()) {
            System.out.println("  (no stocks owned)");
        }
        for (Holding h : holdings) {
            double value = h.getValue();
            totalValue += value;
            System.out.printf("  %s: %d shares @ $%.2f = $%.2f\n", 
                h.stock.getSymbol(), h.shares, h.stock.getPrice(), value);
        }
        System.out.println("Total Portfolio Value: $" + String.format("%.2f", totalValue));
    }
}