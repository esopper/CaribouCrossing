package com.erik.cchelpers;

/**
 * Centralized configuration/constants for layout and tuning.
 *
 * This project was originally built in 2014–2015. These constants are intended
 * to reduce magic numbers spread across rendering and core game logic without
 * changing gameplay.
 */
public final class CCConfig {

    private CCConfig() {
        // no-op
    }

    // Virtual resolution
    public static final int WORLD_WIDTH = 480;
    public static final int WORLD_HEIGHT = 270;

    // Scrolling strip dimensions
    public static final int STRIP_WIDTH = 500;
    public static final int STRIP_HEIGHT = 60;

    // Player render tuning
    public static final int CARIBOU_RENDER_Y = 220;
    public static final int CARIBOU_X_OFFSET = 20;

    // Scrollable logic thresholds
    public static final int SCROLLED_DOWN_Y = WORLD_HEIGHT;
    public static final int SCROLLED_RIGHT_X = WORLD_WIDTH;
    public static final int JUMP_DISTANCE_Y = 50;

    // ScrollHandler tuning
    public static final int VEHICLE_GAP = 360;
    public static final int LANE_VERTICAL_RESET_Y = -90;

    // Default vehicle hitbox sizing used by ScrollHandler vehicle constructors
    public static final int VEHICLE_BASE_WIDTH = 88;
    public static final int VEHICLE_BASE_HEIGHT = 25;

    // UI layout (legacy values)
    public static final int UI_BAR_LEFT_X = 114;
    public static final int UI_BAR_RIGHT_X = 340;
    public static final int UI_BAR_WIDTH = 16;
    public static final int UI_MENU_BAR_Y = 100;
    public static final int UI_MENU_BAR_HEIGHT = 170;
}
