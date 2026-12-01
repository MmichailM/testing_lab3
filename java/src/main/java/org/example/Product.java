package org.example;

public class Product {
    private String id;
    private String name;
    private float price;
    private int stock;

    public Product(String id, String name, float price, int stock) {
        if (price < 0) {
            throw new IllegalArgumentException("Цена на товар должна быть положительной");
        }

        if (stock < 0) {
            throw new IllegalArgumentException("Количество товара должно быть положительно");
        }

        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getStock() {
        return stock;
    }

    public float getPrice() {
        return price;
    }
}
