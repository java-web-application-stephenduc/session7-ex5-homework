package com.re.ex5.model;

public class Dish {
    private String name;
    private String category;
    private double price;
    private String imageUrl;

    public Dish() {
    }

    public Dish(String name, String category) {
        this.name = name;
        this.category = category;
    }

    public Dish(String name, String category, double price, String imageUrl) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.imageUrl = imageUrl;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}