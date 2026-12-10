package com.stockhub;
import com.stockhub.model.Product;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to StockHub!\nStock management system\nApplication started successfully.");

        Product product1 = new Product("KEY-001",
                "Mechanical Keyboard",
                "RGB mechanical keyboard",
                new BigDecimal("249.90"),
                35,
                10);

        Product product2 = new Product("MOU-001",
                "Wireless Mouse",
                "Wireless optical mouse",
                new BigDecimal("89.90"),
                80,
                15);

        printProduct(product1);
        printProduct(product2);
        product1.setName("Gaming Keyboard");
        product1.setDescription("RGB gaming Keyboard");
        product1.setPrice(new BigDecimal("299.90"));
        product1.setMinimumStock(20);
        printProduct(product1);
        printProduct(product2);

       /* System.out.println("ID: " + product1.getId()+"\n" +
                "SKU: " + product1.getSku() + "\n" +
                "Name: " + product1.getName() + "\n" +
                "Description: " + product1.getDescription() + "\n" +
                "Price: " + product1.getPrice() + "\n" +
                "Quantity: " + product1.getQuantity() + "\n" +
                "Minimum Stock: " + product1.getMinimumStock() + "\n" +
                "Active: " + product1.isActive());


        System.out.println("ID: " + product.getId()+"\n" +
                "SKU: " + product.getSku() + "\n" +
                "Name: " + product.getName() + "\n" +
                "Description: " + product.getDescription() + "\n" +
                "Price: " + product.getPrice() + "\n" +
                "Quantity: " + product.getQuantity() + "\n" +
                "Minimum Stock: " + product.getMinimumStock() + "\n" +
                "Active: " + product.isActive());*/
    }
    private static void printProduct(Product product){
        System.out.println("ID: " + product.getId()+"\n" +
                "SKU: " + product.getSku() + "\n" +
                "Name: " + product.getName() + "\n" +
                "Description: " + product.getDescription() + "\n" +
                "Price: " + product.getPrice() + "\n" +
                "Quantity: " + product.getQuantity() + "\n" +
                "Minimum Stock: " + product.getMinimumStock() + "\n" +
                "Active: " + product.isActive());
    }

}