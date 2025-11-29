package com.Agib.frontend.pools;

import com.badlogic.gdx.utils.Pool;
import com.badlogic.gdx.math.Vector2;
import com.Agib.frontend.obstacles.HomingMissile;

public class HomingMissilePool extends Pool<HomingMissile> {

    @Override
    protected HomingMissile newObject() {

        return new HomingMissile(new Vector2(0, 0));
    }


}
