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
    public static String input;
    public static long WorldSEED;
    public static boolean toggle = false;
    public static void main(String[] args) {
        input = MainMenu.mainMenuStart();
        if (input.equals("load")) {
            if(file.exists()) {
                In in = new In(file);
                if (in.hasNextLine()) {
                    String savedStr = in.readLine();
                    String[] arr = savedStr.split(" ");
                    WorldSEED = Long.parseLong(arr[0]);
                    map = new World(WorldSEED);
                    map.addRooms();
                    map.addHallways();
                    map.addCoins();
                    map.createAvatar(new int[] {Integer.parseInt(arr[1]), Integer.parseInt(arr[2])});
                    for (int x = 3; x < arr.length; x++) {
                        map.changeDirection(arr[x].charAt(0));
                    }
                    in.close();
                }
            }
        }
        else {
            WorldSEED = Long.parseLong(input);
            map = new World(WorldSEED);
            map.addRooms();
            map.addHallways();
            map.createAvatar(map.rooms.getFirst().getCenter());
            map.addCoins();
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
        Out out = new Out(filename);
        out.print(WorldSEED);
        out.print(" " + World.avatarSpot.getX());
        out.print(" " + World.avatarSpot.getY());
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
                /*switch (key) {
                    case ('w'):
                        out.print(" w");
                    case ('d'):
                        out.print(" d");
                    case ('s'):
                        out.print(" s");
                    case ('a'):
                        out.print(" a");
                }*/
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
                break;
            }
        }
    }
}
