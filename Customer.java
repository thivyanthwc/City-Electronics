/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cityelectronics;

/**
 *
 * @author thiof
 */
import java.util.Scanner;

public class Customer extends User {

    private Cart cart;

    public Customer(String username, String password, Store store, Scanner vSc) {
        super(username, password, store, vSc);
        this.cart = new Cart();
    }

    @Override
    public void login() {
        System.out.print("Enter customer username: ");
        String vU = vSc.next();
        System.out.print("Enter customer password: ");
        String vP = vSc.next();

        if (vU.equals(username) && vP.equals(password)) {
            System.out.println("Login Successful");
            menu();
        } else {
            System.out.println("Login failed");
        }
    }

    private void menu() {
        int vOpt;
        while (true) {
            System.out.println("\nCustomer Menu:");
            System.out.println("1. Browse");
            System.out.println("2. Manage Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Place Order");
            System.out.println("5. Track Order");
            System.out.println("0. Logout");

            vOpt = vSc.nextInt();

            if (vOpt == 1) store.browseProducts();
            else if (vOpt == 2) store.manageCart(vSc, cart);
            else if (vOpt == 3) cart.viewCart();
            else if (vOpt == 4) store.placeOrder(vSc, cart);
            else if (vOpt == 5) store.trackOrder(vSc);
            else if (vOpt == 0) break;
            else System.out.println("Invalid Entry");
        }
    }
}