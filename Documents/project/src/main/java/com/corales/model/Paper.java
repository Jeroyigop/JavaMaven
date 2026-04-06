package com.corales.model;


public class Rock extends GameMove {

    public Rock() {
        super("Rock");
    }

    @Override
    public int compare(GameMove other) {
        if (other instanceof Rock) {
            return 0; // Tie
        } else if (other instanceof Paper) {
            return -1; // Paper beats Rock
        } else if (other instanceof Scissors) {
            return 1; // Rock beats Scissors
        }
        return 0;
    }
}