package com.trainsystemutilities.client.gui;

import com.manta.api.controller.TileGrid;

/**
 * The management computer's line symbol tab: its tile grid as a window of {@link #VISIBLE_ROWS} rows over the computer's
 * symbols, scrolled a row at a time (ScrollViewport, R4.19.1). The numbers are management-computer.json's {@code sym-grid}
 * repeat and its scrollbar track; SymbolGridTest holds the two together.
 *
 * <p>Until 2026-11-14 the repeat was given every symbol. The engine draws a repeat's rows wherever they fall, so the 16th
 * tile lay over the hint under the grid and the 21st outside the content frame - where it took no press either, since the
 * engine's hit test does stop at the repeat's box (the real client, 16 and 21 symbols).
 */
final class SymbolGrid {
    /** The repeat's top-left, which is the first tile's (dialog-local px). */
    static final int X = 154, Y = 57;
    static final int COLS = 5;
    /** 38, not the tile + 4 of the rows: the fifth tile ends at x 342, left of the scrollbar track at 344. */
    static final int COL_STRIDE = 38;
    static final int ROW_STRIDE = 40;
    static final int TILE = 36;
    /** Rows on screen: a fourth would end at y 213, over the hint at y 208. */
    static final int VISIBLE_ROWS = 3;
    /** The scrollbar track beside the window, as tall as the window. */
    static final int TRACK_H = (VISIBLE_ROWS - 1) * ROW_STRIDE + TILE;
    static final int THUMB_H = 20;

    private SymbolGrid() {}

    /** Rows the symbols fill: the scroll's total. */
    static int rows(int symbols) {
        return (Math.max(0, symbols) + COLS - 1) / COLS;
    }

    /** Tiles the window shows when scrolled down by {@code offsetRows}: the repeat's count. */
    static int tilesShown(int symbols, int offsetRows) {
        return Math.max(0, Math.min(VISIBLE_ROWS * COLS, symbols - offsetRows * COLS));
    }

    /** The symbol a tile of the window stands for - the repeat's row index with the scroll added; -1 when it shows none. */
    static int symbolAt(int tile, int offsetRows, int symbols) {
        if (tile < 0 || tile >= tilesShown(symbols, offsetRows)) return -1;
        return tile + offsetRows * COLS;
    }

    /** The symbol whose tile is under a dialog-local point; -1 in a gap, outside the window, or past the last symbol. */
    static int symbolUnder(int localX, int localY, int offsetRows, int symbols) {
        int tile = new TileGrid(X, Y, COLS, COL_STRIDE, ROW_STRIDE, TILE, TILE)
                .hitTest(localX, localY, 0, tilesShown(symbols, offsetRows));
        return symbolAt(tile, offsetRows, symbols);
    }
}
