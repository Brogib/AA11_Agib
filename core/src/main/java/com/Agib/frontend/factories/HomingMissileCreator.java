package com.Agib.frontend.factories;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Pool;
import com.Agib.frontend.obstacles.BaseObstacle;
import com.Agib.frontend.obstacles.HomingMissile;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HomingMissileCreator implements ObstacleFactory.ObstacleCreator {

    private final Pool<HomingMissile> pool = new Pool<HomingMissile>() {
        @Override
        protected HomingMissile newObject() {

            return new HomingMissile(new Vector2(0, 0));
        }
    };

    private final List<HomingMissile> activeObstacles = new ArrayList<>();

    @Override
    public BaseObstacle create(float groundTopY, float spawnX, float playerHeight, Random rng) {

        HomingMissile obstacle = pool.obtain();


        float spawnY = groundTopY + 300;
        obstacle.init(spawnX, spawnY);

        activeObstacles.add(obstacle);
        return obstacle;
    }

    @Override
    public void release(BaseObstacle obstacle) {
        if (obstacle instanceof HomingMissile) {
            activeObstacles.remove(obstacle);
            pool.free((HomingMissile) obstacle);
        }
    }

    @Override
    public void releaseAll() {
        for (HomingMissile obs : activeObstacles) {
            pool.free(obs);
        }
        activeObstacles.clear();
    }

    @Override
    public List<? extends BaseObstacle> getInUse() {
        return activeObstacles;
    }

    @Override
    public boolean supports(BaseObstacle obstacle) {
        return obstacle instanceof HomingMissile;
    }

    @Override
    public String getName() {
        return "HomingMissile";
    }
}
