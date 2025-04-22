package core;

import java.util.HashMap;
import java.util.Random;


public class Main {
    public static void main(String[] args) {
        World world = new World();
        world.addRooms();
        world.addHallways();
//        world.addWall();
        world.ter.renderFrame(world.world);
    }
}

