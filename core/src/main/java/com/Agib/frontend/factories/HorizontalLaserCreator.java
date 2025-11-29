package com.Agib.frontend.factories;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Pool;
import com.Agib.frontend.obstacles.BaseObstacle;
import com.Agib.frontend.obstacles.HorizontalLaser;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HorizontalLaserCreator implements ObstacleFactory.ObstacleCreator {

    private final Pool<HorizontalLaser> pool = new Pool<HorizontalLaser>() {
        @Override
        protected HorizontalLaser newObject() {

            return new HorizontalLaser(new Vector2(0, 0));
        }
    };

    private final List<HorizontalLaser> activeObstacles = new ArrayList<>();

    @Override
    public BaseObstacle create(float groundTopY, float spawnX, float playerHeight, Random rng) {

        HorizontalLaser obstacle = pool.obtain();


        float minY = groundTopY + 10;
        float maxY = groundTopY + 200;
        float spawnY = minY + rng.nextFloat() * (maxY - minY);


        obstacle.init(spawnX, spawnY);

        activeObstacles.add(obstacle);
        return obstacle;
    }

    @Override
    public void release(BaseObstacle obstacle) {
        if (obstacle instanceof HorizontalLaser) {
            activeObstacles.remove(obstacle);
            pool.free((HorizontalLaser) obstacle);
        }
    }

    @Override
    public void releaseAll() {
        for (HorizontalLaser obs : activeObstacles) {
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
        return obstacle instanceof HorizontalLaser;
    }

    @Override
    public String getName() {
        return "HorizontalLaser";
    }
}
