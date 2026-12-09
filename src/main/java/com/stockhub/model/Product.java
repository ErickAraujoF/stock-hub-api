package com.stockhub.model;

import java.math.BigDecimal;

public class Product {
    private Long id;
    private String sku;
    private String name;
    private String description;
    private BigDecimal price;
    private int quantity;
    private int minimumStock;
    private boolean active;
}
