package core;

import edu.princeton.cs.algs4.WeightedQuickUnionUF;
import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

import static core.Hallway.addHorizontalHallway;
import static core.Hallway.connectRooms;

public class World {
    private static final int WIDTH = 70;
    private static final int HEIGHT = 50;
    public WeightedQuickUnionUF roomConnections;
    public HashMap<TETile, Integer> tilesToRooms;
    public TERenderer ter;
    public TETile[][] world;
    public Random random;
    public int totalRooms;
    public ArrayList<Room> rooms;

    public World() {
        rooms = new ArrayList<>();
        tilesToRooms = new HashMap<TETile, Integer>();
        ter = new TERenderer();
        ter.initialize(WIDTH, HEIGHT);
        world = new TETile[WIDTH][HEIGHT];
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                world[x][y] = Tileset.NOTHING;
            }
        }
        random = new Random();
    }

    public void addRooms() {
        totalRooms = RandomUtils.uniform(random, 20, 35);
        roomConnections = new WeightedQuickUnionUF(totalRooms);
        for (int i = 0; i < totalRooms; i++) {
            Room r = new Room(world, random, i);
//            connectRooms(world, r, r-1);
            while (r.willMerge) {
                r = new Room(world, random, i);
            }
            rooms.add(r);
            tilesToRooms.putAll(r.getTilesToRooms());
        }
    }

    public void addHallways() {
        for (int i = 0; i < totalRooms; i++) {
            int firstRoom = RandomUtils.uniform(random, 0, totalRooms - 1);
            int secondRoom = RandomUtils.uniform(random, 0, totalRooms - 1);
            while (firstRoom == secondRoom) {
                secondRoom = RandomUtils.uniform(random, 0, totalRooms - 1);
            }
            Room r1 = rooms.get(firstRoom);
            Room r2 = rooms.get(secondRoom);
            connectRooms(world, r1, r2);
        }
    }
}
//    public int whichCorners(Room firstRoom, Room secondRoom) {
//    }
//}

