package core;

import java.util.HashMap;
import java.util.Random;


public class Main {
    public static void main(String[] args) {
//        MainMenu menu = new MainMenu();
//        World world = new World(menu.mainMenuStart());
        World world = new World(12);
        world.addRooms();
        world.addHallways();
        world.addWall();
        world.ter.renderFrame(world.world);
    }
}

