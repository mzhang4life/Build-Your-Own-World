package core;

import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.util.Random;

public class Room {

    static int WIDTH = 50;
    static int HEIGHT = 50;

    public static void addRandomRoom(TETile[][] world, Random rand) {
        int randomWidth = RandomUtils.uniform(rand, 4, 8);
        int randomHeight = RandomUtils.uniform(rand, 4, 8);
        int startX = RandomUtils.uniform(rand, 1, WIDTH - randomWidth - 1);
        int startY = RandomUtils.uniform(rand, 1, HEIGHT - randomHeight - 1);

        for (int x = startX; x < randomWidth; x++) {
            for (int y = startY; y < randomHeight; y++) {
                world[x][y] = Tileset.FLOOR;
            }
        }
    }
}
