package core;

import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class Room {

    static int WIDTH = 50;
    static int HEIGHT = 50;
    int numFilled = 0;
    public HashMap<TETile, Integer> tilesToRooms; //Hashmap linking each tile to it's room
    public int numRoom;
    public int randomWidth;
    public int randomHeight;
    public int startX;
    public int startY;
    public Boolean willMerge = false;

    public Room(TETile[][] world, Random rand, int numRooms) {
        numRoom = numRooms;
        tilesToRooms = new HashMap<TETile, Integer>();
        int randomWidth = RandomUtils.uniform(rand, 4, 13);
        int randomHeight = RandomUtils.uniform(rand, 4, 13);
        int startX = RandomUtils.uniform(rand, 1, WIDTH - randomWidth - 1);
        int startY = RandomUtils.uniform(rand, 1, HEIGHT - randomHeight - 1);
        for (int x = startX; x < startX + randomWidth; x++) {
            for (int y = startY; y < startY + randomHeight; y++) {
                if (world[x][y] == Tileset.WALL) {
                    willMerge = true;
                    break;
                }
            }
        }
        if (!willMerge) {
            for (int x = startX; x < startX + randomWidth; x++) {
                for (int y = startY; y < startY + randomHeight; y++) {
                    if (x == startX || x == startX + randomWidth - 1) { //if we are in columns that are the edge of the room, add a wall
                        world[x][y] = Tileset.WALL;
                        tilesToRooms.put(world[x][y], numRoom);
                        numFilled += 1;
                    } else if (y == startY || y == startY + randomHeight - 1) { //if we are in rows that are the edge of the room, add a wall
                        world[x][y] = Tileset.WALL;
                        tilesToRooms.put(world[x][y], numRoom);
                        numFilled += 1;
                    } else {
                        world[x][y] = Tileset.FLOOR;
                        tilesToRooms.put(world[x][y], numRoom);
                        numFilled += 1;
                    }
                }
            }
        }
        ArrayList<int[]> coordinates = new ArrayList<>();
        coordinates.add(new int[]{startX, startY});
        coordinates.add(new int[]{startX + randomWidth, startY});
        coordinates.add(new int[]{startX + randomWidth, startY + randomHeight});
        coordinates.add(new int[]{startX, startY + randomHeight});
    }

    public HashMap<TETile, Integer> getTilesToRooms() {
        return tilesToRooms;
    }
}

//Use hashmap to store room and coordinates
//