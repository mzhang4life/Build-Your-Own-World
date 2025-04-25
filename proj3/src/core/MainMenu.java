package core;

import edu.princeton.cs.algs4.StdDraw;

import java.awt.*;

public class MainMenu {

    public static long mainMenuStart() {

        StdDraw.setCanvasSize(800, 600);
        StdDraw.setXscale(0, 70);
        StdDraw.setYscale(0, 30);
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
                key = StdDraw.nextKeyTyped();
                if (key == 'N' | key == 'n') {
                    return enterSeedScreen();
                }
                else if (key == 'L' | key == 'l') {
                    System.out.println("Load Game selected.");
                    break;
                }
                else if (key == 'Q' | key == 'q') {
                    System.exit(0);
                }
            }
        }
        return 0;
    }
    public static long enterSeedScreen() {
        String seed = "";
        StdDraw.clear(StdDraw.BLACK);
        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.setFont(new Font("Arial", Font.BOLD, 25));
        StdDraw.text(30, 20, "Enter Seed (digits), then press S to start:");
        StdDraw.show();

        while (true) {
            if (StdDraw.hasNextKeyTyped()) {
                char key = StdDraw.nextKeyTyped();

                if (key >= '0' && key <= '9') {
                    seed += key;
                } else if (key == 's' || key == 'S') {
                    StdDraw.clear();
                    long seedVal = Long.parseLong(seed);
                    System.out.println("Seed entered: " + seedVal);
                    return seedVal;
                }

                StdDraw.clear(StdDraw.BLACK);
                StdDraw.setPenColor(StdDraw.WHITE);
                StdDraw.setFont(new Font("Arial", Font.BOLD, 25));
                StdDraw.text(30, 20, "Enter Seed (digits), then press S to start:");
                StdDraw.text(30, 10, seed);
                StdDraw.show();
            }
        }
    }
}
