package core;

import tileengine.TETile;
import tileengine.Tileset;

public class Avatar {
    public int x;
    public int y;

    public Avatar(int[] coords) {
        this.x = coords[0];
        this.y = coords[1];
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
//    public void changeDirection(TETile[][] world, char direction) {
//        if (direction == 'w' | direction == 'W') {
//            world[this.x][this.y] = Tileset.FLOOR;
//            y += 1;
//            world[this.x][this.y] = Tileset.AVATAR;
//        }
//        else if (direction == 's' | direction == 'S') {
//            world[this.x][this.y] = Tileset.FLOOR;
//            y -= 1;
//            world[this.x][this.y] = Tileset.AVATAR;
//        }
//        else if (direction == 'a' | direction == 'A') {
//            world[this.x][this.y] = Tileset.FLOOR;
//            x -= 1;
//            world[this.x][this.y] = Tileset.AVATAR;
//        }
//        else if (direction == 'd' | direction == 'D') {
//            world[this.x][this.y] = Tileset.FLOOR;
//            x +=1;
//            world[this.x][this.y] = Tileset.AVATAR;
//        }
//    }
}
