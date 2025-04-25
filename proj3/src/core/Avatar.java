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
}
