package com.erik.CaribouCrossing;

import com.badlogic.gdx.Gdx;
import com.erik.cchelpers.ChartboostInterface;

public class IOSChartboost implements ChartboostInterface {
	
	public void showChartBoostInterstitial() {
		Gdx.app.log("iosChartboost", "Show Interstitial");
	}
	
}
