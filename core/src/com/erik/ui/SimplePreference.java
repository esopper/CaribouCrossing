package com.erik.ui;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.erik.cchelpers.PreferenceLoader;

public class SimplePreference {
	private float x, y, width, height;

    private TextureRegion prefOn;
    private TextureRegion prefOff;

    private Rectangle bounds;

    private boolean isPressed = false;
    
    private String prefName;
    
    private PreferenceLoader pl;

    public SimplePreference(float x, float y, float width, float height,
            TextureRegion prefOn, TextureRegion prefOff, String prefName, PreferenceLoader pl) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.prefOn = prefOn;
        this.prefOff = prefOff;
        
        this.prefName = prefName;
        
        this.pl = pl;

        bounds = new Rectangle(x, y, width, height);

    }

    public boolean isClicked(int screenX, int screenY) {
        return bounds.contains(screenX, screenY);
    }

    public void draw(SpriteBatch batcher, float offset) {
        if (pl.getBooleanPref(prefName)) {
        	//Gdx.app.log("sound", "draw on");
            batcher.draw(prefOn, x, y + offset, width, height);
        } else {
        	//Gdx.app.log("sound", "draw off");
            batcher.draw(prefOff, x, y + offset, width, height);
        }
    }
    
    public boolean isTouchDown(int screenX, int screenY) {

        if (bounds.contains(screenX, screenY)) {
            isPressed = true;
            return true;
        }

        return false;
    }

    public boolean isTouchUp(int screenX, int screenY) {
        
        // It only counts as a touchUp if the button is in a pressed state.
        if (bounds.contains(screenX, screenY) && isPressed) {
            pl.toggleBooleanPref(prefName);
            isPressed = false;
            return true;
        }
        
        isPressed = false;
        return false;
    }
}
