package com.erik.CaribouCrossing.android;

import com.erik.cchelpers.GoogleServicesInterface;

public class AndroidGoogleServices implements GoogleServicesInterface {
	
	private AndroidLauncher app;
	
	public AndroidGoogleServices(AndroidLauncher app) {
		this.app = app;
	}

	@Override
	public void signIn() {
		app.signIn();
	}

	@Override
	public void signOut() {
		app.signOut();
	}

	@Override
	public void rateGame() {
		app.rateGame();
	}

	@Override
	public void submitScore(long score) {
		app.submitScore(score);
	}

	@Override
	public void submitAchievement(String achievement) {
		app.submitAchievement(achievement);
	}

	@Override
	public void showScores() {
		app.showScores();
	}
	
	@Override
	public void showAchievements() {
		app.showAchievements();
	}

	@Override
	public boolean isSignedIn() {
		return app.isSignedIn();
	}

}
