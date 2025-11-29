package com.Agib.frontend.pools;

import com.badlogic.gdx.utils.Pool;
import com.badlogic.gdx.math.Vector2;
import com.Agib.frontend.obstacles.HorizontalLaser;

public class HorizontalLaserPool extends Pool<HorizontalLaser> {

    @Override
    protected HorizontalLaser newObject() {

        return new HorizontalLaser(new Vector2(0, 0));
    }



}
