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

public class Admin extends User {

    public Admin(String username, String password, Store store, Scanner vSc) {
        super(username, password, store, vSc);
    }

    @Override
    public void login() {
        System.out.print("Enter admin username: ");
        String vU = vSc.next();
        System.out.print("Enter admin password: ");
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
            System.out.println("\nAdmin Menu:");
            System.out.println("1. Edit Products");
            System.out.println("2. View Orders");
            System.out.println("0. Logout");

            vOpt = vSc.nextInt();

            if (vOpt == 1) store.editProducts(vSc);
            else if (vOpt == 2) store.viewOrders(vSc);
            else if (vOpt == 0) break;
            else System.out.println("Invalid Entry");
        }
    }
}