package org.example;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        List<Product> products = FileManager.getProducts();//load products from file
        ShoppingCart cart = new ShoppingCart();//create a shopping cart object
//main program loop
        while (true) {
            System.out.println("\n=======Home Screen======");
            System.out.println("1.Display Products");
            System.out.println("2.Display Cart");
            System.out.println("3.Exit");
            System.out.println("Enter you're choice: ");
            int choice = Integer.parseInt(scan.nextLine());
            // handle user selection
            switch (choice) {
                case 1:
                    displayProducts(products, cart, scan);
                    break;
                case 2:
                    displayCart(cart, scan);
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Please choose a number from 1 to 3.");
            }
        }

    }

    //method for shows the product list
    public static void displayProducts(List<Product> products, ShoppingCart cart, Scanner scan) {
        System.out.println("====Display the products====");
        //shows product list
        for (Product product : products) {
            System.out.println(product);
        }
        while (true) {
            System.out.println("1.Search");
            System.out.println("2.Add to cart");
            System.out.println("3.Back");
            System.out.println("Enter you're choice: ");
            int option = scan.nextInt();
            scan.nextLine();

            if (option == 1) {
                searchProducts(products, scan);

            } else if (option == 2) {
                System.out.println("Enter product sku to add the cart: ");
                String sku = scan.nextLine();
                for (Product product : products) {
                    if (product.getSku().equalsIgnoreCase(sku)) {
                        cart.addToCart(product);
                        System.out.println("Added: " + product.getProductName());
                        break;

                    }
                }

            } else if (option == 3) {
                System.out.println("Enter 3 to back: ");
                break;

            }
        }

    }

    //Search the products
    public static void searchProducts(List<Product> products, Scanner scan) {
        System.out.println("\n===Search Products====");
        System.out.println("Search by: name, department, or max price");
        System.out.println("Enter search value: ");
        String input = scan.nextLine();
        try {
            double price = Double.parseDouble(input);
            for (Product product: products){
                if(product.getPrice() <= price) {
                    System.out.println(product);
                }
            }
        }catch (NumberFormatException e){
          for (Product product : products) {
            //match by name or department
            if (product.getProductName().equalsIgnoreCase(input)
                    || product.getDepartment().equalsIgnoreCase(input)) {
                System.out.println(product);

            }
          }
        }

    }

    //method for show the cart
    public static void displayCart(ShoppingCart cart, Scanner scan) {
        while (true) {
            System.out.println("\n====Cart=====");
            if (cart.getCart().isEmpty()) {
                System.out.println("Cart is empty.");
            } else {
                for (Product product : cart.getCart()) {
                    System.out.println(product);
                }
            }
            System.out.println("Total: $" + cart.getCartTotal());
            System.out.println("\n 1. Remove Item ");
            System.out.println("2.Checkout");
            System.out.println("3. Back");
            int option = scan.nextInt();
            scan.nextLine();
            if (option == 1) {
                System.out.println("Enter Sku to remove: ");
                String sku = scan.nextLine();
                Product toRemove = null;
                for (Product product : cart.getCart()) {
                    if (product.getSku().equalsIgnoreCase(sku)) {
                        toRemove = product;
                        break;
                    }
                }
                if (toRemove != null) {
                    cart.removeFromCart(toRemove);
                    System.out.println("Removed item.");
                } else {
                    System.out.println("Item not found.");
                }
        }else if(option == 2) {
            checkout(cart, scan);
            } else if (option == 3) {
                System.out.println("Enter to go back:");
                break;
            }

        }

    }

    public static void checkout(ShoppingCart cart, Scanner scan) {
        if (cart.getCart().isEmpty()) {
            System.out.println("your cart is empty. Nothing to checkout.");
            return;
        }
        System.out.println("\n====Checkout====");
        for (Product product : cart.getCart()) {
            System.out.println(product);
        }
        double total = cart.getCartTotal();
        System.out.println("Total: $" + total);
        System.out.println("confirm purchase?(yes/no):");
        String input = scan.nextLine();
        if (input.equalsIgnoreCase("yes")) {
            System.out.println("How would you like to pay?(cash/Card):");
            String input1 = scan.nextLine();
            if (input1.equalsIgnoreCase("cash")) {
                while (true) {
                    System.out.println("Enter cash amount: $");
                    try {
                        double cash = Double.parseDouble(scan.nextLine());
                        if (cash < total) {
                            System.out.println("Not enough cash. Try again.");
                        } else {
                            double change = cash - total;
                            System.out.printf("Change: $%.2f%n", change);
                            System.out.println("Payment Successful.");
                            cart.getCart().clear();
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Enter a number.");
                    }
                }
            } else if (input1.equalsIgnoreCase("card")) {
                System.out.println("Enter card number: ");
                String card = scan.nextLine();
                if (card.isEmpty() || card.length() < 12) {
                    System.out.println("Invalid card. Transaction cancelled. ");
                } else {
                    System.out.println("Processing payment.");
                    System.out.println("Payment approved.");
                    cart.getCart().clear();
                    return;
                }
            } else {
                System.out.println("Invalid payment method.");
            }

        } else {
            System.out.println("Checkout cancelled.");
        }
    }
}

