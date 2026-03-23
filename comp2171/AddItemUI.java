public class AddItemUI {
    public static void main(String[] args) {

        // Sample products
        Product p1 = new Product(1, "Dashcam X", 150.00, 10);
        Product p2 = new Product(2, "Dashcam Pro", 250.00, 5);

        ShoppingCart cart = new ShoppingCart();

        AddItemController addController = new AddItemController();
        ViewCartController viewController = new ViewCartController();

        // Simulate adding items
        addController.addItem(cart, p1, 2);
        addController.addItem(cart, p2, 1);

        // View cart
        viewController.viewCart(cart);
    }
}