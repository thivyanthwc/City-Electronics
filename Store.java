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
import java.util.Scanner;

public class Store {
    private ArrayList<Product> products = new ArrayList<>();
    private ArrayList<Order> orders = new ArrayList<>();
    private int nextOrderId = 100;

    public void addProduct(Product product) {
        products.add(product);
    }

    public void editProducts(Scanner vSc) {
        System.out.println("1.Add  2.Modify  3.Remove");
        int vC = vSc.nextInt();

        if (vC == 1) { // Add
            System.out.print("Enter product name: ");
            String vN = vSc.next();
            System.out.print("Enter price: ");
            int vPr = vSc.nextInt();
            addProduct(new Product(vN, vPr));
            System.out.println("Product added");
        } else if (vC == 2) { // Modify
            browseProducts();
            System.out.print("Enter product ID: ");
            int vId = vSc.nextInt();
            if (vId >= 0 && vId < products.size()) {
                System.out.print("New name: ");
                products.get(vId).setName(vSc.next());
                System.out.print("New price: ");
                products.get(vId).setPrice(vSc.nextInt());
                System.out.println("Updated");
            } else System.out.println("Not found");
        } else if (vC == 3) { // Remove
            browseProducts();
            System.out.print("Enter product ID: ");
            int vId = vSc.nextInt();
            if (vId >= 0 && vId < products.size()) {
                products.set(vId, null);
                System.out.println("Removed");
            } else System.out.println("Not found");
        }
    }

    public void browseProducts() {
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            if (p != null)
                System.out.println("ID: " + i + " Name: " + p.getName() + " Price: " + p.getPrice());
        }
    }

    public void manageCart(Scanner vSc, Cart cart) {
        browseProducts();
        System.out.print("Enter Product ID: ");
        int vId = vSc.nextInt();
        if (vId >= 0 && vId < products.size() && products.get(vId) != null) {
            System.out.print("Quantity: ");
            int vQ = vSc.nextInt();
            cart.addToCart(products.get(vId), vQ);
        } else System.out.println("Invalid product");
    }

    public void placeOrder(Scanner vSc, Cart cart) {
        if (cart.isEmpty()) {
            System.out.println("Cart empty");
            return;
        }
        System.out.print("Confirm order? (y/n): ");
        char vAns = vSc.next().charAt(0);
        if (vAns == 'y') {
            Order order = new Order(nextOrderId++, cart);
            orders.add(order);
            cart.clear();
            System.out.println("Order placed. Order ID = " + order.getOrderId());
        }
    }

    public void trackOrder(Scanner vSc) {
        System.out.print("Enter Order ID: ");
        int vId = vSc.nextInt();
        for (Order o : orders) {
            if (o.getOrderId() == vId) {
                o.printOrder();
                return;
            }
        }
        System.out.println("Order not found");
    }

    public void viewOrders(Scanner vSc) {
        for (Order o : orders) {
            o.printOrder();
        }
        System.out.print("Change status? (y/n): ");
        char vAns = vSc.next().charAt(0);
        if (vAns == 'y') {
            System.out.print("Enter Order ID: ");
            int vId = vSc.nextInt();
            for (Order o : orders) {
                if (o.getOrderId() == vId) {
                    System.out.print("New status (Placed/Processing/Dispatched): ");
                    o.setStatus(vSc.next());
                    System.out.println("Updated");
                    return;
                }
            }
            System.out.println("Order not found");
        }
    }
}