package com.Agib.frontend.pools;

import com.badlogic.gdx.utils.Pool;
import com.badlogic.gdx.math.Vector2;
import com.Agib.frontend.Coin;

public class CoinPool extends Pool<Coin> {

    @Override
    protected Coin newObject() {

        return new Coin(new Vector2(0, 0));
    }


    public Coin obtain(float x, float y) {
        Coin coin = super.obtain();
        coin.setPosition(x, y);
        coin.setActive(true);
        return coin;
    }




}
