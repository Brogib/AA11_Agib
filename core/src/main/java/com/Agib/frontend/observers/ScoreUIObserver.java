package com.Agib.frontend.observers;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Disposable;

public class ScoreUIObserver implements Disposable {
    private BitmapFont font;
    private SpriteBatch batch;

    public ScoreUIObserver() {
        font = new BitmapFont();
        font.getData().setScale(2);
        font.setColor(Color.WHITE);
        batch = new SpriteBatch();
    }


    public void render(int score, int coins) {
        batch.begin();


        font.setColor(Color.WHITE);
        font.draw(batch, "Score: " + score + "m", 20, 460);


        font.setColor(Color.YELLOW);
        font.draw(batch, "Coins: " + coins, 20, 430);

        font.setColor(Color.WHITE);
        batch.end();
    }


    public void render(int score) {
        render(score, 0);
    }

    @Override
    public void dispose() {
        font.dispose();
        batch.dispose();
    }
}
