package core;

import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.util.HashMap;
import java.util.Random;
import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Room {

    static int WIDTH = 50;
    static int HEIGHT = 50;
    int numFilled = 0;
    public HashMap<TETile, Integer> tilesToRooms; //Hashmap linking each tile to it's room
    public WeightedQuickUnionUF rooms;
    public Room(int numRooms) {
        rooms = new WeightedQuickUnionUF(numRooms);
        tilesToRooms = new HashMap<TETile, Integer>();
    }

    public void addRandomRoom(TETile[][] world, Random rand, int numRoom) {
        int randomWidth = RandomUtils.uniform(rand, 5, 9);
        int randomHeight = RandomUtils.uniform(rand, 5, 9);
        int startX = RandomUtils.uniform(rand, 1, WIDTH - randomWidth - 1);
        int startY = RandomUtils.uniform(rand, 1, HEIGHT - randomHeight - 1);

        for (int x = startX; x < startX + randomWidth; x++) {
            for (int y = startY; y < startY + randomHeight; y++) {
                if (world[x][y] == Tileset.WALL) {
                    rooms.union(numRoom, tilesToRooms.get(world[x][y]));
                    world[x][y] = Tileset.FLOOR;
                }
                else if (world[x][y] == Tileset.FLOOR) {
                    break;
                }
                else if (x == startX || x == startX + randomWidth - 1) { //if we are in columns that are the edge of the room, add a wall
                    world[x][y] = Tileset.WALL;
                    tilesToRooms.put(world[x][y], numRoom);
                    numFilled += 1;
                }
                else if (y == startY || y == startY - randomHeight + 1) { //if we are in rows that are the edge of the room, add a wall
                    world[x][y] = Tileset.WALL;
                    tilesToRooms.put(world[x][y], numRoom);
                    numFilled += 1;
                }
                else {
                    world[x][y] = Tileset.FLOOR;
                    tilesToRooms.put(world[x][y], numRoom);
                    numFilled += 1;
                }
            }
        }

    }

    public WeightedQuickUnionUF getRoomConnections() {
        return rooms;
    }
    public HashMap<TETile, Integer> getTilesToRooms() {
        return tilesToRooms;
    }

}
