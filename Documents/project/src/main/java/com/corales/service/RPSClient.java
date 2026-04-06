package com.corales;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import com.corales.model.Message;
import com.google.gson.Gson;

public class RPSClient {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));

        Gson gson = new Gson();


        System.out.print("Enter your name: ");
        out.println(userInput.readLine());

        String json;
        while ((json = in.readLine()) != null) {
            Message msg = gson.fromJson(json, Message.class);

            switch (msg.type) {

                case "ROUND":
                    System.out.println("\n" + msg.text);
                    System.out.println("[0] Rock  [1] Paper  [2] Scissors");

                    int choice;
                    while (true) {
                        try {
                            System.out.print("Enter choice: ");
                            choice = Integer.parseInt(userInput.readLine());
                            if (choice >= 0 && choice <= 2) break;
                        } catch (Exception e) {}
                        System.out.println("Invalid input!");
                    }

                    Message send = new Message("MOVE");
                    send.move = choice;
                    out.println(gson.toJson(send));
                    break;

                case "RESULT":
                    System.out.println("Result: " + msg.text);
                    break;

                case "FINAL":
                    System.out.println("Final Score: " + msg.score1 + " - " + msg.score2);
                    break;

                case "END":
                    System.out.println(msg.text);
                    break;

                default:
                    System.out.println(msg.text);
            }
        }

        socket.close();
    }
}
