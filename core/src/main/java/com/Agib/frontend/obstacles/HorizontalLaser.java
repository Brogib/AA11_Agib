package com.Agib.frontend.obstacles;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;

public class HorizontalLaser extends BaseObstacle {


    public HorizontalLaser(Vector2 pos) {
        this();
        if (pos != null) {
            this.position.set(pos);
        }
    }


    public HorizontalLaser() {
        super();

        bounds.width = 150;
        bounds.height = 20;
    }

    @Override
    public void update(float delta) {

        bounds.setPosition(position.x, position.y);
    }

    @Override
    public void render(ShapeRenderer shapeRenderer) {
        shapeRenderer.rect(position.x, position.y, bounds.width, bounds.height);
    }
}
