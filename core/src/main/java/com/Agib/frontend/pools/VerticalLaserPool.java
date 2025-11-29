package com.Agib.frontend.pools;

import com.badlogic.gdx.utils.Pool;
import com.Agib.frontend.obstacles.VerticalLaser;

public class VerticalLaserPool extends Pool<VerticalLaser> {

    @Override
    protected VerticalLaser newObject() {

        return new VerticalLaser();
    }



}
