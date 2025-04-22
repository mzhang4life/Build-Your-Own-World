package core;

import tileengine.TETile;
import tileengine.Tileset;

import static core.Room.HEIGHT;
import static core.Room.WIDTH;

//addHorizontalHallway - takes the x of one room and the x of other room for same y
//addVerticalHallway - takes the y of one room and the y of other room for same x

public class Hallway {
    public static void addHorizontalHallway(TETile[][] world, int x1, int x2, int y) {
        for (int x = Math.min(x1, x2); x <= Math.max(x1, x2); x++) {
            if (world[x][y] != Tileset.FLOOR) {
                world[x][y] = Tileset.FLOOR;
//                world[x][y - 1] = Tileset.WALL;
//                world[x][y + 1] = Tileset.WALL;
            }
            if (world[x][y] == Tileset.FLOOR && world[x][y+1] == Tileset.NOTHING) {
//                world[x][y+1] = Tileset.WALL;
            }
            if (world[x][y] == Tileset.FLOOR && world[x][y-1] == Tileset.NOTHING) {
//                world[x][y-1] = Tileset.WALL;
            }
        }
    }
    public static void addVerticalHallway(TETile[][] world, int y1, int y2, int x) {
        for (int y = Math.min(y1, y2); y<= Math.max(y1, y2); y++) {
            if (world[x][y] != Tileset.FLOOR) {
                world[x][y] = Tileset.FLOOR;
//                world[x-1][y] = Tileset.WALL;
//                world[x+1][y] = Tileset.WALL;
            }
            if (world[x][y] == Tileset.FLOOR && world[x+1][y] == Tileset.NOTHING) {
//                world[x+1][y] = Tileset.WALL;
            }
            if (world[x][y] == Tileset.FLOOR && world[x-1][y] == Tileset.NOTHING) {
//                world[x-1][y] = Tileset.WALL;
            }
        }
    }
    public static void connectRooms(TETile[][] world, Room room1, Room room2) {
        int[] center1 = room1.getCenter();
        int[] center2 = room2.getCenter();
        // L-shaped hallway
        addHorizontalHallway(world, center1[0], center2[0], center1[1]);
        addVerticalHallway(world, center1[1], center2[1], center2[0]);
    }

//    public static void addWalls(TETile[][] world) {
//        for (int x = 0; x < WIDTH; x++) {
//            for (int y = 0; y < HEIGHT; y++) {
//                if (world[x][y] == Tileset.FLOOR && world[x+1][y] !=  Tileset.FLOOR) {
//                    world[x+1][y] = Tileset.WALL;
//                }
//                if (world[x][y] == Tileset.FLOOR && world[x-1][y] !=  Tileset.FLOOR) {
//                    world[x-1][y] = Tileset.WALL;
//                }
//                if (world[x][y] == Tileset.FLOOR && world[x][y-1] !=  Tileset.FLOOR) {
//                    world[x][y-1] = Tileset.WALL;
//                }
//                if (world[x][y] == Tileset.FLOOR && world[x][y+1] !=  Tileset.FLOOR) {
//                    world[x][y+1] = Tileset.WALL;
//                }
//            }
//        }
//    }
//    public static void createLHallway(TETile[][] world, Room room1, Room room2) {
//        if (room1)
//    }
}
