package core;

import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class Room {

    static int WIDTH = 70;
    static int HEIGHT = 30;
    int numFilled = 0;
    public HashMap<TETile, Integer> tilesToRooms; //Hashmap linking each tile to it's room
    public int numRoom;
    public int randomWidth;
    public int randomHeight;
    public int startX;
    public int startY;
    public int greatestX;
    public int greatestY;
    public Boolean willMerge = false;
    public ArrayList<int[]> coordinates; //In format(bottom left, bottom right, top left, top right)
    public HashMap<Integer, ArrayList> coordinatesPerRoom;

    public Room(TETile[][] world, Random rand, int numRooms) {
        numRoom = numRooms;
        tilesToRooms = new HashMap<TETile, Integer>();
        randomWidth = RandomUtils.uniform(rand, 6, 10);
        randomHeight = RandomUtils.uniform(rand, 6, 10);
        startX = RandomUtils.uniform(rand, 1, WIDTH - randomWidth - 1);
        startY = RandomUtils.uniform(rand, 1, HEIGHT - randomHeight - 1);

        for (int x = startX; x < startX + randomWidth; x++) {
            for (int y = startY; y < startY + randomHeight; y++) {
                if (world[x][y] == Tileset.WALL) {
                    willMerge = true;
                    break;
                }
            }
        }

        for (int x = startX - 1; x <= startX + randomWidth; x++) {
            for (int y = startY - 1; y <= startY + randomHeight; y++) {
                if (x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT) {
                    if (world[x][y] == Tileset.FLOOR) {
                        willMerge = true;
                        break;
                    }
                }
            }
        }

        if (!willMerge) {
            for (int x = startX; x < startX + randomWidth; x++) {
                for (int y = startY; y < startY + randomHeight; y++) {
                    if (x == startX || x == startX + randomWidth - 1) { //if we are in columns that are the edge of the room, add a wall
//                        world[x][y] = Tileset.WALL;
                        tilesToRooms.put(world[x][y], numRoom);
                        numFilled += 1;
                    } else if (y == startY || y == startY + randomHeight - 1) { //if we are in rows that are the edge of the room, add a wall
//                        world[x][y] = Tileset.WALL;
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
        coordinates = new ArrayList<>();
        coordinates.add(new int[]{startX, startY});
        coordinates.add(new int[]{startX + randomWidth - 1, startY});
        coordinates.add(new int[]{startX, startY + randomHeight - 1});
        coordinates.add(new int[]{startX + randomWidth - 1, startY + randomHeight - 1});
        greatestX = startX + randomWidth -1;
        greatestY = startY + randomHeight - 1;
        //coordinatesPerRoom.put(numRoom, coordinates);
    }

    public int[] getCenter() {
        int centerX = startX + randomWidth / 2;
        int centerY = startY + randomHeight / 2;
        return new int[]{centerX, centerY};
    }


    public HashMap<TETile, Integer> getTilesToRooms() {
        return tilesToRooms;
    }
    public void removeWall(Room r1, Room r2) {
        //remove wall between 2 rooms
        // check if r1's x wall = r2 + 1/ r2- 1's x Wall
        // check if r1's y wall = r2 + 1/ r2- 1's y Wall
        // delete one wall tile in between the 2
    }
    // check that room does not look like hallway - not single length
}

//Use hashmap to store room and coordinates
//