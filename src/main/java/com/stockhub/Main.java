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
        product1.setDescription("RGB gaming keyboard");
        product1.setPrice(new BigDecimal("299.90"));
        product1.setMinimumStock(20);
        System.out.println("Initial Stock:");
        printStock(product1, product2);
        product1.addStock(15);
        System.out.println("After first stock entry:");
        printStock(product1, product2);
        product1.addStock(10);
        System.out.println("After second stock entry:");
        printStock(product1, product2);
        product2.addStock(20);
        System.out.println("After third stock entry:");
        printStock(product1, product2);
        product1.addStock(5);
        System.out.println("After fourth stock entry:");
        printStock(product1, product2);

        System.out.println("Current Stock:");
        printStock(product1, product2);
        product1.removeStock(20);
        System.out.println("After first stock removal:");
        printStock(product1, product2);
        product1.removeStock(10);
        System.out.println("After second stock removal:");
        printStock(product1, product2);
        product2.removeStock(30);
        System.out.println("After third stock removal:");
        printStock(product1, product2);
        product1.removeStock(35);
        System.out.println("After fourth stock removal:");
        printStock(product1, product2);

        System.out.println("Low stock check:");
        System.out.println(product1.getSku() + ": " + product1.isLowStock());
        System.out.println(product2.getSku() + ": " + product2.isLowStock());
        product1.addStock(9);
        printStockStatus(product1);
        product1.addStock(11);
        printStockStatus(product1);
        product1.addStock(1);
        printStockStatus(product1);
        product1.removeStock(1);
        printStockStatus(product1);
        product1.removeStock(1);
        printStockStatus(product1);

        product1.deactivate();
        assert !product1.isActive();

        product1.deactivate();
        assert !product1.isActive();
        assert product2.isActive();

        product1.activate();
        assert product1.isActive();

        product1.activate();
        assert product1.isActive();
        assert product2.isActive();

        System.out.println("Activation tests passed.");
    }

    private static void printProduct(Product product) {
        System.out.println("ID: " + product.getId() + "\n" +
                "SKU: " + product.getSku() + "\n" +
                "Name: " + product.getName() + "\n" +
                "Description: " + product.getDescription() + "\n" +
                "Price: " + product.getPrice() + "\n" +
                "Quantity: " + product.getQuantity() + "\n" +
                "Minimum Stock: " + product.getMinimumStock() + "\n" +
                "Active: " + product.isActive());
    }

    private static void printStock(Product product1, Product product2) {
        System.out.println(product1.getSku() + ": " + product1.getQuantity() + "\n" + product2.getSku() + ": " + product2.getQuantity());
    }

    private static void printStockStatus(Product product) {
        System.out.println("SKU: " + product.getSku() + "\n" +
                "Quantity: " + product.getQuantity() + "\n" +
                "Minimum Stock: " + product.getMinimumStock() + "\n" +
                "Low Stock: " + product.isLowStock());
    }
}