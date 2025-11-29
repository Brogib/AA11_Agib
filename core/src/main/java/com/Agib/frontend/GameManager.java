package com.Agib.frontend;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;
import com.Agib.frontend.services.BackendService;
import java.util.ArrayList;
import java.util.List;

public class GameManager {
    private static GameManager instance;
    private int score;
    private boolean gameActive;
    private List<com.Agib.frontend.observers.ScoreUIObserver> observers;


    private BackendService backendService;
    private String currentPlayerId = null;
    private int coinsCollected = 0;


    private GameManager() {
        score = 0;
        gameActive = false;
        observers = new ArrayList<>();

        backendService = new BackendService();
    }

    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }
        return instance;
    }


    public void addObserver(com.Agib.frontend.observers.ScoreUIObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers() {
        for (com.Agib.frontend.observers.ScoreUIObserver observer : observers) {

            observer.render(score, coinsCollected);
        }
    }


    public void startGame() {
        score = 0;

        coinsCollected = 0;
        gameActive = true;
    }

    public void stopGame() {
        gameActive = false;
    }

    public void setScore(int distance) {
        if (gameActive) {
            this.score = distance;
            notifyObservers();
        }
    }

    public int getScore() {
        return score;
    }

    public boolean isGameActive() {
        return gameActive;
    }


    public int getCoins() {
        return coinsCollected;
    }


    public void addCoin() {
        coinsCollected++;
        Gdx.app.log("GameManager", "COIN COLLECTED! Total: " + coinsCollected);
        notifyObservers();
    }


    public void registerPlayer(String username) {
        backendService.createPlayer(username, new BackendService.RequestCallback() {
            @Override
            public void onSuccess(String response) {
                try {

                    JsonValue json = new JsonReader().parse(response);
                    currentPlayerId = json.getString("playerId");
                    Gdx.app.log("GameManager", "Player Registered ID: " + currentPlayerId);
                } catch (Exception e) {
                    Gdx.app.error("GameManager", "Failed to parse player ID", e);
                }
            }

            @Override
            public void onError(String error) {
                Gdx.app.error("GameManager", "Registration Failed: " + error);
            }
        });
    }


    public void endGame() {
        if (currentPlayerId == null) {
            Gdx.app.error("GameManager", "Cannot submit score: Player ID is null (Guest mode?)");
            return;
        }


        int distance = score;
        int finalScoreValue = distance + (coinsCollected * 10);

        Gdx.app.log("GameManager", "Submitting Score... Dist: " + distance + ", Coins: " + coinsCollected + ", Final: " + finalScoreValue);

        backendService.submitScore(currentPlayerId, finalScoreValue, coinsCollected, distance, new BackendService.RequestCallback() {
            @Override
            public void onSuccess(String response) {
                Gdx.app.log("GameManager", "Score Submitted Successfully!");
            }

            @Override
            public void onError(String error) {
                Gdx.app.error("GameManager", "Score Submission Failed: " + error);
            }
        });
    }
}
