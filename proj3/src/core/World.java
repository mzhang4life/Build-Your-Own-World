package core;

import edu.princeton.cs.algs4.Out;
import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.WeightedQuickUnionUF;
import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.io.File;
import java.sql.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

import static core.Hallway.*;
import static edu.princeton.cs.algs4.StdOut.print;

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
    public long WorldSEED;
    public static Avatar avatarSpot;
    public boolean toggle;


    public World(long SEED) {
        WorldSEED = SEED;
        StdDraw.clear();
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
    public World(TETile[][] prevWorld) {
        StdDraw.clear();
        world = new TETile[WIDTH][HEIGHT];
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                world[x][y] = Tileset.NOTHING;
            }
        }
        int top = Math.min(HEIGHT - 1, avatarSpot.getY() + 5);
        int bottom = Math.max(0, avatarSpot.getY() - 5);
        int right = Math.min(WIDTH - 1, avatarSpot.getX() + 5);
        int left = Math.max(0, avatarSpot.getX() - 5);
        int[] avatarCoords = new int[]{avatarSpot.getX(), avatarSpot.getY()};
        for (int x = left; x <= right; x++) {
            for (int y = bottom; y <= top; y++) {
                int[] coords = new int[]{x, y};
                if (determineDistance(avatarCoords, coords) <= 5) {
                    world[x][y] = prevWorld[x][y];
                }
            }

        }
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
        centers = new ArrayList<>();
        for (Room r : rooms) {
            centers.add(r.getCenter());
        }
    }

    public void addHallways() {
        connected = new ArrayList<>();
        toBeConnected = new ArrayList<>();
        for (int x = 0; x < rooms.size(); x++) {
            toBeConnected.add(x);
        }
        while (roomConnections.count() != 1) {
            int firstRoom = 0;
            if (!connected.isEmpty()) {
                firstRoom = connected.getLast();
            }
            int secondRoom = getMinDistance(firstRoom, toBeConnected);
            Room r1 = rooms.get(firstRoom);
            Room r2 = rooms.get(secondRoom);
            connectRooms(world, r1, r2);
            roomConnections.union(firstRoom, secondRoom);
            connected.add(secondRoom);
            toBeConnected.remove((Integer) secondRoom);
            if (connected.isEmpty()) {
                connected.add(0);
                toBeConnected.removeFirst();
            }
        }
    }
    public int determineDistance(int[] center1, int[] center2) { //gets distance between centers
        return Math.abs(center1[0] - center2[0]) + Math.abs(center1[1] - center2[1]);
    }
    public int getMinDistance(int initialRoom, ArrayList<Integer> needToConnect) { //returns roomNumber of closest room
        ArrayList<Integer> distances = new ArrayList<>();
        ArrayList<Integer> distances2 = new ArrayList<>();
        for (int roomNumber : needToConnect) {
            distances.add(determineDistance(centers.get(initialRoom), centers.get(roomNumber)));
            distances2.add(determineDistance(centers.get(initialRoom), centers.get(roomNumber)));
        }
        distances2.sort(null);
        int y = 0;
        for (int x = 0; x < distances2.size(); x++) {
            y = x;
            if (distances.get(x).equals(distances2.getFirst())) {
                break;
            }
        }
        return needToConnect.get(y);

    }
    public int getMaxDistance(int initialRoom, ArrayList<Integer> needToConnect) { //returns roomNumber of closest room
        ArrayList<Integer> distances = new ArrayList<>();
        ArrayList<Integer> distances2 = new ArrayList<>();
        for (int roomNumber : needToConnect) {
            distances.add(determineDistance(centers.get(initialRoom), centers.get(roomNumber)));
            distances2.add(determineDistance(centers.get(initialRoom), centers.get(roomNumber)));
        }
        distances2.sort(null);
        int y = 0;
        for (int x = 0; x < distances2.size(); x++) {
            y = x;
            if (distances.get(x).equals(distances2.getLast())) {
                break;
            }
        }
        return needToConnect.get(y);

    }
    public void getTileLabel() {
        TETile current = world[(int) Math.floor(StdDraw.mouseX())][(int) Math.floor(StdDraw.mouseY())];
        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.textLeft(1, HEIGHT - 1, current.description());
        StdDraw.show();
        StdDraw.pause(20);
    }

    public void createAvatar(int[] coors) {
        Room room1 = rooms.get(1);
        avatarSpot = new Avatar(coors);
        world[coors[0]][coors[1]] = Tileset.AVATAR;
    }

    public void changeDirection(char key) {
        int x = avatarSpot.getX();
        int y = avatarSpot.getY();
        world[x][y] = Tileset.FLOOR;

        if (key == 'w') {
            if (world[x][y + 1] != Tileset.WALL) {
                avatarSpot.y += 1;
            }
        } else if (key == 's') {
            if (world[x][y-1] != Tileset.WALL) {
                avatarSpot.y -= 1;
            }
        } else if (key == 'a') {
            if (world[x - 1][y] != Tileset.WALL) {
                avatarSpot.x -= 1;
            }
        } else if (key == 'd') {
            if (world[x + 1][y] != Tileset.WALL) {
                avatarSpot.x += 1;
            }
        }
        world[avatarSpot.getX()][avatarSpot.getY()] = Tileset.AVATAR;
    }

    /*public void playGame() {
        createAvatar();
        ter.renderFrame(world);
        char prevKey = ' ';
        World filteredWorld = new World(world);

        while (true) {
            getTileLabel();
            while (StdDraw.hasNextKeyTyped()) {
                char key = StdDraw.nextKeyTyped();
                key = Character.toLowerCase(key);
                if (key == 'q' && prevKey == ':') {
                    Out out = new Out(filename);
                    out.print(WorldSEED);
                    out.print(" " + avatarSpot.getX());
                    out.print(" " + avatarSpot.getY());
                    out.close();
                    System.exit(0);
                }
                changeDirection(key);
                if ((key == 't' && !toggle) || (key != 't' && toggle)) {
                    toggle = true;
                    filteredWorld = new World(world);
                }
                else if (key == 't') {
                    toggle = false;
                }
                prevKey = key;
            }
            if (toggle) {
                ter.renderFrame(filteredWorld.world);
            } else {
                ter.renderFrame(world);
            }

        }
    }*/
}
