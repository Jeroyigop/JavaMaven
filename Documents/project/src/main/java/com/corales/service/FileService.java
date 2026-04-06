package com.corales.service;

import com.corales.model.Player;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileService {

    private static final String RESULT_FILE = "results.txt";

    public void saveResult(Player p1, Player p2, String winner) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RESULT_FILE, true))) {

            String line = p1.getUsername() + " (" + p1.getScore() + ") vs "
                        + p2.getUsername() + " (" + p2.getScore() + ") -> Winner: "
                        + winner;

            writer.write(line);
            writer.newLine();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}