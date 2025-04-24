package core;

import edu.princeton.cs.algs4.Out;
import edu.princeton.cs.algs4.StdDraw;

import java.io.File;
import java.util.HashMap;
import java.util.Random;


public class Main {
    static String filename = "progress.txt";
    static File file = new File(filename);
    public static void main(String[] args) {
        MainMenu menu = new MainMenu();
        long seed = MainMenu.mainMenuStart();
        World world = new World(seed);
        //World world = new World(12);
        world.addRooms();
        world.addHallways();
        while (true) {
            world.getTileLabel();
                if(StdDraw.hasNextKeyTyped()) {
                    if (StdDraw.nextKeyTyped()=='q') {
                        //Out out = new Out(filename);
                        //out.print("Seed: " + seed);
                        //out.print()
                        System.exit(0);
                        break;
                    }
                }

            world.ter.renderFrame(world.world);
            }

        }
    }


