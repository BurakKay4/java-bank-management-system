/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject42;
import java.util.Scanner;
import java.util.*;
import java.io.*;
/**
 *
 * @author SAMSUNG
 */
public class Mavenproject42 {

    static ArrayList<Account> accounts = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
            while(true) {
            System.out.println("\n1-Hesap Ekle\n2-Para Yatır\n3-Para Çek\n4-Listele\n5-Kaydet\n0-Çıkış");
            int secim = scanner.nextInt();
            switch(secim) {
                case 1: addAccount(); break;
                case 2: depositMoney(); break;
                case 3: withdrawMoney(); break;
                case 4: listAccounts(); break;
                case 5: saveToFile(); break;
                case 0: return;
            }
    
    
       
    }
 
            
}
public static void addAccount() {
    System.out.print("İsim: ");
    String name = scanner.next();
    System.out.print("ID: ");
    int id = scanner.nextInt();

    accounts.add(new Account(name, id, 0));
}


public static void depositMoney() {
    System.out.print("ID gir: ");
    int id = scanner.nextInt();

    for(Account acc : accounts) {
        if(acc.getId() == id) {
            System.out.print("Miktar: ");
            acc.deposit(scanner.nextDouble());
        }
    }
}

public static void withdrawMoney() {
    System.out.print("ID gir: ");
    int id = scanner.nextInt();

    for(Account acc : accounts) {
        if(acc.getId() == id) {
            System.out.print("Miktar: ");
            acc.withdraw(scanner.nextDouble());
        }
    }
}
public static void listAccounts() {
    for(Account acc : accounts) {
        acc.showInfo();
    }
}
public static void saveToFile() {
    try {
        FileWriter writer = new FileWriter("accounts.txt");

        for(Account acc : accounts) {
            writer.write(acc.toFileString() + "\n");
        }

        writer.close();
        System.out.println("Kaydedildi!");
    } catch(Exception e) {
        e.printStackTrace();
    }
}

}


