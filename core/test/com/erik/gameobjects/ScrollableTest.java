package com.erik.gameobjects;

import static org.junit.Assert.*;

import org.junit.Test;

import com.erik.cchelpers.CCConfig;

/**
 * Unit tests for pure-logic behavior in {@link Scrollable}.
 *
 * These tests intentionally avoid any libGDX backend dependency.
 */
public class ScrollableTest {

    @Test
    public void scrolledLeft_whenFullyOffscreen_andMovingLeft() {
        Scrollable s = new Scrollable(-20, 0, 10, 10, -5);
        // position.x + width < 0 should become true after update
        s.update(0f);
        assertTrue(s.isScrolledLeft());
    }

    @Test
    public void scrolledRight_whenPastWorldWidth_andMovingRight() {
        Scrollable s = new Scrollable(CCConfig.WORLD_WIDTH + 1, 0, 10, 10, 5);
        s.update(0f);
        assertTrue(s.isScrolledRight());
    }

    @Test
    public void scrolledDown_whenPastWorldHeight() {
        Scrollable s = new Scrollable(0, CCConfig.WORLD_HEIGHT, 10, 10, 0);
        s.setVelocityY(1);
        s.update(0f);
        assertTrue(s.isScrolledDown());
    }

    @Test
    public void jump_stopsAfterConfiguredDistance() {
        Scrollable s = new Scrollable(0, 0, 10, 10, 0);
        s.jump();
        assertTrue(s.isJumping());

        // Each update adds velocity (y = 10) with no delta factor in legacy code.
        // After > JUMP_DISTANCE_Y, it should stop jumping and zero Y velocity.
        int maxSteps = (CCConfig.JUMP_DISTANCE_Y / 10) + 10;
        for (int i = 0; i < maxSteps; i++) {
            s.update(0f);
        }

        assertFalse(s.isJumping());
        assertEquals(0f, s.getVelocity().y, 0.0001f);
    }
}
