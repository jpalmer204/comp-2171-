public class ViewCartController {

    public void viewCart(ShoppingCart cart) {

        if (cart.getItems().isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.println("----- Shopping Cart -----");

        for (CartItem item : cart.getItems()) {
            System.out.println(
                item.getProduct().getName() +
                " | Price: $" + item.getProduct().getPrice() +
                " | Quantity: " + item.getQuantity()
            );
        }

        System.out.println("-------------------------");
        System.out.println("Total: $" + cart.getTotal());
    }
}