/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject42;

/**
 *
 * @author SAMSUNG
 */
public class Account {
    private String name;
    private int id;
    private double balance;

    public Account(String name, int id, double balance) {
        this.name = name;
        this.id = id;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if(amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Yetersiz bakiye!");
        }
    }

    public void showInfo() {
        System.out.println("ID: " + id + " | İsim: " + name + " | Bakiye: " + balance);
    }

    public String toFileString() {
        return name + "," + id + "," + balance;
}
    public int getId() {
    return id;
}
}