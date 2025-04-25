package core;

import edu.princeton.cs.algs4.StdDraw;

import java.util.HashMap;
import java.util.Random;

import static edu.princeton.cs.algs4.StdOut.print;


public class Main {
    private static final int WIDTH = 70;
    private static final int HEIGHT = 30;
    public static void main(String[] args) {
        MainMenu menu = new MainMenu();
        World world = new World(menu.mainMenuStart());
        //World world = new World(12);
        //StdDraw.setXscale(0, WIDTH);
        //StdDraw.setYscale(0, HEIGHT);
        world.addRooms();
        world.addHallways();
        world.playGame();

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