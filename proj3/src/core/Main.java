package core;

import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;

import java.util.Random;

import static core.Room.addRandomRoom;
import core.Room;
import utils.RandomUtils;

public class Main {
    public static void main(String[] args) {
        int WIDTH = 50;
        final int HEIGHT = 50;

        int randomRoomNum = RandomUtils.uniform(new Random(), 10, 20);

        TERenderer ter = new TERenderer();
        ter.initialize(WIDTH, HEIGHT);
        // build your own world!

        // Create grid of tiles (all null to begin with).
        TETile[][] world = new TETile[WIDTH][HEIGHT];

        // Fill grid with NOTHING tiles.
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                world[x][y] = Tileset.NOTHING;
            }
        }

        // Add some tiles to the grid.
//        world[0][1] = Tileset.WALL;     // The # sign.
//        world[3][0] = Tileset.FLOWER;   // The pink flower.
//        world[2][2] = Tileset.MOUNTAIN; // The gray triangle.

        for (int q = 0; q < randomRoomNum; q++) {
            addRandomRoom(world, new Random());
        }
        ter.renderFrame(world);
    }
}
