package core;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.Out;
import edu.princeton.cs.algs4.StdDraw;
import tileengine.Tileset;

import java.io.File;
import java.util.HashMap;
import java.util.Random;

import static edu.princeton.cs.algs4.StdOut.print;


public class Main {
    private static final int WIDTH = 70;
    private static final int HEIGHT = 30;
    public static World map;
    public static String filename = "progress.txt";
    public static File file = new File(filename);
    public static Out out;
    public static String input;
    public static long WorldSEED;
    public static boolean toggle = false;
    public static void main(String[] args) {
        while (true) {
            input = MainMenu.mainMenuStart();
            if (input.equals("load")) {
                if (file.exists()) {
                    In in = new In(file);
                    if (in.hasNextLine()) {
                        String savedStr = in.readLine();
                        String[] arr = savedStr.split(" ");
                        WorldSEED = Long.parseLong(arr[0]);
                        map = new World(WorldSEED);
                        map.addRooms();
                        map.addHallways();
                        map.addCoins();
                        map.createAvatar(new int[]{Integer.parseInt(arr[1]), Integer.parseInt(arr[2])});
                        for (int x = 3; x < arr.length; x++) {
                            map.changeDirection(arr[x].charAt(0));
                        }
                        in.close();
                        break;
                    }
                } else {
                    MainMenu.cannotLoad();
                    while (true) {
                        if (StdDraw.hasNextKeyTyped()) {
                            char key = Character.toLowerCase(StdDraw.nextKeyTyped());
                            if (key == 'b') {
                                break;
                            }
                        }
                    }
                }
            } else {
                WorldSEED = Long.parseLong(input);
                map = new World(WorldSEED);
                map.addRooms();
                map.addHallways();
                map.createAvatar(map.rooms.getFirst().getCenter());
                map.addCoins();
                break;
            }
        }
        MainMenu.informationScreen();
        while (true) {
            if (StdDraw.hasNextKeyTyped()) {
                char key = Character.toLowerCase(StdDraw.nextKeyTyped());
                if (key == 's') {
                    break;
                }
            }
        }
        playGame();
    }
    public static void playGame() {
        map.ter.renderFrame(map.world);
        char prevKey = ' ';
        World filteredWorld = new World(map.world);
        if(file.exists()) {
            In in1 = new In(file);
            if (in1.hasNextLine()) {
                String savedStr = in1.readLine();
                String[] arr = savedStr.split(" ");
                out = new Out(filename);
                out.print(arr[0]);
                for (int x = 1; x < arr.length; x++) {
                    out.print(" " + arr[x]);
                }
            }
        }
        else {
            out = new Out(filename);
            out.print(WorldSEED);
            out.print(" " + World.avatarSpot.getX());
            out.print(" " + World.avatarSpot.getY());
        }
        while (true) {
            map.getTileLabel();
            while (StdDraw.hasNextKeyTyped()) {
                char key = StdDraw.nextKeyTyped();
                key = Character.toLowerCase(key);
                if (key == 'w') {
                    out.print(" w");
                }
                else if (key == 'd') {
                    out.print(" d");
                }
                else if (key == 's') {
                    out.print(" s");
                }
                 else if (key == 'a') {
                     out.print(" a");
                }
                if (key == 'q' && prevKey == ':') {
                    out.close();
                    System.exit(0);
                }
                map.changeDirection(key);
                if ((key == 't' && !toggle) || (key != 't' && toggle)) {
                    toggle = true;
                    filteredWorld = new World(map.world);
                }
                else if (key == 't') {
                    toggle = false;
                }
                prevKey = key;
            }
            if (toggle) {
                map.ter.renderFrame(filteredWorld.world);
            } else {
                map.ter.renderFrame(map.world);
            }

            if (map.collectedCoins == map.totalCoins) {
                map.showWinScreen();
                System.exit(0);
                break;
            }
        }
    }
}
