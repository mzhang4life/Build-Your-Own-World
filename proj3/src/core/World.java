package core;

import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.util.Random;

public class World {
    private static final int WIDTH = 50;
    private static final int HEIGHT = 50;
    private static final long SEED = 2000;

    public static void main(String[] args) {
        TERenderer ter = new TERenderer();
        ter.initialize(WIDTH, HEIGHT);

        TETile[][] world = new TETile[WIDTH][HEIGHT];
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                world[x][y] = Tileset.NOTHING;
            }
        }

        Random random = new Random(SEED);
        int randomRoomNum = RandomUtils.uniform(random, 20, 40);
        Room roomGenerator = new Room(randomRoomNum);

        for (int i = 0; i < randomRoomNum; i++) {
            roomGenerator.addRandomRoom(world, random, i);
        }
        ter.renderFrame(world);
    }
}
