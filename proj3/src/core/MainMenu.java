package core;

import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;

import java.awt.*;

public class MainMenu {

    public static void main(String[] args) {

        StdDraw.setCanvasSize(600, 400);
        StdDraw.setXscale(0, 600);
        StdDraw.setYscale(0, 400);
        StdDraw.clear(StdDraw.BLACK);

        String[] menuItems = {"(N) New Game", "(L) Load Game", "(Q) Quit Game"};
        String csText = "CS 61B: BYOW";

        double x = 300;
        double y = 300;
        double spacing = 50;

        StdDraw.setFont(new Font("Arial", Font.PLAIN, 30));

        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.text(x, y, csText);
        StdDraw.setFont(new Font("Arial", Font.PLAIN, 20));

        for (String item : menuItems) {
            StdDraw.text(x, y-100, item);
            y -= spacing;
        }

    }
}
