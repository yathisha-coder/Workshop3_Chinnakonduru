package org.example;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    public List<Product> cart = new ArrayList<>();
//method to add a product to cart
    public void addToCart(Product product){
           cart.add(product);
    }
    // method to remove a product from the cart
    public void removeFromCart(Product product){
         cart.remove(product);
    }
  //getter method to return the entire cart list
    public List<Product> getCart() {
        return cart;
    }
//method to calculate the total price of all items in the cart
    public double getCartTotal(){
        double total = 0;
        for(Product product :cart){
            total += product.getPrice();
        }
        return total;
    }
}
