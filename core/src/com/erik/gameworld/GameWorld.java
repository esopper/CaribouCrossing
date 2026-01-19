package com.erik.gameworld;

import com.badlogic.gdx.Gdx;
import com.erik.cchelpers.AssetLoader;
import com.erik.cchelpers.GoogleServicesInterface;
import com.erik.cchelpers.InputHandler;
import com.erik.cchelpers.PreferenceLoader;
import com.erik.gameobjects.Caribou;
import com.erik.gameobjects.ScrollHandler;
import com.erik.gameobjects.Vehicle.VehicleType;

public class GameWorld {
	
	private Caribou caribou;
	private ScrollHandler scroller;
	private GameRenderer renderer;
	private GoogleServicesInterface gps;
	private PreferenceLoader pl;
	
	public GameWorld(GoogleServicesInterface gps, PreferenceLoader pl) {
		scroller = new ScrollHandler(this, gps);
		this.caribou = new Caribou(240, 40, 40, scroller);
		currentState = GameState.READY;
		tutorialState = TutorialState.OFF;
		this.gps = gps;
		this.pl = pl;
	}
	
	public GameRenderer getRenderer() {
		return renderer;
	}

	private int score = 0;
	
	public enum GameState {
		
		READY, RUNNINGn, RUNNINGw, GAMEOVER, WAITING, TUTORIAL
		
	}
	
	public enum TutorialState {
		
		LEFT, RIGHT, JUMP, JUMPLEFT, JUMPRIGHT, OFF
		
	}
	
	private GameState currentState;
	private TutorialState tutorialState;
	
	public int getScore() {
		return score;
	}

	public void addScore(int increment) {
		if (pl.getBooleanPref("sound"))
			AssetLoader.score.play();
		score += increment;
		if (score == 100) {
			gps.submitAchievement("endurance");
		}
	}

	
	public void setRenderer(GameRenderer renderer) {
		this.renderer = renderer;
	}
	
	public void update(float delta) {
		switch (currentState) {
		case READY:
			updateReady(delta);
			break;
		case WAITING:
			updateWaiting(delta);
			break;
		case TUTORIAL:
			updateTutorial(delta);
			break;
		case RUNNINGn:
		case RUNNINGw:
		default:
			updateRunning(delta);
			break;
		}
	}
	
	public void updateReady(float delta) {
		scroller.updateReady(delta);
	}
	
	public void updateWaiting(float delta) {
		
	}

	public void updateTutorial(float delta) {
		caribou.update(delta);
		scroller.update(delta);
		scroller.softScore(caribou);
	}
	
	public void updateRunning(float delta) {
		caribou.update(delta);
		scroller.update(delta);
		
		if(scroller.collides(caribou) && caribou.isAlive()) {
			// Clean up on game over
			if(scroller.collidedWith() == VehicleType.SCOOTER) {
				Gdx.app.log("achievement", "slowpoke");
				gps.submitAchievement("slowpoke");
			}
			if (pl.getBooleanPref("sound"))
				AssetLoader.hit.play();
			scroller.stop();
			caribou.die();
			renderer.startGameOverAnimation();
			renderer.incrementPlays();
			gps.submitAchievement("amateur");
			gps.submitAchievement("pro");
			gps.submitAchievement("veteran");
			if (score > pl.getHighScore()) {
				pl.setHighScore(score);
				gps.submitScore(score);
			}
			currentState = GameState.GAMEOVER;
		}
	}
	
	public boolean isReady() {
        return currentState == GameState.READY;
    }
	
	public boolean isTutorial() {
		return currentState == GameState.TUTORIAL;
	}
	
	public TutorialState tutorialState() {
		return tutorialState;
	}
	
	public boolean isGameOver() {
        return currentState == GameState.GAMEOVER;
        
    }

    public void start() {
    	caribou.onClickUp();
		caribou.setRunning(false);
        currentState = GameState.RUNNINGn;
        ((InputHandler) Gdx.input.getInputProcessor()).reset();
    }
    
    public void waitState() {
    	this.score = 0;
    	scroller.onRestart(this);
    	caribou.onRestart(240, 40, 40, scroller);
    	currentState = GameState.WAITING;
    }
    
    public void tutorialStateSet() {
    	scroller.onRestart(this);
    	caribou.onRestart(240, 40, 40, scroller);
    	currentState = GameState.TUTORIAL;
    	setTutorialState(TutorialState.LEFT);
    }
	
	public void restart() {
		this.score = 0;
		scroller.onRestart(this);
		caribou.onRestart(240, 40, 40, scroller);
		this.currentState = GameState.READY;
		Gdx.app.log("world", "restarting");
	}
	
	public Caribou getCaribou() {
		return caribou;
	}
	
	public ScrollHandler getScroller() {
		return scroller;
	}

	public boolean isRunning() {
		return currentState == GameState.RUNNINGn;
	}

	public void setTutorialState(TutorialState state) {
		tutorialState = state;
		Gdx.app.log("TutorialState", state.toString());
	}
	
}
