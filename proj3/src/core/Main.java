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
    public static String saveName = "save.txt";
    public static File saveFile = new File(saveName);
    public static String currName = "curr.txt";
    public static File currFile = new File(currName);
    public static Out outSave;
    public static Out outCurr;
    public static String input;
    public static long WorldSEED;
    public static boolean toggle = true;
    public static void main(String[] args) {
        while (true) {
            input = MainMenu.mainMenuStart();
            if (input.equals("load")) {
                if (saveFile.exists()) {
                    In in = new In(saveFile);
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
        if(!saveFile.exists()) {
            outSave = new Out(saveName);
            outSave.print(WorldSEED);
            outSave.print(" " + World.avatarSpot.getX());
            outSave.print(" " + World.avatarSpot.getY());
            outSave.close();
        }
        outCurr = new Out(currName);
        outCurr.print(WorldSEED);
        outCurr.print("/" + World.avatarSpot.getX());
        outCurr.print("/" + World.avatarSpot.getY());
        while (true) {
            map.getTileLabel();
            while (StdDraw.hasNextKeyTyped()) {
                char key = StdDraw.nextKeyTyped();
                key = Character.toLowerCase(key);
                if (key == 'w') {
                    outCurr.print("/w");
                }
                else if (key == 'd') {
                    outCurr.print("/d");
                }
                else if (key == 's') {
                    outCurr.print("/s");
                }
                 else if (key == 'a') {
                     outCurr.print("/a");
                }
                if (key == 'q' && prevKey == ':') {
                    outCurr.close();
                    In in2 = new In(saveFile);
                    String savedStr = in2.readLine();
                    String[] arr2 = savedStr.split(" ");
                    Out out = new Out(saveName);
                    In in = new In(currFile);
                    if (in.hasNextLine()) {
                        String line = in.readLine();
                        String[] arr = line.split("/");
                        if (!arr[0].equals(arr2[0])) {
                            out.print(arr[0]);
                            out.print(" " + arr[1]);
                            out.print(" " + arr[2]);
                        }
                        else {
                            out.print(arr2[0]);
                            for (int x = 1; x < arr2.length; x++) {
                                out.print(" " + arr2[x]);
                            }
                        }
                        for (int y = 1; y < arr.length; y++) {
                            out.print(" " + arr[y]);
                        }
                    }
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
                //out.print(" win");
                System.exit(0);
                break;
            }
        }
    }
}
