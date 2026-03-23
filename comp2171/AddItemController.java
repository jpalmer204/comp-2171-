public class AddItemController {
    public String addItem(ShoppingCart cart, Product product, int quantity) {

        // Check if product is in stock
        if (product.getStockQty() < quantity) {
            return "Item is out of stock or insufficient quantity.";
        }

        // Reduce stock
        product.reduceStock(quantity);

        // Add to cart
        cart.addItem(product, quantity);

        return "Item added to cart successfully.";
    }
}