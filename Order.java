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

public class Order {
    private int orderId;
    private String status;
    private ArrayList<Product> products;
    private ArrayList<Integer> quantities;

    public Order(int orderId, Cart cart) {
        this.orderId = orderId;
        this.status = "Placed";
        this.products = new ArrayList<>(cart.getProducts());
        this.quantities = new ArrayList<>(cart.getQuantities());
    }

    public int getOrderId() { return orderId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void printOrder() {
        System.out.println("Order ID: " + orderId + " Status: " + status);
    }
}