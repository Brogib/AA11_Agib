package com.Agib.frontend.obstacles;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.Agib.frontend.Player;

public class HomingMissile extends BaseObstacle {
    private Player target;
    private float speed = 200f;


    private TextureRegion texture;
    private float rotation = 0f;

    public HomingMissile(Vector2 startPos) {
        this();
        if (startPos != null) {
            this.position.set(startPos);
        }
    }

    public HomingMissile() {
        super();
        bounds.width = 30;
        bounds.height = 30;



        Texture img = new Texture(Gdx.files.internal("missile.png"));
        texture = new TextureRegion(img);
    }

    public void setTarget(Player target) {
        this.target = target;
    }

    @Override
    public void update(float delta) {
        if (target != null) {
            Vector2 direction = new Vector2(target.getPosition());
            direction.sub(this.position);
            direction.nor();

            velocity.set(direction).scl(speed);
            position.mulAdd(velocity, delta);


            rotation = velocity.angleDeg();
        }
        bounds.setPosition(position.x, position.y);
    }


    @Override
    public void render(SpriteBatch batch) {
        batch.draw(texture,
            position.x, position.y,
            bounds.width / 2, bounds.height / 2,
            bounds.width, bounds.height,
            1f, 1f,
            rotation);
    }

    @Override
    public void render(ShapeRenderer shapeRenderer) {


    }

    @Override
    public void reset() {
        super.reset();
        target = null;
        rotation = 0f;
    }
}
