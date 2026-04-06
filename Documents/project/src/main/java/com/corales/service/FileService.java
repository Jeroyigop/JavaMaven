package com.corales.service;


import java.io.FileWriter;
import com.google.gson.Gson;
import com.corales.model.Player;
import com.corales.model.GameResult;


public class FileService {

    public static void saveResult(Player p1, Player p2, String winner) throws Exception {
        Gson gson = new Gson();

        GameResult result = new GameResult(
            p1.name, p2.name,
            p1.score, p2.score,
            winner
        );

        try (FileWriter fw = new FileWriter("results.json", true)) {
            fw.write(gson.toJson(result) + "\n");
        }
    }
}