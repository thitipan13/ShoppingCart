package Lib;
import java.util.ArrayList;
/*
 * คลาสทำหน้าที่เป็นแคตตาล็อกสินค้า
 */

public class ProductCatalog {
    private ArrayList<Product>  products = new ArrayList<>();

    // Ensures no duplicate products and products list is valid
    private void checkRep(){
        if(products == null){
            throw new RuntimeException("RI violated : products list cannot be null.");
        }
        for (int i =0; i < products.size();i++){
            for(int j = i +1 ; j < products.size();j++){
                if (products.get(i).equals(products.get(j))){
                    throw new RuntimeException("RI violated : catalog contains duplicate products.");
                }
            }
        }
    }
    public ProductCatalog(){
        checkRep();
    }

    // Add a product if not already in the catalog
    public void addProduct(Product product){
        if (product != null && !products.contains(product)){
            products.add(product);
        }
        checkRep();
    }

    // Find product by ID, or return null if not found
    public Product findById(String productId){
        for (Product p : products){
            if (p.getProductId().equals(productId)){
                return p;
            }
        }
        return null ;
    }
}
