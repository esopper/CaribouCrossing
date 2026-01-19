package com.erik.CaribouCrossing;

import com.badlogic.gdx.Gdx;
import com.erik.cchelpers.GoogleServicesInterface;

public class IOSGoogleServices implements GoogleServicesInterface {

	@Override
	public void signIn() {
		Gdx.app.log("IOSGoogleServices", "signIn()");
	}

	@Override
	public void signOut() {
		Gdx.app.log("IOSGoogleServices", "signOut()");
	}

	@Override
	public void rateGame() {
		Gdx.app.log("IOSGoogleServices", "rateGame()");		
	}

	@Override
	public void submitScore(long score) {
		Gdx.app.log("IOSGoogleServices", "submitScore(" + score + ")");	
	}

	@Override
	public void submitAchievement(String achievement) {
		Gdx.app.log("IOSGoogleServices", "submitAchievement(" + achievement + ")");		
	}

	@Override
	public void showScores() {
		Gdx.app.log("IOSGoogleServices", "showScores()");		
	}
	
	public void showAchievements() {
		Gdx.app.log("IOSGoogleServices", "showAchievements()");
	}

	@Override
	public boolean isSignedIn() {
		Gdx.app.log("IOSGoogleServices", "isSignedIn()");		
		return false;
	}

}
