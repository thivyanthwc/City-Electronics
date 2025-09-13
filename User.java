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

public abstract class User {
    protected String username;
    protected String password;
    protected Store store;
    protected Scanner vSc;

    public User(String username, String password, Store store, Scanner vSc) {
        this.username = username;
        this.password = password;
        this.store = store;
        this.vSc = vSc;
    }

    public abstract void login();
}