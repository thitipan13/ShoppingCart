import Lib.*;

public class Lab {
    public static void main(String[] args) {
        Product a = new Product("P001", "Apple", 10.0);
        Product b = new Product("P002", "Soda", 5.0);
        Product c = new Product("P003", "Bread", 20.0);

        ProductCatalog catalog = new ProductCatalog();
        catalog.addProduct(a);
        catalog.addProduct(b);
        catalog.addProduct(c);
        // catalog.addProduct(a); // Cannot add duplicate products

        CartItem item1 = new CartItem(catalog.findById("P001"), 2);
        CartItem item2 = new CartItem(b, 3);
        
        System.out.println("Cart Items:");
        System.out.println(item1.getProduct().getProductName() + " x" + item1.getQuantity());
        System.out.println(item2.getProduct().getProductName() + " x" + item2.getQuantity());
    }
}
