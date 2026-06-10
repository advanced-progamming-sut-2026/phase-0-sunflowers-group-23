package game.world.seasons;

import game.entity.obstacle.Obstacle;
import game.world.playground.Grid;

import java.util.ArrayList;

public abstract class Season {

    private String seasonName;

    private ArrayList<Obstacle> seasonObstacles;


    public abstract void updateWeatherConditions(Grid grid);

    public abstract void setupMap(Grid grid);

}
