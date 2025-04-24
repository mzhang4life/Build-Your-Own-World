package core;

import tileengine.TETile;

import java.util.HashMap;

public class HUD {
    public static TETile[][] world;
    public static void getTileLabel(TETile[][] wrld, HashMap<TETile, Integer> tilesToRoom) {
        world = wrld;
    }
}
