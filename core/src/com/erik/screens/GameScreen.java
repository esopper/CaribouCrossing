package com.erik.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.erik.cchelpers.ChartboostInterface;
import com.erik.cchelpers.GoogleServicesInterface;
import com.erik.cchelpers.InputHandler;
import com.erik.cchelpers.PreferenceLoader;
import com.erik.gameworld.GameRenderer;
import com.erik.gameworld.GameWorld;

public class GameScreen implements Screen {
	
	private GameWorld world;
	private GameRenderer renderer;
	private float runTime = 0;
	
	public GameScreen(GoogleServicesInterface gps, ChartboostInterface chartboost, PreferenceLoader pl) {
		Gdx.app.log("GameScreen", "Attached");
		
		world = new GameWorld(gps, pl);
		gps.signIn();
		Gdx.input.setInputProcessor(new InputHandler(world.getCaribou(), world, gps, pl));
		renderer  = new GameRenderer(world, chartboost, pl);
		((InputHandler) Gdx.input.getInputProcessor()).setRenderer(renderer);
		world.setRenderer(renderer);
		
	}

	@Override
    public void render(float delta) {
		runTime += delta;
        world.update(delta);
        renderer.render(runTime);
    }

    @Override
    public void resize(int width, int height) {
        Gdx.app.log("GameScreen", "resizing");
    }

    @Override
    public void show() {
        Gdx.app.log("GameScreen", "show called");
    }

    @Override
    public void hide() {
        Gdx.app.log("GameScreen", "hide called");     
    }

    @Override
    public void pause() {
        Gdx.app.log("GameScreen", "pause called");        
    }

    @Override
    public void resume() {
        Gdx.app.log("GameScreen", "resume called");       
    }

    @Override
    public void dispose() {
        // Leave blank
    }

}
