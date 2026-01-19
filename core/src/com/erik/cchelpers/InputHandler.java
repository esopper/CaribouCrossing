package com.erik.cchelpers;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.input.GestureDetector.GestureListener;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.erik.gameobjects.Caribou;
import com.erik.gameworld.GameRenderer;
import com.erik.gameworld.GameWorld;
import com.erik.gameworld.GameWorld.TutorialState;
import com.erik.ui.SimpleButton;
import com.erik.ui.SimplePreference;

public class InputHandler implements InputProcessor, GestureListener {
	
	private Caribou caribou;
	private GameWorld world;
	private GameRenderer renderer;
	
	private int touch1x = -1;
	private int touch2x = -1;
	
	private List<SimpleButton> menuButtons;
	private List<SimplePreference> menuPreferences;
	
	private SimpleButton playButton;
	private SimpleButton leaderboardButton;
	private SimpleButton achievementsButton;
	private SimpleButton rateButton;
	private SimplePreference sound;
	
	private GoogleServicesInterface gps;
	
	private PreferenceLoader pl;
	
	private Vector3 unlockedTouch;
	
	public InputHandler(Caribou caribou, GameWorld world, GoogleServicesInterface gps, PreferenceLoader pl) {
		this.caribou = caribou;
		this.world = world;
		
		this.gps = gps;
		this.pl = pl;
		
		menuButtons = new ArrayList<SimpleButton>();
		menuPreferences = new ArrayList<SimplePreference>();
		
		playButton = new SimpleButton(59, 114, 133, 97, 
				AssetLoader.playButtonUp,
				AssetLoader.playButtonDown);
		leaderboardButton = new SimpleButton(193, 114, 114, 48, 
				AssetLoader.leaderboardButtonUp,
				AssetLoader.leaderboardButtonDown);
		achievementsButton = new SimpleButton(193, 163, 114, 48,
				AssetLoader.achievementsButtonUp,
				AssetLoader.achievementsButtonDown);
		rateButton = new SimpleButton(308, 114, 114, 48,
				AssetLoader.rateButtonUp,
				AssetLoader.rateButtonDown);
		sound = new SimplePreference(308, 163, 114, 48,
				AssetLoader.soundOn,
				AssetLoader.soundOff,
				"sound", pl);
		
		menuButtons.add(playButton);
		menuButtons.add(leaderboardButton);
		menuButtons.add(achievementsButton);
		menuButtons.add(rateButton);
		menuPreferences.add(sound);
		
		unlockedTouch = new Vector3();
		
	}
	
	public void setRenderer(GameRenderer renderer) {
		this.renderer = renderer;
	}

	@Override
	public boolean keyDown(int keycode) {
		switch (keycode) {
		case Keys.LEFT:
			caribou.onClickDown(Caribou.Direction.LEFT);
			caribou.setRunning(true);
			break;
		case Keys.RIGHT:
			caribou.onClickDown(Caribou.Direction.RIGHT);
			caribou.setRunning(true);
			break;
		case Keys.UP:
			caribou.jump();
		}
		return true;
	}

	@Override
	public boolean keyUp(int keycode) {
		switch (keycode) {
		case Keys.LEFT:
			caribou.onClickUp();
			caribou.setRunning(false);
			break;
		case Keys.RIGHT:
			caribou.onClickUp();
			caribou.setRunning(false);
			break;
		}
		
		return true;
	}

	@Override
	public boolean keyTyped(char character) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean touchUp(int lockedScreenX, int lockedScreenY, int pointer, int button) {
		renderer.getCamera().unproject(unlockedTouch.set(lockedScreenX, lockedScreenY, 0));
		int screenX = (int) unlockedTouch.x;
		int screenY = (int) unlockedTouch.y;
		
		if(world.isReady()) {
			if(playButton.isTouchUp(screenX, screenY))
				if(pl.doTutorial())
					renderer.tutorialStart();
				else
					renderer.worldStart();
			else if(leaderboardButton.isTouchUp(screenX, screenY)) {
				gps.showScores();
				Gdx.app.log("Input", "Starting leaderboard");
			}
			else if(achievementsButton.isTouchUp(screenX, screenY)) {
				gps.showAchievements();
				Gdx.app.log("Input", "Starting achievements");
			}
			else if(rateButton.isTouchUp(screenX, screenY)) {
				gps.rateGame();
				Gdx.app.log("Input", "Starting rating process");
			}
			else if(sound.isTouchUp(screenX, screenY)) {
				Gdx.app.log("Input", "toggling sound");

			}
			
			return true;
		}
		else if (world.isGameOver()) {
			if(playButton.isTouchUp(screenX, screenY)) 
				renderer.worldStart();
			else if(leaderboardButton.isTouchUp(screenX, screenY)) {
				gps.showScores();
				Gdx.app.log("Input", "Starting leaderboard");
			}
			else if(achievementsButton.isTouchUp(screenX, screenY)) {
				gps.showAchievements();
				Gdx.app.log("Input", "Starting achievements");
			}
			else if(rateButton.isTouchUp(screenX, screenY)) {
				gps.rateGame();
				Gdx.app.log("Input", "Starting rating process");
			}
			else if(sound.isTouchUp(screenX, screenY)) {
				Gdx.app.log("Input", "toggling sound");

			}
			
			return true;
			
		}
		else if (world.isTutorial()) {
			normalControlsUp(screenX, pointer);
			if (world.tutorialState() == TutorialState.OFF) {
				pl.finishedTutorial();
				renderer.worldStart();
			}
		}
		else if (world.isRunning()) {
//			if (screenX < 120 * xScale || screenX > 360 * xScale) {
//				caribou.setRunning(false);
//				caribou.onClickUp();
//			}
			if (pointer == 1) {
				touch2x = -1;
			}
			else if (pointer == 0) {
				touch1x = -1;
			}
			
			if (touch2x < 120 && touch2x >= 0) {
				caribou.onClickDown(Caribou.Direction.LEFT);
				caribou.setRunning(true);
			}
			else if (touch2x > 360) {
				caribou.onClickDown(Caribou.Direction.RIGHT);
				caribou.setRunning(true);
			}
			else if (touch1x < 120 && touch1x >= 0) {
				caribou.onClickDown(Caribou.Direction.LEFT);
				caribou.setRunning(true);
			}
			else if (touch1x > 360) {
				caribou.onClickDown(Caribou.Direction.RIGHT);
				caribou.setRunning(true);
			}
			else if (touch1x < 0 && touch2x < 0) {
				caribou.setRunning(false);
				caribou.onClickUp();
			}
			return true;
		}
		
		return false;
	}

	@Override
	public boolean touchDown(int lockedScreenX, int lockedScreenY, int pointer, int button) {
		renderer.getCamera().unproject(unlockedTouch.set(lockedScreenX, lockedScreenY, 0));
		int screenX = (int) unlockedTouch.x;
		int screenY = (int) unlockedTouch.y;
		Gdx.app.log("unlockedx", "" + screenX);
		Gdx.app.log("unlockedy", "" + screenY);
		if (world.isReady()) {
			playButton.isTouchDown(screenX, screenY);
			leaderboardButton.isTouchDown(screenX, screenY);
			achievementsButton.isTouchDown(screenX, screenY);
			rateButton.isTouchDown(screenX, screenY);
			sound.isTouchDown(screenX, screenY);
			return true;
		}
		
		else if (world.isGameOver()) {
			playButton.isTouchDown(screenX, screenY);
			leaderboardButton.isTouchDown(screenX, screenY);
			achievementsButton.isTouchDown(screenX, screenY);
			rateButton.isTouchDown(screenX, screenY);
			sound.isTouchDown(screenX, screenY);
			return true;
		}
		else if (world.isTutorial()) {
			if (world.tutorialState() == TutorialState.LEFT) {
				normalControlsDown(screenX, pointer);
				if (caribou.isMovingLeft()) {
					world.setTutorialState(TutorialState.RIGHT);
				}
			}
			else if (world.tutorialState() == TutorialState.RIGHT) {
				normalControlsDown(screenX, pointer);
				if (caribou.isMovingRight()) {
					world.setTutorialState(TutorialState.JUMP);
				}
			}
			else if (world.tutorialState() == TutorialState.JUMP) {
				normalControlsDown(screenX, pointer);
				if (caribou.isJumping()) {
					world.setTutorialState(TutorialState.JUMPLEFT);
				}
			}
			else if (world.tutorialState() == TutorialState.JUMPLEFT) {
				normalControlsDown(screenX, pointer);
				if (caribou.isJumping() && caribou.isMovingLeft()) {
					world.setTutorialState(TutorialState.JUMPRIGHT);
				}
			}
			else if (world.tutorialState() == TutorialState.JUMPRIGHT) {
				normalControlsDown(screenX, pointer);
				if (caribou.isJumping() && caribou.isMovingRight()) {
					world.setTutorialState(TutorialState.OFF);
				}
			}
		}
		else if (world.isRunning()) {
//			if (screenX < 120 * xScale) {
//				caribou.onClickDown(Caribou.Direction.LEFT);
//				caribou.setRunning(true);
//			}
//			else if (screenX > 360 * xScale) {
//				caribou.onClickDown(Caribou.Direction.RIGHT);
//				caribou.setRunning(true);
//			}
//			else {
//				if (!caribou.isJumping()) {
//					caribou.jump();
//					Gdx.app.log("input handler", "cariboujumping");
//				}
//			}
			if (pointer == 0) {
				//touch1x = (int) (screenX / xScale);
				touch1x = screenX;
			}
			else if (pointer == 1) {
				//touch2x = (int) (screenX / xScale);
				touch2x = screenX;
			}
			
			if (touch2x >= 120 && touch2x <= 360) {
				if (!caribou.isJumping()) 
					caribou.jump();
				
				touch2x = -1;
			}
			else if (touch1x >= 120 && touch1x <= 360) {
				if (!caribou.isJumping()) 
					caribou.jump();
				
				touch1x = -1;
			}
			if (touch2x < 120 && touch2x >= 0) {
				caribou.onClickDown(Caribou.Direction.LEFT);
				caribou.setRunning(true);
			}
			else if (touch2x > 360) {
				caribou.onClickDown(Caribou.Direction.RIGHT);
				caribou.setRunning(true);
			}
			else if (touch1x < 120 && touch1x >= 0) {
				caribou.onClickDown(Caribou.Direction.LEFT);
				caribou.setRunning(true);
			}
			else if (touch1x > 360) {
				caribou.onClickDown(Caribou.Direction.RIGHT);
				caribou.setRunning(true);
			}
		}
		return true;
	}
	
	private void normalControlsUp(int screenX, int pointer) {
		if (pointer == 1) {
			touch2x = -1;
		}
		else if (pointer == 0) {
			touch1x = -1;
		}
		
		if (touch2x < 120 && touch2x >= 0) {
			caribou.onClickDown(Caribou.Direction.LEFT);
			caribou.setRunning(true);
		}
		else if (touch2x > 360) {
			caribou.onClickDown(Caribou.Direction.RIGHT);
			caribou.setRunning(true);
		}
		else if (touch1x < 120 && touch1x >= 0) {
			caribou.onClickDown(Caribou.Direction.LEFT);
			caribou.setRunning(true);
		}
		else if (touch1x > 360) {
			caribou.onClickDown(Caribou.Direction.RIGHT);
			caribou.setRunning(true);
		}
		else if (touch1x < 0 && touch2x < 0) {
			caribou.setRunning(false);
			caribou.onClickUp();
		}
	}
	
	private void normalControlsDown(int screenX, int pointer) {
		if (pointer == 0) {
//			touch1x = (int) (screenX / xScale);
			touch1x = screenX;
		}
		else if (pointer == 1) {
//			touch2x = (int) (screenX / xScale);
			touch2x = screenX;
		}
		
		if (touch2x >= 120 && touch2x <= 360) {
			if (!caribou.isJumping()) 
				caribou.jump();
			
			touch2x = -1;
		}
		else if (touch1x >= 120 && touch1x <= 360) {
			if (!caribou.isJumping()) 
				caribou.jump();
			
			touch1x = -1;
		}
		if (touch2x < 120 && touch2x >= 0) {
			caribou.onClickDown(Caribou.Direction.LEFT);
			caribou.setRunning(true);
		}
		else if (touch2x > 360) {
			caribou.onClickDown(Caribou.Direction.RIGHT);
			caribou.setRunning(true);
		}
		else if (touch1x < 120 && touch1x >= 0) {
			caribou.onClickDown(Caribou.Direction.LEFT);
			caribou.setRunning(true);
		}
		else if (touch1x > 360) {
			caribou.onClickDown(Caribou.Direction.RIGHT);
			caribou.setRunning(true);
		}
	}
	
	public List<SimpleButton> getMenuButtons() {
		return menuButtons;
	}
	
	public List<SimplePreference> getMenuPreferences() {
		return menuPreferences;
	}

	@Override
	public boolean touchDragged(int lockedScreenX, int lockedScreenY, int pointer) {
		renderer.getCamera().unproject(unlockedTouch.set(lockedScreenX, lockedScreenY, 0));
		int screenX = (int) unlockedTouch.x;
		if (world.isRunning()) {
			if (pointer == 0) {
//				touch1x = (int) (screenX / xScale);
				touch1x = screenX;
			} else if (pointer == 1) {
//				touch2x = (int) (screenX / xScale);
				touch2x = screenX;
			}
			
			if (touch2x >= 120 && touch2x <= 360) {
				touch2x = -1;
			}
			if (touch1x >= 120 && touch1x <= 360) {
				touch1x = -1;
			}
			if (touch2x < 120 && touch2x >= 0) {
				caribou.onClickDown(Caribou.Direction.LEFT);
				caribou.setRunning(true);
			}
			else if (touch2x > 360) {
				caribou.onClickDown(Caribou.Direction.RIGHT);
				caribou.setRunning(true);
			}
			else if (touch1x < 120 && touch1x >= 0) {
				caribou.onClickDown(Caribou.Direction.LEFT);
				caribou.setRunning(true);
			}
			else if (touch1x > 360) {
				caribou.onClickDown(Caribou.Direction.RIGHT);
				caribou.setRunning(true);
			}
			else if (touch1x < 0 && touch2x < 0) {
				caribou.setRunning(false);
				caribou.onClickUp();
			}
		}
		return true;
	}

	@Override
	public boolean mouseMoved(int screenX, int screenY) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean scrolled(int amount) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean touchDown(float x, float y, int pointer, int button) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean tap(float x, float y, int count, int button) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean longPress(float x, float y) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean fling(float velocityX, float velocityY, int button) {
		Gdx.app.log("input handler", "flick " + velocityY);
		return false;
	}

	@Override
	public boolean pan(float x, float y, float deltaX, float deltaY) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean panStop(float x, float y, int pointer, int button) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean zoom(float initialDistance, float distance) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean pinch(Vector2 initialPointer1, Vector2 initialPointer2,
			Vector2 pointer1, Vector2 pointer2) {
		// TODO Auto-generated method stub
		return false;
	}

	public void reset() {
		touch1x = -1;
		touch2x = -1;
	}
}
