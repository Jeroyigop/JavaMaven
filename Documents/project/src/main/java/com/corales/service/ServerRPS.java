package com.corales;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

import com.corales.model.Message;
import com.corales.model.Player;
import com.corales.service.FileService;
import com.corales.service.GameService;
import com.google.gson.Gson;

public class ServerRPS {

    public static void main(String[] args) throws Exception {

        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("Waiting for 2 players...");

        Socket p1Socket = serverSocket.accept();
        System.out.println("Player 1 connected");

        Socket p2Socket = serverSocket.accept();
        System.out.println("Player 2 connected");

        BufferedReader in1 = new BufferedReader(new InputStreamReader(p1Socket.getInputStream()));
        PrintWriter out1 = new PrintWriter(p1Socket.getOutputStream(), true);

        BufferedReader in2 = new BufferedReader(new InputStreamReader(p2Socket.getInputStream()));
        PrintWriter out2 = new PrintWriter(p2Socket.getOutputStream(), true);

        Gson gson = new Gson();

        Player p1 = new Player(in1.readLine());
        Player p2 = new Player(in2.readLine());

        for (int round = 1; round <= 5; round++) {

            Message roundMsg = new Message("ROUND");
            roundMsg.text = "ROUND " + round;

            out1.println(gson.toJson(roundMsg));
            out2.println(gson.toJson(roundMsg));

            Message m1 = gson.fromJson(in1.readLine(), Message.class);
            Message m2 = gson.fromJson(in2.readLine(), Message.class);

            int result = GameService.getWinner(m1.move, m2.move);

            Message r1 = new Message("RESULT");
            Message r2 = new Message("RESULT");

            if (result == 1) {
                p1.score++;
                r1.text = "WIN";
                r2.text = "LOSE";
            } else if (result == 2) {
                p2.score++;
                r1.text = "LOSE";
                r2.text = "WIN";
            } else {
                r1.text = "DRAW";
                r2.text = "DRAW";
            }

            out1.println(gson.toJson(r1));
            out2.println(gson.toJson(r2));
        }

        Message f1 = new Message("FINAL");
        f1.score1 = p1.score;
        f1.score2 = p2.score;

        Message f2 = new Message("FINAL");
        f2.score1 = p2.score;
        f2.score2 = p1.score;

        out1.println(gson.toJson(f1));
        out2.println(gson.toJson(f2));

        String winner;
        if (p1.score > p2.score) winner = p1.name;
        else if (p2.score > p1.score) winner = p2.name;
        else winner = "DRAW";

        Message endMsg = new Message("END");
        endMsg.text = winner + " WINS THE MATCH";

        out1.println(gson.toJson(endMsg));
        out2.println(gson.toJson(endMsg));

        FileService.saveResult(p1, p2, winner);

        p1Socket.close();
        p2Socket.close();
        serverSocket.close();
    }
}