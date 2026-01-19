package com.erik.CaribouCrossing.desktop;

import com.badlogic.gdx.Gdx;
import com.erik.cchelpers.GoogleServicesInterface;

public class DesktopGoogleServices implements GoogleServicesInterface {

	public void signIn() {
		Gdx.app.log("DesktopGoogleServices", "signIn()");
	}

	public void signOut() {
		Gdx.app.log("DesktopGoogleServices", "signOut()");
	}

	public void rateGame() {
		Gdx.app.log("DesktopGoogleServices", "rateGame()");		
	}

	public void submitScore(long score) {
		Gdx.app.log("DesktopGoogleServices", "submitScore(" + score + ")");	
	}

	public void submitAchievement(String achievement) {
		Gdx.app.log("DesktopGoogleServices", "submitAchievement(" + achievement + ")");		
	}

	public void showScores() {
		Gdx.app.log("DesktopGoogleServices", "showScores()");		
	}
	
	public void showAchievements() {
		Gdx.app.log("DesktopGoogleServices", "showAchievements()");
	}

	public boolean isSignedIn() {
		Gdx.app.log("DesktopGoogleServices", "isSignedIn()");		
		return false;
	}

}
