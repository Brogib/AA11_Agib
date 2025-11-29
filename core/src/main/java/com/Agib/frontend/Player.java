package com.Agib.frontend;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class Player {
    private Vector2 position;
    private Vector2 velocity;
    private float gravity = 2000f;
    private float force = 4500f;
    private float maxVerticalSpeed = 700f;

    private Rectangle collider;
    private float width = 64f;
    private float height = 64f;

    private Animation<TextureRegion> runAnimation;
    private TextureRegion flyTexture;
    private TextureRegion currentFrame;
    private float stateTime;
    private boolean isOnGround = false;
    private float rotation = 0f;
    private float baseSpeed = 300f;
    private float distanceTraveled = 0f;
    private boolean isDead = false;
    private Vector2 startPosition;

    public float getX() { return position.x; }
    public void setX(float x) { this.position.x = x; }
    public float getY() { return position.y; }
    public void setY(float y) { this.position.y = y; }

    public Player(Vector2 startPosition) {
        this.startPosition = new Vector2(startPosition);
        this.position = new Vector2(startPosition);
        this.collider = new Rectangle(position.x, position.y, width, height);
        this.velocity = new Vector2(baseSpeed, 0);

        initializeAnimations();
    }

    private void initializeAnimations() {
        Texture runningTexture = new Texture(Gdx.files.internal("run.png"));
        TextureRegion[][] runFrames2D = TextureRegion.split(runningTexture, 36, 36);

        TextureRegion[] runningFrames = new TextureRegion[4];
        for (int i = 0; i < 4; i++) {
            runningFrames[i] = runFrames2D[0][i];
        }
        runAnimation = new Animation<>(0.1f, runningFrames);
        runAnimation.setPlayMode(Animation.PlayMode.LOOP);

        Texture flyTextureImg = new Texture(Gdx.files.internal("fly.png"));
        flyTexture = new TextureRegion(flyTextureImg);

        currentFrame = flyTexture;
        stateTime = 0f;
    }

    public void update(float delta, boolean isFlying) {
        if (!isDead) {
            updateDistanceAndSpeed(delta);
            applyGravity(delta);




            updatePosition(delta);
            updateRotation();
            updateAnimation(delta);
            updateCollider();
        }
    }


    private void fly(float delta) {
        if (!isDead) {
            velocity.y += force * delta;
            isOnGround = false;
        }
    }


    public void fly() {
        fly(Gdx.graphics.getDeltaTime());
    }

    private void updateAnimation(float delta) {
        stateTime += delta;
        if (isOnGround) {
            currentFrame = runAnimation.getKeyFrame(stateTime, true);
        } else {
            currentFrame = flyTexture;
        }
    }

    private void updateRotation() {
        if (velocity.y < -100) {
            rotation = -25f;
        } else {
            rotation = 0f;
        }
    }

    private void updateDistanceAndSpeed(float delta) {
        distanceTraveled += velocity.x * delta;
    }

    private void updatePosition(float delta) {
        position.x += velocity.x * delta;
        position.y += velocity.y * delta;
    }

    private void applyGravity(float delta) {
        velocity.y -= gravity * delta;
        velocity.x = baseSpeed;

        if (velocity.y < -maxVerticalSpeed) velocity.y = -maxVerticalSpeed;
        if (velocity.y > maxVerticalSpeed) velocity.y = maxVerticalSpeed;
    }

    private void updateCollider() {
        collider.setPosition(position.x + 10, position.y + 5);
        collider.setSize(width - 20, height - 10);
    }

    public void checkBoundaries(Ground ground, float ceilingY) {
        if (ground.isColliding(collider)) {
            position.y = ground.getTopY() - 5;
            velocity.y = 0;
            isOnGround = true;
        } else {
            isOnGround = false;
        }

        if (position.y + height > ceilingY) {
            position.y = ceilingY - height;
            velocity.y = 0;
        }
    }

    public void render(SpriteBatch batch) {
        if (currentFrame != null) {
            batch.draw(currentFrame,
                position.x, position.y,
                width / 2, height / 2,
                width, height,
                1f, 1f,
                rotation);
        }
    }

    public void renderShape(ShapeRenderer shapeRenderer) {
        shapeRenderer.setColor(0f, 1f, 0f, 0.5f);
        shapeRenderer.rect(collider.x, collider.y, collider.width, collider.height);
    }

    public void die() {
        isDead = true;
        velocity.x = 0;
        velocity.y = 0;
    }

    public float getDistanceTraveled() { return distanceTraveled / 10f; }
    public float getHeight() { return height; }
    public Rectangle getCollider() { return collider; }
    public boolean isDead() { return isDead; }
    public Vector2 getPosition() { return position; }
    public void reset() {
        this.position.set(startPosition);
        this.velocity.set(baseSpeed, 0);
        this.isDead = false;
        this.distanceTraveled = 0f;
        this.rotation = 0f;
        this.stateTime = 0f;
        updateCollider();
    }
}
