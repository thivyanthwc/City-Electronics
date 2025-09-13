/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cityelectronics;

/**
 *
 * @author thiof
 */
import java.util.ArrayList;

public class Cart {
    private ArrayList<Product> products = new ArrayList<>();
    private ArrayList<Integer> quantities = new ArrayList<>();

    public void addToCart(Product product, int qty) {
        products.add(product);
        quantities.add(qty);
        System.out.println("Added to cart");
    }

    public void viewCart() {
        int total = 0;
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            int qty = quantities.get(i);
            System.out.println(p.getName() + " x " + qty + " = " + (p.getPrice() * qty));
            total += p.getPrice() * qty;
        }
        System.out.println("Total = " + total);
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    public ArrayList<Product> getProducts() { return products; }
    public ArrayList<Integer> getQuantities() { return quantities; }

    public void clear() {
        products.clear();
        quantities.clear();
    }
}
