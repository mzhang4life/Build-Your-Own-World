package core;

import edu.princeton.cs.algs4.StdDraw;

import java.util.HashMap;
import java.util.Random;

import static edu.princeton.cs.algs4.StdOut.print;


public class Main {
    public static void main(String[] args) {
//        MainMenu menu = new MainMenu();
//        World world = new World(menu.mainMenuStart());
        World world = new World(1202002);
        world.addRooms();
        world.addHallways();
        world.playGame();

//        while (true) {
//            if (StdDraw.hasNextKeyTyped()) {
//                char key = StdDraw.nextKeyTyped();
//                world.changeDirection(key);
//                world.ter.renderFrame(world.world);
//            }
//        }

//        char k;
//
//        while (true) {
//            world.getTileLabel();
//                if(StdDraw.hasNextKeyTyped()) {
//                    if (StdDraw.nextKeyTyped()=='q') {
//                        System.exit(0);
//                        break;
//                    }
//                }
//            world.ter.renderFrame(world.world);
//            }
        }
    }