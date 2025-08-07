package Lib;

// Represents a product in the catalog. Immutable.
public final class Product {
    private final String productId;   // Unique product ID
    private final String productName; // Product name
    private final double price;       // Unit price

    // Ensures product fields are valid
    private void checkRep(){
        if(productId == null || productId.isBlank()){
            throw new RuntimeException("RI violated : productId cannot be blank.");
        }
        if(productName == null || productName.isBlank()){
            throw new RuntimeException("RI violated : productName cannot be blank.");
        }
        if(price < 0){
            throw new RuntimeException("RI violated : price cannot be negative.");
        }
    }

    public Product(String productId ,String productName , double price){
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        checkRep();
    }

    public String getProductId(){ return productId; }
    public String getProductName(){ return productName; }
    public double getPrice(){ return price; }

    // Products are equal if their productId is equal
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product product = (Product) obj;
        return this.productId.equals(product.productId);
    }
}
