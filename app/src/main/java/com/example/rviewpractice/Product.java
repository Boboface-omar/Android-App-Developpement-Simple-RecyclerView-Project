package com.example.rviewpractice;

//Etape 01 : Modele Product.java
public class Product {
    // Attributs
    private String name;
    private double price;
    private int imageResource;
    private boolean isInCart;

    // Constructeur
    public Product(String name, double price, int imageResource, boolean isInCart) {
        this.name = name;
        this.price = price;
        this.imageResource = imageResource;
        this.isInCart = isInCart;
    }

    // Getters
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getImageResource() { return imageResource; }
    public boolean isInCart() { return isInCart; }

    // Setter pour isInCart
    public void setInCart(boolean inCart) { isInCart = inCart; }
}
