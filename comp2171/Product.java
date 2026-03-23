public class Product {
    private int productId;
    private String name;
    private double price;
    private int stockQty;


    public Product(int productId, String name, double price, int stockQty) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stockQty = stockQty;
    }

    // ✅ Getters
    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQty() {
        return stockQty;
    }

    // ✅ Reduce stock after adding to cart
    public void reduceStock(int quantity) {
        this.stockQty -= quantity;
    }
}
    