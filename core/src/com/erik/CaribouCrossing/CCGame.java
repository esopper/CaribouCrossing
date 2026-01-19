package com.erik.CaribouCrossing;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.erik.cchelpers.AssetLoader;
import com.erik.cchelpers.ChartboostInterface;
import com.erik.cchelpers.GoogleServicesInterface;
import com.erik.cchelpers.PreferenceLoader;
import com.erik.screens.SplashScreen;

public class CCGame extends Game {
	
	private ChartboostInterface chartboost;
	private GoogleServicesInterface gps;
	private PreferenceLoader pl;
	
	public CCGame(GoogleServicesInterface gps, ChartboostInterface chartboost) {
		this.chartboost = chartboost;
		this.gps = gps;
	}
	

	@Override
	public void create() {
		Gdx.app.log("ZBGame", "created");
		AssetLoader.load();
		this.pl = new PreferenceLoader();
		setScreen(new SplashScreen(this, gps, chartboost, pl));
	}
	
	@Override
	public void dispose() {
		super.dispose();
		AssetLoader.dispose();
	}
	
}
