package core;

import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;

public class MainMenu {

    public static void main(String[] args) {

        StdDraw.setCanvasSize(600, 400);
        StdDraw.setXscale(0, 600);
        StdDraw.setYscale(0, 400);
        StdDraw.clear(StdDraw.BLACK);

        String[] menuItems = {"(N) New Game", "(L) Load Game", "(Q) Quit Game"};

        double x = 300;
        double y = 300;
        double spacing = 50;

        StdDraw.setPenColor(StdDraw.WHITE);
        for (String item : menuItems) {
            StdDraw.text(x, y, item);
            y -= spacing;
        }
    }
}
