package com.corales.service;

import com.corales.model.Player;

import java.util.Scanner;

public class RPSClient {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AuthService authService = new AuthService();

        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.print("Choose: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            System.out.print("Username: ");
            String username = scanner.nextLine();

            System.out.print("Password: ");
            String password = scanner.nextLine();

            if (authService.register(username, password)) {
                System.out.println("Registered successfully!");
            } else {
                System.out.println("Username already exists.");
            }

        } else if (choice == 2) {
            System.out.print("Username: ");
            String username = scanner.nextLine();

            System.out.print("Password: ");
            String password = scanner.nextLine();

            Player player = authService.login(username, password);

            if (player != null) {
                System.out.println("Login successful! Welcome " + player.getUsername());
              
            } else {
                System.out.println("Invalid credentials.");
            }
        }
    }
}