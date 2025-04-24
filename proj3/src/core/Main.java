package core;

import edu.princeton.cs.algs4.StdDraw;

import java.util.HashMap;
import java.util.Random;


public class Main {
    public static void main(String[] args) {
//        MainMenu menu = new MainMenu();
//        World world = new World(menu.mainMenuStart());
        World world = new World(12);
        world.addRooms();
        world.addHallways();
        char k;
        while (true) {
            world.getTileLabel();
                if(StdDraw.hasNextKeyTyped()) {
                    if (StdDraw.nextKeyTyped()=='q') {
                        System.exit(0);
                        break;
                    }
                }
            world.ter.renderFrame(world.world);
            }

        }
    }


