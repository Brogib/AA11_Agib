package com.Agib.frontend.factories;

import com.badlogic.gdx.utils.Pool;
import com.Agib.frontend.obstacles.BaseObstacle;
import com.Agib.frontend.obstacles.VerticalLaser;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class VerticalLaserCreator implements ObstacleFactory.ObstacleCreator {

    private final Pool<VerticalLaser> pool = new Pool<VerticalLaser>() {
        @Override
        protected VerticalLaser newObject() {

            return new VerticalLaser();
        }
    };

    private final List<VerticalLaser> activeObstacles = new ArrayList<>();

    @Override
    public BaseObstacle create(float groundTopY, float spawnX, float playerHeight, Random rng) {

        VerticalLaser obstacle = pool.obtain();



        obstacle.init(spawnX, groundTopY);

        activeObstacles.add(obstacle);
        return obstacle;
    }

    @Override
    public void release(BaseObstacle obstacle) {
        if (obstacle instanceof VerticalLaser) {
            activeObstacles.remove(obstacle);
            pool.free((VerticalLaser) obstacle);
        }
    }

    @Override
    public void releaseAll() {
        for (VerticalLaser obs : activeObstacles) {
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
        return obstacle instanceof VerticalLaser;
    }

    @Override
    public String getName() {
        return "VerticalLaser";
    }
}
