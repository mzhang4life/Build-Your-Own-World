package core;

import edu.princeton.cs.algs4.WeightedQuickUnionUF;
import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.sql.Array;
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
    public ArrayList<Integer> connected;
    public ArrayList<Integer> toBeConnected;
    public ArrayList<int[]> centers;
    long SEED = 3932444719234613781L;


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
        random = new Random(SEED);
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
            tilesToRooms.putAll(r.getTilesToRooms());
        }
    }

    public void addHallways() {
        connected = new ArrayList<>();
        toBeConnected = new ArrayList<>();
        for (int x = 0; x < rooms.size(); x++) {
            toBeConnected.add(x);
        }
        while (roomConnections.count() != 1) {
            int firstRoomIndex = RandomUtils.uniform(random, 0, Math.max(1, connected.size()));
            int secondRoomIndex = RandomUtils.uniform(random, 0, toBeConnected.size());
            int firstRoom = 0;
            int secondRoom = toBeConnected.get(secondRoomIndex);
            if (!connected.isEmpty()) {
                firstRoom = connected.get(firstRoomIndex);
            }
                Room r1 = rooms.get(firstRoom);
                Room r2 = rooms.get(secondRoom);
                connectRooms(world, r1, r2);
            roomConnections.union(firstRoom, secondRoom);
            connected.add(secondRoom);
            toBeConnected.remove(secondRoomIndex);
            if (connected.isEmpty()) {
                connected.add(0);
                toBeConnected.removeFirst();
            }
        }
    }
    public ArrayList<int[]> centerArray() {
        centers = new ArrayList<>();
        for (Room r : rooms) {
            centers.add(r.getCenter());
        }
        return centers;
    }
    public int determineDistance(int[] center1, int[] center2) {
        return Math.abs(center1[0] - center2[0]) + Math.abs(center1[1] - center2[1]);
    }
    public int getMinDistance(int initialRoom, ArrayList<Integer> needToConnect) {
        ArrayList<Integer> distances = new ArrayList<>();
        ArrayList<Integer> distances2 = new ArrayList<>();
        for (int roomNumber : needToConnect) {
            distances.add(determineDistance(centers.get(initialRoom), centers.get(roomNumber)));
            distances2.add(determineDistance(centers.get(initialRoom), centers.get(roomNumber)));
        }
        distances2.sort(null);
        for (int x = 0; x < distances2.size(); x++) {
            if (distances.get(x).equals(distances2.getFirst())) {
                return needToConnect.get(x);
            }
        }
        return needToConnect.getFirst();

    }
}

