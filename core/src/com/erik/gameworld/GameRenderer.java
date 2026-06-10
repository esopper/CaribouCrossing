package com.erik.gameworld;

import java.util.List;

import aurelienribon.tweenengine.Tween;
import aurelienribon.tweenengine.TweenEquations;
import aurelienribon.tweenengine.TweenManager;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType;
import com.erik.TweenAccessors.Value;
import com.erik.TweenAccessors.ValueAccessor;
import com.erik.cchelpers.AssetLoader;
import com.erik.cchelpers.ChartboostInterface;
import com.erik.cchelpers.CCConfig;
import com.erik.cchelpers.InputHandler;
import com.erik.cchelpers.PreferenceLoader;
import com.erik.gameobjects.Caribou;
import com.erik.gameobjects.Grass;
import com.erik.gameobjects.Lane;
import com.erik.gameobjects.ScrollHandler;
import com.erik.gameobjects.Vehicle;
import com.erik.ui.SimpleButton;
import com.erik.ui.SimplePreference;

public class GameRenderer {
	
	private GameWorld world;
	
	private OrthographicCamera cam;
	
	private SpriteBatch batcher;
	
	// Legacy project: these used to be individual fields (lane11, l1v1, etc.).
	// Arrays reduce duplication without changing behavior.
	private Lane[] lanes;
	private Grass[] grasses;
	private Vehicle[] vehicles;
	
	private ScrollHandler scroller;
	
	// Game objects
	private Caribou caribouObject;
	private int caribouYRender, caribouWidth, caribouHeight;
	
	// Game assets
	private TextureRegion grass, lane;
	private TextureRegion caribou, caribouJump;
	private Animation  caribouJumpAnimation;
	private Animation trafficLightAnimation;
	private TextureRegion scooter, sportsBike, sedan, sportsCar, semi, bus;
	private TextureRegion scooterR, sportsBikeR, sedanR, sportsCarR, semiR, busR;
	private TextureRegion CCSign, GameOverSign, Bar, Control, 
		gpgsController, leftSignEdge, rightSignEdge, numberSegment;
	
	private ShapeRenderer shapeRenderer;
	
	private boolean needsStart;
	
	private float trafficLightState = 0;
	private float lastRunTime = 0;
	
	private List<SimpleButton> menuButtons;
	private List<SimplePreference> menuPreferences;
	
	private Value alpha = new Value();
	private Value alpha2 = new Value();
	private Value offset = new Value();
	private TweenManager alphaManager;
	private TweenManager alpha2Manager;
	private TweenManager offsetManager;
	
	private boolean playedDiedAnimation = false;
	private boolean playedReadyAnimation = false;
	
	public ChartboostInterface chartboost;
	private final static int PLAYS_PER_AD = 5;
	private int playsSinceAd = 0;
	
	private PreferenceLoader pl;
	
	private BitmapFont mainFont;
	private BitmapFont smallFont;
	
	private boolean playedRed = false;
	private boolean playedYellow = false;
	private boolean playedGreen = false;

	public GameRenderer(GameWorld world, ChartboostInterface chartboost, PreferenceLoader pl) {
		this.world = world;
		this.chartboost = chartboost;
		this.pl = pl;
		cam = new OrthographicCamera();
		cam.setToOrtho(true, CCConfig.WORLD_WIDTH, CCConfig.WORLD_HEIGHT);
		
		batcher = new SpriteBatch();
		batcher.setProjectionMatrix(cam.combined);
		
		shapeRenderer = new ShapeRenderer();
		shapeRenderer.setProjectionMatrix(cam.combined);
		
		needsStart = false;
		
		this.menuButtons = ((InputHandler) Gdx.input.getInputProcessor()).getMenuButtons();
		this.menuPreferences = ((InputHandler) Gdx.input.getInputProcessor()).getMenuPreferences();
		
		offset.setValue(0);
		initAssets();
		initGameObjects();
		setupTweens();
	}
	
	private void setupTweens() {
		Tween.registerAccessor(Value.class, new ValueAccessor());
		alphaManager = new TweenManager();
		Tween.to(alpha, -1, .5f).target(0).ease(TweenEquations.easeOutQuad).start(alphaManager);
		Tween.registerAccessor(Value.class, new ValueAccessor());
		alpha2Manager = new TweenManager();
		alpha2.setValue(0);
		Tween.to(alpha2, -1, .5f).target(0).ease(TweenEquations.easeOutQuad).start(alpha2Manager);
	}
	
	public void startGameOverAnimation() {
		Tween.registerAccessor(Value.class, new ValueAccessor());
		offsetManager = new TweenManager();
		offset.setValue(270);
		Tween.to(offset, -1, .33f).target(0).ease(TweenEquations.easeOutQuad).start(offsetManager);
	}

	private void initGameObjects() {
		caribouObject = world.getCaribou();
		caribouYRender = CCConfig.CARIBOU_RENDER_Y;
		caribouWidth = caribou.getRegionWidth();
		caribouHeight = caribou.getRegionHeight();
		scroller = world.getScroller();
		grasses = new Grass[] {
			scroller.getGrass1(),
			scroller.getGrass2()
		};

		lanes = new Lane[] {
			scroller.getLane11(), scroller.getLane12(),
			scroller.getLane21(), scroller.getLane22(),
			scroller.getLane31(), scroller.getLane32(),
			scroller.getLane41(), scroller.getLane42(),
			scroller.getLane51(), scroller.getLane52(),
			scroller.getLane61(), scroller.getLane62()
		};

		vehicles = new Vehicle[] {
			scroller.getL1v1(), scroller.getL1v2(), scroller.getL1v3(),
			scroller.getL2v1(), scroller.getL2v2(), scroller.getL2v3(),
			scroller.getL3v1(), scroller.getL3v2(), scroller.getL3v3(),
			scroller.getL4v1(), scroller.getL4v2(), scroller.getL4v3(),
			scroller.getL5v1(), scroller.getL5v2(), scroller.getL5v3(),
			scroller.getL6v1(), scroller.getL6v2(), scroller.getL6v3()
		};
	}
	
	
	private void initAssets() {
		grass = AssetLoader.grass;
		lane = AssetLoader.lane;
		caribou = AssetLoader.caribou;
		caribouJump = AssetLoader.caribouJump;
		caribouJumpAnimation = AssetLoader.caribouJumpAnimation;
		scooter = AssetLoader.scooter;
		sportsBike = AssetLoader.sportsBike;
		sedan = AssetLoader.sedan;
		sportsCar = AssetLoader.sportsCar;
		semi = AssetLoader.semi;
		bus = AssetLoader.bus;
		scooterR = AssetLoader.scooterR;
		sportsBikeR = AssetLoader.sportsBikeR;
		sedanR = AssetLoader.sedanR;
		sportsCarR = AssetLoader.sportsCarR;
		semiR = AssetLoader.semiR;
		busR = AssetLoader.busR;
		trafficLightAnimation = AssetLoader.trafficLightAnimation;
		CCSign = AssetLoader.CCSign;
		GameOverSign = AssetLoader.GameOverSign;
		Bar = AssetLoader.Bar;
		Control = AssetLoader.Controls;
		leftSignEdge = AssetLoader.leftSignEdge;
		rightSignEdge = AssetLoader.rightSignEdge;
		numberSegment = AssetLoader.numberSegment;
		gpgsController = AssetLoader.gpgsController;
		mainFont = AssetLoader.mainFont;
		smallFont = AssetLoader.smallFont;
	}
	
	private void drawGrass() {
		for (Grass g : grasses) {
			batcher.draw(grass, g.getX(), g.getY(), CCConfig.STRIP_WIDTH, CCConfig.STRIP_HEIGHT);
		}
	}
	
	private void drawLanes() {
		for (Lane l : lanes) {
			batcher.draw(lane, l.getX(), l.getY(), CCConfig.STRIP_WIDTH, CCConfig.STRIP_HEIGHT);
		}
	}
	
	private void drawVehicles() {
		for (Vehicle v : vehicles) {
			drawVehicle(v);
		}
	}
	
	@SuppressWarnings("incomplete-switch")
	private void drawVehicle(Vehicle vehicle) {
		if (vehicle.getOriginalVelocity().x > 0) {
			switch (vehicle.getType()) {
			case SCOOTER:
				batcher.draw(scooter, vehicle.getX(), vehicle.getY() + 16, 58,
						37);
				break;
			case SPORTSBIKE:
				batcher.draw(sportsBike, vehicle.getX(), vehicle.getY() + 17,
						70, 32);
				break;
			case SEDAN:
				batcher.draw(sedan, vehicle.getX(), vehicle.getY() + 12, 83, 44);
				break;
			case SPORTSCAR:
				batcher.draw(sportsCar, vehicle.getX(), vehicle.getY() + 10, 88,
						47);
				break;
			case SEMI:
				batcher.draw(semi, vehicle.getX(), vehicle.getY() + 10, 175, 47);
				break;
			case BUS:
				batcher.draw(bus, vehicle.getX(), vehicle.getY() + 10, 127, 47);
				break;
			}
		}
		else {
			switch (vehicle.getType()) {
			case SCOOTER:
				batcher.draw(scooterR, vehicle.getX(), vehicle.getY() + 16, 58,
						37);
				break;
			case SPORTSBIKE:
				batcher.draw(sportsBikeR, vehicle.getX(), vehicle.getY() + 17,
						70, 32);
				break;
			case SEDAN:
				batcher.draw(sedanR, vehicle.getX(), vehicle.getY() + 12, 83, 44);
				break;
			case SPORTSCAR:
				batcher.draw(sportsCarR, vehicle.getX(), vehicle.getY() + 10, 88,
						47);
				break;
			case SEMI:
				batcher.draw(semiR, vehicle.getX(), vehicle.getY() + 10, 175, 47);
				break;
			case BUS:
				batcher.draw(busR, vehicle.getX(), vehicle.getY() + 10, 127, 47);
				break;
			}
		}
	}
	
	private void drawMenuUI() {
		batcher.draw(Bar, 114, 100, 16, 170);
		batcher.draw(Bar, 340, 100, 16, 170);
		batcher.draw(CCSign, 59, 50, 363, 63);
		for (SimpleButton button : menuButtons) {
			button.draw(batcher, 0);
		}
		for (SimplePreference pref : menuPreferences) {
			pref.draw(batcher, 0);
		}
		batcher.draw(gpgsController, 240, 150, 15, 11, 30, 21, 1, 1, -20);
	}
	
	private void drawGameOverUI() {
		float offsetter = offset.getValue();
		batcher.draw(Bar, 114, 125 + offsetter, 16, 155);
		batcher.draw(Bar, 340, 125 + offsetter, 16, 155);
		batcher.draw(GameOverSign, 135, 11 + offsetter, 210, 102);
		String score = world.getScore() + "";
		String highScore = pl.getHighScore() + "";
		mainFont.draw(batcher, score, 320 - (score.length() - 1) * AssetLoader.glyphWidth, 50 + offsetter);
		mainFont.draw(batcher, highScore, 320 - (highScore.length() - 1) * AssetLoader.glyphWidth, 80 + offsetter);
		//draw game over sign
		for (SimpleButton button: menuButtons) {
			button.draw(batcher, offsetter);
		}
		for (SimplePreference pref : menuPreferences) {
			pref.draw(batcher, offsetter);
		}
		batcher.draw(gpgsController, 240, 150 + offsetter, 15, 11, 30, 21, 1, 1, -20);
	}
	
	public void worldStart() {
		world.waitState();
		playedReadyAnimation = false;
		needsStart = true;
		
	}
	
	public void tutorialStart() {
		world.tutorialStateSet();
	}
	public void drawDialogBox() {
		batcher.draw(leftSignEdge, 25, 10, 14, 80);
		batcher.draw(rightSignEdge, 441, 10, 14, 80);
		batcher.draw(numberSegment, 39, 10, 402, 80);	
	}
	
	public void render(float runTime) {

		float delta = runTime - lastRunTime;
		lastRunTime = runTime;
		
		Gdx.gl.glClearColor(0, 0, 0, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		
		batcher.begin();
		batcher.disableBlending();
		drawGrass();
		drawLanes();
		batcher.enableBlending();
		
		if (offset.getValue() > 0)
			offsetManager.update(delta);
		
		if (world.isTutorial()) {
			if(!playedReadyAnimation) {
				setupTweens();
				alpha2.setValue(1);
				playedReadyAnimation = true;
			}
			
			if (!caribouObject.isRunning() && !caribouObject.isJumping())
				batcher.draw(caribou, caribouObject.getPosition() - 20,
						caribouYRender, caribouWidth, caribouHeight);
			else if (caribouObject.isRunning())
				batcher.draw(caribouJumpAnimation.getKeyFrame(runTime),
						caribouObject.getPosition() - 20, caribouYRender,
						caribouWidth / 2.0f, caribouHeight / 2.0f,
						caribouWidth, caribouHeight, 1, 1,
						caribouObject.getRotation());
			else
				batcher.draw(caribouJump, caribouObject.getPosition() - 20,
						caribouYRender, caribouWidth, caribouHeight);
			switch(world.tutorialState()) {
			case LEFT:
				batcher.draw(Control, 0, 0, 118, 270);
				drawDialogBox();
				smallFont.draw(batcher, "Welcome to Caribou Crossing! Time for a quick tutorial.", 39, 22);
				smallFont.draw(batcher, "First, run left by pressing anywhere in the green area.", 39, 42);
				break;
			case RIGHT:
				batcher.draw(Control, 362, 0, 118, 270);
				drawDialogBox();
				smallFont.draw(batcher, "Good! Now try running to the right.", 39, 22);
				smallFont.draw(batcher, "Remember, you can move side to side as far as you want!", 39, 42);
				break;
			case JUMP:
				batcher.draw(Control, 122, 0, 236, 270);
				drawDialogBox();
				smallFont.draw(batcher, "Great! Next, jump a lane of traffic.", 39, 22);
				smallFont.draw(batcher, "Tap anywhere in the green area to jump ahead!", 39, 42);
				break;
			case JUMPLEFT:
				drawDialogBox();
				smallFont.draw(batcher, "When dodging traffic, it's important to jump while moving", 39, 22);
				smallFont.draw(batcher, "side to side. First, try moving left, then use your other", 39, 42);
				smallFont.draw(batcher, "thumb to jump!", 39, 62);
				break;
			case JUMPRIGHT:
				drawDialogBox();
				smallFont.draw(batcher, "Perfect! Finally, jump while moving right to start your", 39, 22);
				smallFont.draw(batcher, "first game of Caribou Crossing. Thanks for playing!", 39, 42);
				break;
			case OFF:
			default:
				break;
			}
		}
		else if (world.isRunning()) {
			drawVehicles();
			playedDiedAnimation = false;
			String score = world.getScore() + "";
			batcher.draw(leftSignEdge, (float) (232 -  (AssetLoader.glyphWidth) * (((float)score.length()) / 2)), 25, 7, 35);
			batcher.draw(rightSignEdge, (float) (241 +  (AssetLoader.glyphWidth) * (((float)score.length()) / 2)), 25, 7, 35);
			batcher.draw(numberSegment, (float) (239 -  (AssetLoader.glyphWidth) * (((float)score.length()) / 2)), 25,
					(AssetLoader.glyphWidth) * (score.length()) + 3 , 35);
			mainFont.draw(batcher, score, 
					(float) (240 -  (AssetLoader.glyphWidth) * (((float) score.length()) / 2)), 31);
			
			if (!caribouObject.isRunning() && !caribouObject.isJumping())
				batcher.draw(caribou, caribouObject.getPosition() - 20,
						caribouYRender, caribouWidth, caribouHeight);
			else if (caribouObject.isRunning())
				batcher.draw(caribouJumpAnimation.getKeyFrame(runTime),
						caribouObject.getPosition() - 20, caribouYRender,
						caribouWidth / 2.0f, caribouHeight / 2.0f,
						caribouWidth, caribouHeight, 1, 1,
						caribouObject.getRotation());
			else
				batcher.draw(caribouJump, caribouObject.getPosition() - 20,
						caribouYRender, caribouWidth, caribouHeight);
		}
		
		else if (world.isReady()) {
			drawVehicles();
			drawMenuUI();
		}
		
		else if (world.isGameOver()) {
			drawVehicles();
			batcher.draw(caribou, caribouObject.getPosition() - 20,
					caribouYRender, caribouWidth, caribouHeight);
			if(!playedDiedAnimation) {
				setupTweens();
				alpha.setValue(1);
				playedDiedAnimation = true;
			}
			if (playsSinceAd >= PLAYS_PER_AD) {
				Gdx.app.log("GameRenderer", "attempting to show interstitial");
				chartboost.showChartBoostInterstitial();
				playsSinceAd = 0;
			}
			
			// High score stuff, ads, etc.
			playedReadyAnimation = false;
			drawGameOverUI();
		}
		
		else if(needsStart) {
			drawVehicles();
			if(!playedReadyAnimation) {
				setupTweens();
				alpha2.setValue(1);
				playedReadyAnimation = true;
			}
			batcher.draw(caribou, caribouObject.getPosition() - 20,
					caribouYRender, caribouWidth, caribouHeight);
			batcher.draw(trafficLightAnimation.getKeyFrame(trafficLightState), 202, 28, 76, 213);
			trafficLightState += delta;
			if (trafficLightAnimation.getKeyFrame(trafficLightState).equals(AssetLoader.redLight)
					&& !playedRed) {
				if (pl.getBooleanPref("sound"))
					AssetLoader.light12.play();
				playedRed = true;
			}
			else if(trafficLightAnimation.getKeyFrame(trafficLightState).equals(AssetLoader.yellowLight)
					&& !playedYellow) {
				if (pl.getBooleanPref("sound"))
					AssetLoader.light12.play();
				playedYellow = true;
			}
			else if(trafficLightAnimation.getKeyFrame(trafficLightState).equals(AssetLoader.greenLight) 
					&& !playedGreen) {
				if (pl.getBooleanPref("sound"))
					AssetLoader.light3.play();
				playedGreen = true;
			}
			if (trafficLightAnimation.isAnimationFinished(trafficLightState)) {
				needsStart = false;
				trafficLightState = 0;
				playedRed = false;
				playedYellow = false;
				playedGreen = false;
				world.start();
			}
		}
		
		batcher.end();
		drawAlphaTransition(delta);
		drawAlpha2Transition(delta, 1, 1, 1);
//		drawCaribouHitBox();
//		drawVehicleHitBoxes();

	}
	
	public void drawCaribouHitBox() {
		shapeRenderer.begin(ShapeType.Filled);
		shapeRenderer.setColor(1, 1, 1, 1);
		shapeRenderer.rect(caribouObject.getHitBox().x, caribouObject.getHitBox().y, caribouObject.getHitBox().width, caribouObject.getHitBox().height);
		shapeRenderer.end();
	}
	
	public void drawVehicleHitBoxes() {
//		drawVehicleHitBox(l1v1);
//		drawVehicleHitBox(l1v2);
//		drawVehicleHitBox(l1v3);
//		drawVehicleHitBox(l2v1);
//		drawVehicleHitBox(l2v2);
//		drawVehicleHitBox(l2v3);
//		drawVehicleHitBox(l3v1);
//		drawVehicleHitBox(l3v2);
//		drawVehicleHitBox(l3v3);
//		drawVehicleHitBox(l4v1);
//		drawVehicleHitBox(l4v2);
//		drawVehicleHitBox(l4v3);
//		drawVehicleHitBox(l5v1);
//		drawVehicleHitBox(l5v2);
//		drawVehicleHitBox(l5v3);
//		drawVehicleHitBox(l6v1);
//		drawVehicleHitBox(l6v2);
//		drawVehicleHitBox(l6v3);
	}
	
	public void drawVehicleHitBox(Vehicle vehicle) {
		shapeRenderer.begin(ShapeType.Filled);
		shapeRenderer.setColor(1, 1, 1, 1);
		shapeRenderer.rect(vehicle.getHitBox().x, vehicle.getHitBox().y, vehicle.getHitBox().width, vehicle.getHitBox().height);
		shapeRenderer.end();
	}
	
	public void incrementPlays() {
		playsSinceAd++;
	}
	
	public boolean isPlayedDiedAnimation() {
		return playedDiedAnimation;
	}

	public void setPlayedDiedAnimation(boolean playedDiedAnimation) {
		this.playedDiedAnimation = playedDiedAnimation;
	}

	private void drawAlphaTransition(float delta) {
		if(alpha.getValue() > 0) {
			alphaManager.update(delta);
			Gdx.gl.glEnable(GL20.GL_BLEND);
			Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
			shapeRenderer.begin(ShapeType.Filled);
			shapeRenderer.setColor(1, 1, 1, alpha.getValue());
			shapeRenderer.rect(0, 0, 480, 270);
			shapeRenderer.end();
			Gdx.gl.glDisable(GL20.GL_BLEND);
		}
	}
	private void drawAlpha2Transition(float delta, float r, float g, float b) {
		if(alpha2.getValue() > 0) {
			alpha2Manager.update(delta);
			Gdx.gl.glEnable(GL20.GL_BLEND);
			Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
			shapeRenderer.begin(ShapeType.Filled);
			shapeRenderer.setColor(r, g, b, alpha2.getValue());
			shapeRenderer.rect(0, 0, 480, 270);
			shapeRenderer.end();
			Gdx.gl.glDisable(GL20.GL_BLEND);
		}
	}
	public OrthographicCamera getCamera() {
		return cam;
	}
}
