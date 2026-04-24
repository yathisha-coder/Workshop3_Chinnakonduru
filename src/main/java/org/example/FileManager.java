package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    //Creating a method to read products from csv file
    public static List<Product> getProducts(){
        //Creating a list to store products objects
        List<Product> products = new ArrayList<>();
        try{
            //open the file for reading
            BufferedReader reader = new BufferedReader(new FileReader("src/main/resources/products.csv"));
            String input;
            //reach each line of the file until there are no more lines
            while ((input = reader.readLine()) != null){
                //split the line using "|" as a delimiter
                String[] parts = input.split("\\|");
                //Extract individual values from the array
                String sku = parts[0];
                String productName = parts[1];
                double price = Double.parseDouble(parts[2]);
                String department = parts[3];
                //create a new product object using extract data
                Product product = new Product(sku, productName, price,department);
                products.add(product);//add the product to a list
            }
            reader.close();//close the reader
        }catch (IOException e){//handles file related errors
            System.out.println("There was a problem reading the products file.");
        }
        catch (Exception ex){//handles the other unexpected errors
            System.out.println("Something went wrong with the file.");
        }
        return products;//return to the list of products
    }
    //Method for a new product to the csv file
    public static void writeProduct(Product product){
        try{
            File file = new File("src/main/resources/products.csv");
            FileWriter fileWriter = new FileWriter(file, true);
            if(file.length()>0){
                fileWriter.write(System.lineSeparator());
            }
            //file format
            fileWriter.write(String.format("%s|%s|%f|%s",product.getSku(),
                    product.getProductName(),product.getPrice(),product.getDepartment()));
            fileWriter.close();

        }
        catch (IOException ex){
            System.out.println("Error writing to file.");
        }

    }
}
