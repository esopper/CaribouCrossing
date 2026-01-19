package com.erik.cchelpers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class AssetLoader {
	
	public Preferences prefs;
	
	// Background texture, splash screen logo
	public static Texture backgroundTexture, logoTexture;
	public static TextureRegion grass, lane;
	public static TextureRegion logo;
	
	// Main UI textures
	public static Texture CCSignTexture, GameOverSignTexture, BarTexture, playButtonUpTexture, playButtonDownTexture, leaderboardButtonUpTexture,
		leaderboardButtonDownTexture, achievementsButtonUpTexture, achievementsButtonDownTexture, numberSegmentTexture, signEdgeTexture,
		rateButtonUpTexture, rateButtonDownTexture, soundOnTexture, soundOffTexture, gpgsControllerTexture;
	public static TextureRegion CCSign, GameOverSign, Bar, playButtonUp, playButtonDown, leaderboardButtonUp, leaderboardButtonDown,
		achievementsButtonUp, achievementsButtonDown, numberSegment, leftSignEdge, rightSignEdge, 
		rateButtonUp, rateButtonDown, soundOn, soundOff, gpgsController;
	public static Texture ControlsTexture;
	public static TextureRegion Controls;
	
	// Vehicle textures
	public static Texture busTexture, sportscarTexture, sportsBikeTexture, semiTexture, scooterTexture, sedanTexture;
	public static TextureRegion scooter, sportsBike, sedan, sportsCar, semi, bus;
	public static TextureRegion scooterR, sportsBikeR, sedanR, sportsCarR, semiR, busR;
	
	// Caribou textures
	public static Texture caribouTexture, caribouJumpTexture;
	public static Animation caribouJumpAnimation;
	public static TextureRegion caribou, caribouJump;
	
	// Traffic light textures;
	public static Animation trafficLightAnimation;
	public static Texture redLightTexture, yellowLightTexture, greenLightTexture;
	public static TextureRegion redLight, yellowLight, greenLight;
	
	// Game font
	public static BitmapFont mainFont;
	public static BitmapFont smallFont;
	public static float glyphWidth;
	
	// Game sounds
	public static Sound score;
	public static Sound hit;
	public static Sound light12;
	public static Sound light3;
	
	// Chartboost interface
	public static ChartboostInterface chartboost;
	
	public static void load() {
		
		// Setup game textures
		logoTexture = new Texture(Gdx.files.internal("data/logo.png"));
		logoTexture.setFilter(TextureFilter.Linear, TextureFilter.Linear);
		
		logo = new TextureRegion(logoTexture, 0, 0, 800, 812);
		
		backgroundTexture = new Texture(Gdx.files.internal("data/backgroundTexture.png"));
		backgroundTexture.setFilter(TextureFilter.Nearest, TextureFilter.Nearest);
		
		// Initialize main menu UI
		playButtonUpTexture = new Texture(Gdx.files.internal("data/playbuttonUp.png"));
		playButtonDownTexture = new Texture(Gdx.files.internal("data/playbuttonDown.png"));
		playButtonUp = new TextureRegion(playButtonUpTexture, 0, 0, 133, 97);
		playButtonUp.flip(false, true);
		playButtonDown = new TextureRegion(playButtonDownTexture, 0, 0, 133, 97);
		playButtonDown.flip(false, true);
		leaderboardButtonUpTexture = new Texture(Gdx.files.internal("data/leaderboardButtonUp.png"));
		leaderboardButtonDownTexture = new Texture(Gdx.files.internal("data/leaderboardButtonDown.png"));
		leaderboardButtonUp = new TextureRegion(leaderboardButtonUpTexture, 0, 0, 114, 48);
		leaderboardButtonUp.flip(false, true);
		leaderboardButtonDown = new TextureRegion(leaderboardButtonDownTexture, 0, 0, 114, 48);
		leaderboardButtonDown.flip(false, true);
		rateButtonUpTexture = new Texture(Gdx.files.internal("data/rateButtonUp.png"));
		rateButtonDownTexture = new Texture(Gdx.files.internal("data/rateButtonDown.png"));
		rateButtonUp = new TextureRegion(rateButtonUpTexture, 0, 0, 114, 48);
		rateButtonUp.flip(false, true);
		rateButtonDown = new TextureRegion(rateButtonDownTexture, 0, 0, 114, 48);
		rateButtonDown.flip(false, true);
		achievementsButtonUpTexture = new Texture(Gdx.files.internal("data/achievementsButtonUp.png"));
		achievementsButtonDownTexture = new Texture(Gdx.files.internal("data/achievementsButtonDown.png"));
		achievementsButtonUp = new TextureRegion(achievementsButtonUpTexture, 0, 0, 114, 48);
		achievementsButtonUp.flip(false, true);
		achievementsButtonDown = new TextureRegion(achievementsButtonDownTexture, 0, 0, 114, 48);
		achievementsButtonDown.flip(false, true);
		soundOnTexture = new Texture(Gdx.files.internal("data/soundOn.png"));
		soundOffTexture = new Texture(Gdx.files.internal("data/soundOff.png"));
		soundOn = new TextureRegion(soundOnTexture, 0, 0, 114, 48);
		soundOn.flip(false, true);
		soundOff = new TextureRegion(soundOffTexture, 0, 0, 114, 48);
		soundOff.flip(false, true);
		gpgsControllerTexture = new Texture(Gdx.files.internal("data/gpgsController.png"));
		gpgsController = new TextureRegion(gpgsControllerTexture, 0, 0, 512, 366);
		gpgsController.flip(false, true);
		
		// UI Top panels
		CCSignTexture = new Texture(Gdx.files.internal("data/CCSign.png"));
		CCSign = new TextureRegion(CCSignTexture, 0, 0, 363, 73);
		CCSign.flip(false, true);
		GameOverSignTexture = new Texture(Gdx.files.internal("data/GameOverSign.png"));
		GameOverSign = new TextureRegion(GameOverSignTexture, 0, 0, 211, 102);
		GameOverSign.flip(false, true);
		BarTexture = new Texture(Gdx.files.internal("data/bar.png"));
		Bar = new TextureRegion(BarTexture, 0, 0, 10, 10);
		Bar.flip(false, true);
		numberSegmentTexture = new Texture(Gdx.files.internal("data/numberSegment.png"));
		numberSegment = new TextureRegion(numberSegmentTexture, 0, 0, 1, 48);
		signEdgeTexture = new Texture(Gdx.files.internal("data/signEdge.png"));
		leftSignEdge = new TextureRegion(signEdgeTexture, 0, 0, 7, 48);
		rightSignEdge = new TextureRegion(signEdgeTexture, 0, 0, 7, 48);
		rightSignEdge.flip(true, false);
		ControlsTexture = new Texture(Gdx.files.internal("data/control.png"));
		Controls = new TextureRegion(ControlsTexture, 0, 0, 1, 1);
				
		grass = new TextureRegion(backgroundTexture, 0, 0, 500, 60);
		grass.flip(false, true);
		
		lane = new TextureRegion(backgroundTexture, 0, 60, 500, 60);
		lane.flip(false, true);
		
		caribouTexture = new Texture(Gdx.files.internal("data/caribou.png"));
		caribou = new TextureRegion(caribouTexture, 0, 0, 37, 37);
		caribou.flip(false, true);
		
		caribouJumpTexture = new Texture(Gdx.files.internal("data/caribouJumping.png"));
		caribouJump = new TextureRegion(caribouJumpTexture, 0, 0, 37, 43);
		caribouJump.flip(false, true);
		
		TextureRegion[] caribouJumpArray = { caribou, caribouJump, caribou };
		caribouJumpAnimation = new Animation(.25f, caribouJumpArray);
		caribouJumpAnimation.setPlayMode(Animation.PlayMode.LOOP_PINGPONG);
		
		// Initialize vehicles
		busTexture = new Texture(Gdx.files.internal("data/bus.png"));
		sportscarTexture = new Texture(Gdx.files.internal("data/sportscar.png"));
		sportsBikeTexture = new Texture(Gdx.files.internal("data/sportsbike.png"));
		semiTexture = new Texture(Gdx.files.internal("data/semi.png"));
		scooterTexture = new Texture(Gdx.files.internal("data/scooter.png"));
		sedanTexture = new Texture(Gdx.files.internal("data/sedan.png"));
		scooter = new TextureRegion(scooterTexture, 0, 0, 62, 40);
		sportsBike = new TextureRegion(sportsBikeTexture, 0, 0, 75, 34);
		sedan = new TextureRegion(sedanTexture, 0, 0, 83, 44);
		sportsCar = new TextureRegion(sportscarTexture, 0, 0, 98, 51);
		semi = new TextureRegion(semiTexture, 0, 0, 136, 36);
		bus = new TextureRegion(busTexture, 0, 0, 100, 37);
		scooterR = new TextureRegion(scooterTexture, 0, 0, 62, 40);
		scooterR.flip(true, false);
		sportsBikeR = new TextureRegion(sportsBikeTexture, 0, 0, 75, 34);
		sportsBikeR.flip(true, false);
		sedanR = new TextureRegion(sedanTexture, 0, 0, 83, 44);
		sedanR.flip(true, false);
		sportsCarR = new TextureRegion(sportscarTexture, 0, 0, 98, 51);
		sportsCarR.flip(true, false);
		semiR = new TextureRegion(semiTexture, 0, 0, 133, 36);
		semiR.flip(true, false);
		busR = new TextureRegion(busTexture, 0, 0, 100, 37);
		busR.flip(true, false);
		
		// Traffic light animation
		redLightTexture = new Texture(Gdx.files.internal("data/redLight.png"));
		yellowLightTexture = new Texture(Gdx.files.internal("data/yellowLight.png"));
		greenLightTexture  = new Texture(Gdx.files.internal("data/greenLight.png"));
		redLight = new TextureRegion(redLightTexture, 0, 0, 76, 213);
		redLight.flip(false, true);
		yellowLight = new TextureRegion(yellowLightTexture, 0, 0, 76, 213);
		yellowLight.flip(false, true);
		greenLight = new TextureRegion(greenLightTexture, 0, 0, 76, 213);
		greenLight.flip(false, true);
		TextureRegion[] trafficLightArray = { redLight, yellowLight, greenLight };
		trafficLightAnimation = new Animation(1f, trafficLightArray);
		trafficLightAnimation.setPlayMode(Animation.PlayMode.LOOP);
		
		// Setup fonts
		mainFont = new BitmapFont(Gdx.files.internal("data/highwayFont.fnt"), true);
		mainFont.getRegion().getTexture().setFilter(TextureFilter.Linear, TextureFilter.Linear);
		mainFont.setFixedWidthGlyphs("0123456789");
		mainFont.getData().setScale(.2f);
		GlyphLayout gl = new GlyphLayout();
		gl.setText(mainFont, "0");
		glyphWidth = gl.width;
		smallFont = new BitmapFont(Gdx.files.internal("data/highwayFont.fnt"), true);
		smallFont.getRegion().getTexture().setFilter(TextureFilter.Linear, TextureFilter.Linear);
		smallFont.getData().setScale(.1f);
		
		// Setup preferences
		
		
		// Setup sounds
		score = Gdx.audio.newSound(Gdx.files.internal("data/score.wav"));
		hit = Gdx.audio.newSound(Gdx.files.internal("data/hit.wav"));
		light12 = Gdx.audio.newSound(Gdx.files.internal("data/12.wav"));
		light3 = Gdx.audio.newSound(Gdx.files.internal("data/3.wav"));
	}

	
	
	public static void dispose() {
		CCSignTexture.dispose();
		GameOverSignTexture.dispose();
		BarTexture.dispose();
		playButtonUpTexture.dispose(); 
		playButtonDownTexture.dispose(); 
		leaderboardButtonUpTexture.dispose();
		leaderboardButtonDownTexture.dispose(); 
		achievementsButtonUpTexture.dispose();
		achievementsButtonDownTexture.dispose();
		numberSegmentTexture.dispose();
		signEdgeTexture.dispose();
		rateButtonUpTexture.dispose(); 
		rateButtonDownTexture.dispose(); 
		soundOnTexture.dispose();
		soundOffTexture.dispose();
		backgroundTexture.dispose(); 
		logoTexture.dispose();
		ControlsTexture.dispose();
		busTexture.dispose();
		sportscarTexture.dispose();
		sportsBikeTexture.dispose();
		semiTexture.dispose();
		scooterTexture.dispose();
		sedanTexture.dispose();
		caribouTexture.dispose();
		caribouJumpTexture.dispose();
		redLightTexture.dispose();
		yellowLightTexture.dispose();
		greenLightTexture.dispose();
		score.dispose();
		hit.dispose();
		light12.dispose();
		light3.dispose();
		mainFont.dispose();
	}

	
}
