package core;

import edu.princeton.cs.algs4.StdDraw;

import java.awt.*;

public class MainMenu {

    public static String mainMenuStart() {

        StdDraw.setCanvasSize(800, 600);
        StdDraw.setXscale(0, 69);
        StdDraw.setYscale(0, 29);
        StdDraw.clear(StdDraw.BLACK);

        String[] menuItems = {"(N) New Game", "(L) Load Game", "(Q) Quit Game"};
        String csText = "CS 61B: BYOW";
        String enterSeed = "Enter seed followed by S";

        double x = 30;
        double y = 20;
        double spacing = 5;

        StdDraw.setFont(new Font("Arial", Font.BOLD, 30));

        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.text(x, y, csText);
        StdDraw.setFont(new Font("Arial", Font.BOLD, 20));

        for (String item : menuItems) {
            StdDraw.text(x, y - 5, item);
            y -= spacing;
        }

        StdDraw.show();

        char key;
        while (true) {
            if (StdDraw.hasNextKeyTyped()) {
                key = Character.toLowerCase(StdDraw.nextKeyTyped());
                if (key == 'n') {
                    return enterSeedScreen();
                }
                else if (key == 'l') {
                    System.out.println("Load Game selected.");
                    return "load";
                }
                else if (key == 'q') {
                    System.exit(0);
                }
            }
        }
    }
    public static String enterSeedScreen() {
        String seed = "";
        StdDraw.clear(StdDraw.BLACK);
        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.setFont(new Font("Arial", Font.BOLD, 25));
        StdDraw.text(30, 20, "Enter Seed (digits), then press s to continue:");
        StdDraw.show();

        while (true) {
            if (StdDraw.hasNextKeyTyped()) {
                char key = StdDraw.nextKeyTyped();

                if (key >= '0' && key <= '9') {
                    seed += key;
                } else if (key == 's' || key == 'S') {
                    StdDraw.clear();
                    System.out.println("Seed entered: " + seed);
                    return seed;
                }

                StdDraw.clear(StdDraw.BLACK);
                StdDraw.setPenColor(StdDraw.WHITE);
                StdDraw.setFont(new Font("Arial", Font.BOLD, 25));
                StdDraw.text(30, 20, "Enter Seed (digits), then press s to continue:");
                StdDraw.text(30, 10, seed);
                StdDraw.show();
            }
        }
    }
    public static void informationScreen() {
        StdDraw.clear(StdDraw.BLACK);
        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.setFont(new Font("Arial", Font.BOLD, 25));
        StdDraw.text(30, 25, "collect all coins to win");
        StdDraw.text(30, 20, "w: up, s: down, a: left, d: right");
        StdDraw.text(30, 15, "t to toggle FOV, :q to quit and save");
        StdDraw.text(30, 10, "press s to start");
        StdDraw.show();
        }
    public static void cannotLoad() {
        StdDraw.clear(StdDraw.BLACK);
        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.setFont(new Font("Arial", Font.BOLD, 25));
        StdDraw.text(30, 20, "You have no save files");
        StdDraw.text(30, 10, "press b to return to the main menu");
        StdDraw.show();
    }
    }

