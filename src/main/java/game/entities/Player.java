package game.entities;

import game.enums.Difficultie;

import java.util.HashMap;
import java.util.Map;

public class Player {
    private String name;
    //map zur speicherung des highscores erstellen um jedes game einzeln speichern zu können
    private Map<String, Integer> highscores = HashMap.newHashMap(6);

    public Player(){}

    public Player(String name){
        this.name = name;

        fillMap();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, Integer> getHighscoreMap() {
        return highscores;
    }

    public void setHighscoreMap(Map<String, Integer> highscores) {
        this.highscores = highscores;
    }

    public void setHighscore(int highscore, Difficultie difficultie, boolean botFlag) {
        if (botFlag) {
            switch (difficultie){
                case EASY -> highscores.put("easy-bot", highscore);
                case MID -> highscores.put("mid-bot", highscore);
                case HARD -> highscores.put("hard-bot", highscore);
            }
        } else {
            switch (difficultie){
                case EASY -> highscores.put("easy", highscore);
                case MID -> highscores.put("mid", highscore);
                case HARD -> highscores.put("hard", highscore);
            }
        }
    }

    public int getHighscore(Difficultie difficultie, boolean botFlag) {
        if (botFlag) {
            switch (difficultie){
                case EASY -> {
                    return highscores.get("easy-bot");
                }
                case MID -> {
                    return highscores.get("mid-bot");
                }
                case HARD -> {
                    return highscores.get("hard-bot");
                }
            }
        } else {
            switch (difficultie){
                case EASY -> {
                    return highscores.get("easy");
                }
                case MID -> {
                    return highscores.get("mid");
                }
                case HARD -> {
                    return highscores.get("hard");
                }
            }
        }
        return -1;
    }

    private void fillMap() {
        highscores.put("easy", 0);
        highscores.put("mid", 0);
        highscores.put("hard", 0);
        highscores.put("easy-bot", 0);
        highscores.put("mid-bot", 0);
        highscores.put("hard-bot", 0);
    }
}
