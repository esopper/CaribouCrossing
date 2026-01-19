package com.erik.CaribouCrossing.android;

import com.erik.cchelpers.ChartboostInterface;

public class AndroidChartboost implements ChartboostInterface {
	private AndroidLauncher app;

	public AndroidChartboost(AndroidLauncher app) {
		this.app = app;
	}
	
	public void showChartBoostInterstitial() {
		app.showInterstitial();
	}

}
