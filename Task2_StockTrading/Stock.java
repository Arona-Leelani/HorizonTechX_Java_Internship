package Task2_StockTrading;

public class Stock {
    private String symbol;
    private String name;
    private double price;
    private double changePercent;
    
    public Stock(String symbol, String name, double price) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
        this.changePercent = 0;
    }
    
    public void updatePrice(double newPrice) {
        changePercent = ((newPrice - price) / price) * 100;
        this.price = newPrice;
    }
    
    public String getSymbol() { return symbol; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public double getChangePercent() { return changePercent; }
    
    public void display() {
        System.out.printf("%s (%s) - $%.2f (%.2f%%)\n", 
            symbol, name, price, changePercent);
    }
}