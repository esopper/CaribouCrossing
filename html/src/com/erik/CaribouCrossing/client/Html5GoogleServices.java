package com.erik.CaribouCrossing.client;

import com.badlogic.gdx.Gdx;
import com.erik.cchelpers.GoogleServicesInterface;

public class Html5GoogleServices implements GoogleServicesInterface {

	@Override
	public void signIn() {
		Gdx.app.log("Html5GoogleServices", "signIn()");
	}

	@Override
	public void signOut() {
		Gdx.app.log("Html5GoogleServices", "signOut()");
	}

	@Override
	public void rateGame() {
		Gdx.app.log("Html5GoogleServices", "rateGame()");		
	}

	@Override
	public void submitScore(long score) {
		Gdx.app.log("Html5GoogleServices", "submitScore(" + score + ")");	
	}

	@Override
	public void submitAchievement(String achievement) {
		Gdx.app.log("Html5GoogleServices", "submitAchievement(" + achievement + ")");		
	}

	@Override
	public void showScores() {
		Gdx.app.log("Html5GoogleServices", "showScores()");		
	}
	
	@Override
	public void showAchievements() {
		Gdx.app.log("Html5GoogleServices", "showAchievements()");
	}

	@Override
	public boolean isSignedIn() {
		Gdx.app.log("Html5GoogleServices", "isSignedIn()");		
		return false;
	}

}
