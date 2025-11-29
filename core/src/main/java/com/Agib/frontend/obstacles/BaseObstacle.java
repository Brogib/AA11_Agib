package com.Agib.frontend.obstacles;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Pool;

public abstract class BaseObstacle implements Pool.Poolable {
    protected Vector2 position;
    protected Vector2 velocity;
    protected Rectangle bounds;

    public BaseObstacle() {
        position = new Vector2();
        velocity = new Vector2();
        bounds = new Rectangle();
    }

    public abstract void update(float delta);
    public abstract void render(ShapeRenderer shapeRenderer);



    public void render(SpriteBatch batch) {
    }

    public void init(float x, float y) {
        this.position.set(x, y);
        this.bounds.setPosition(x, y);
        this.velocity.set(0, 0);
    }

    public boolean isColliding(Rectangle other) {
        return bounds.overlaps(other);
    }

    public boolean isOffScreenCamera(float cameraLeftX) {
        return position.x + bounds.width < cameraLeftX;
    }

    public Vector2 getPosition() {
        return position;
    }

    @Override
    public void reset() {
        position.set(0, 0);
        velocity.set(0, 0);
        bounds.setPosition(0, 0);
    }
}
