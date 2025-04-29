package core;

import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.WeightedQuickUnionUF;
import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.TreeSet;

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
    public static String filename = "progress.txt";
    public static File file = new File(filename);
    public int totalCoins;
    public int collectedCoins;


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
        TreeSet<Integer> visited = new TreeSet<>();
        graphTraversal(prevWorld, avatarCoords[0], avatarCoords[1], top, bottom, right, left, true, true, true, true, avatarCoords, visited);
    }
    public void graphTraversal(TETile[][] prevWorld, int x, int y, int top, int bottom, int right, int left, Boolean goingRight, Boolean goingLeft, Boolean goingUp, Boolean goingDown, int[] avatarCoords, TreeSet<Integer> visited) {
        Boolean goRight = goingRight;
        Boolean goLeft = goingLeft;
        Boolean goUp = goingUp;
        Boolean goDown = goingDown;
        if (visited.contains(WIDTH * y + x)) {
            return;
        }
        if (determineDistance(avatarCoords, new int[]{x, y}) <= 3) {
            world[x][y] = prevWorld[x][y];
            visited.add(WIDTH * y + x);
            if (x == right || prevWorld[x][y].description().equals("wall")) {
                goRight = false;
                goLeft = false;
                goUp = false;
                goDown = false;
            }
            if (x == left || prevWorld[x][y].description().equals("wall")) {
                goRight = false;
                goLeft = false;
                goUp = false;
                goDown = false;
            }
            if (y == top || prevWorld[x][y].description().equals("wall")) {
                goRight = false;
                goLeft = false;
                goUp = false;
                goDown = false;
            }
            if (y == bottom || prevWorld[x][y].description().equals("wall")) {
                goRight = false;
                goLeft = false;
                goUp = false;
                goDown = false;
            }
            if (goRight) {
                graphTraversal(prevWorld, x + 1, y, top, bottom, right, left, goRight, goLeft, goUp, goDown, avatarCoords, visited);
            }
            if (goLeft) {
                graphTraversal(prevWorld, x - 1, y, top, bottom, right, left, goRight, goLeft, goUp, goDown, avatarCoords, visited);
            }
            if (goUp) {
                graphTraversal(prevWorld, x, y + 1, top, bottom, right, left, goRight, goLeft, goUp, goDown, avatarCoords, visited);
            }
            if (goDown) {
                graphTraversal(prevWorld, x, y - 1, top, bottom, right, left, goRight, goLeft, goUp, goDown, avatarCoords, visited);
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
        if ((int) Math.floor(StdDraw.mouseX()) == 70) {

        }
        TETile current = world[(int) Math.floor(StdDraw.mouseX())][Math.min((int) Math.floor(StdDraw.mouseY()), 29)];
        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.setFont(new Font("Arial", Font.BOLD, 15));
        StdDraw.textLeft(1, HEIGHT - 1, current.description());
        StdDraw.show();
        StdDraw.pause(20);
    }

    public void createAvatar(int[] ints) {
        Room room1 = rooms.get(0);
        avatarSpot = new Avatar(room1.getCenter());
        world[room1.getCenter()[0]][room1.getCenter()[1]] = Tileset.AVATAR;
    }

    public void addCoins() {
        totalCoins = 0;
        collectedCoins = 0;
        for (int i = 1; i < rooms.size(); i++) {
            Room roomCoin = rooms.get(i);
            world[roomCoin.getCenter()[0]][roomCoin.getCenter()[1]] = Tileset.COIN;
            totalCoins += 1;
        }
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
        if (world[avatarSpot.getX()][avatarSpot.getY()] == Tileset.COIN) {
            collectedCoins += 1;
            print(collectedCoins);
        }
        world[avatarSpot.getX()][avatarSpot.getY()] = Tileset.AVATAR;
    }

    public void showWinScreen() {
        StdDraw.clear(StdDraw.BLACK);
        StdDraw.setPenColor(StdDraw.YELLOW);
        StdDraw.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 40));
        StdDraw.text(WIDTH / 2.0, HEIGHT / 2.0, "YOU WIN!");
        StdDraw.show();
        StdDraw.pause(5000);
    }
}
