package core;

import edu.princeton.cs.algs4.WeightedQuickUnionUF;
import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

import static core.Hallway.*;

public class World {
    private static final int WIDTH = 70;
    private static final int HEIGHT = 30;
    public WeightedQuickUnionUF roomConnections;
    public HashMap<TETile, Integer> tilesToRooms;
    public TERenderer ter;
    public TETile[][] world;
    public Random random;
    public int totalRooms;
    public ArrayList<Room> rooms;
    public HashMap<Integer, int[]> centerCoordinates;
    public ArrayList<Integer> roomsAdded;

    public World(long seed) {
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
        random = new Random(seed);
    }

    public void addRooms() {
        totalRooms = RandomUtils.uniform(random, 10, 20);
        roomConnections = new WeightedQuickUnionUF(totalRooms);
        for (int i = 0; i < totalRooms; i++) {
            Room r = new Room(world, random, i);
            while (r.willMerge) {
                r = new Room(world, random, i);
            }
            rooms.add(r);
            if (rooms.size() > 1) {
//                connectRooms(world, rooms.getLast(), rooms.get(rooms.size()-2));
            }
            tilesToRooms.putAll(r.getTilesToRooms());
        }
    }



    public void addHallways() {
        roomsAdded = new ArrayList<>();
        for (int j = 0; j <= totalRooms; j++) {
            int firstRoom = RandomUtils.uniform(random, 0, totalRooms);
            roomsAdded.add(firstRoom);
            int secondRoom = RandomUtils.uniform(random, 0, totalRooms);
            roomsAdded.add(secondRoom);
            while (firstRoom == secondRoom) {
                secondRoom = RandomUtils.uniform(random, 0, totalRooms);
            }
            Room r1 = rooms.get(firstRoom);
            Room r2 = rooms.get(secondRoom);
            connectRooms(world, r1, r2);
        }
    }

    public void addWall() {
        addWalls(world);
    }
}
//    public int whichCorners(Room firstRoom, Room secondRoom) {
//    }
//}

// kruskal's with extra hallways

