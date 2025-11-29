package com.Agib.frontend.obstacles;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;

public class VerticalLaser extends BaseObstacle {


    public VerticalLaser() {
        super();

        bounds.width = 20;
        bounds.height = 150;
    }



    public VerticalLaser(Vector2 pos, int h) {
        this();
        if (pos != null) {
            this.position.set(pos);
        }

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
