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
        world.addRooms();
        world.addHallways();
        world.playGame();
        }
    }