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

public class Main {
    static Scanner vSc = new Scanner(System.in);
    static Store store = new Store();

    public static void main(String[] args) {
        int vChoice;

        // Preload 5 grocery products
        store.addProduct(new Product("Headphones", 7500));
        store.addProduct(new Product("Speakers", 6250));
        store.addProduct(new Product("Adapters", 2250));
        store.addProduct(new Product("Connectors", 650));
        store.addProduct(new Product("Cases", 1099));

        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("0. Exit");
            vChoice = vSc.nextInt();

            if (vChoice == 1) {
                Admin admin = new Admin("admin", "1234", store, vSc);
                admin.login();
            } else if (vChoice == 2) {
                Customer cust = new Customer("cust", "1111", store, vSc);
                cust.login();
            } else if (vChoice == 0) {
                System.out.println("Thank you for visiting City Electronics");
                break;
            } else {
                System.out.println("Invalid Entry");
            }
        }
    }
}