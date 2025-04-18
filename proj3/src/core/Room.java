package core;

import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.util.Random;

public class Room {

    static int WIDTH = 50;
    static int HEIGHT = 50;
    static int numWall = 0;
    static int numFloor = 0;

    public static void addRandomRoom(TETile[][] world, Random rand) {
        int randomWidth = RandomUtils.uniform(rand, 4, 8);
        int randomHeight = RandomUtils.uniform(rand, 4, 8);
        int startX = RandomUtils.uniform(rand, 1, WIDTH - randomWidth - 1);
        int startY = RandomUtils.uniform(rand, 1, HEIGHT - randomHeight - 1);

        for (int x = startX; x < startX + randomWidth; x++) {
            for (int y = startY; y < startY + randomHeight; y++) {
                if (world[x][y] == Tileset.WALL) {
                    world[x][y] = Tileset.FLOOR;
                    numWall = numWall - 1;
                }
                if (x == startX) {
                    world[x][y] = Tileset.WALL;
                    numWall = numWall + 1;
                }
                if (y == startY) {
                    world[x][y] = Tileset.WALL;
                    numWall = numWall + 1;
                }
                else {
                    world[x][y] = Tileset.FLOOR;
                    numFloor = numFloor + 1;
                }
            }
        }

    }

}
