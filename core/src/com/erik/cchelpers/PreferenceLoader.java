package com.erik.cchelpers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;

public class PreferenceLoader {
	
	public Preferences prefs;
	
	public PreferenceLoader() {
		prefs = Gdx.app.getPreferences("CaribouCrossing");
		if (!prefs.contains("highScore")) {
			prefs.putInteger("highScore", 0);
			prefs.flush();
		}
		if (!prefs.contains("showAds")) {
			prefs.putBoolean("showAds", true);
			prefs.flush();
		}
		if (!prefs.contains("sound")) {
			prefs.putBoolean("sound", true);
			prefs.flush();
		}
		if (!prefs.contains("doneTutorial")) {
			prefs.putBoolean("doneTutorial", false);
			prefs.flush();
		}
	}
	
	public void setHighScore(int val) {
		prefs.putInteger("highScore", val);
		prefs.flush();
	}
	
	public int getHighScore() {
		return prefs.getInteger("highScore");
	}
	
	public void setShowAds(boolean tf) {
		prefs.putBoolean("showAds", tf);
		prefs.flush();
	}
	
	public boolean getshowAds() {
		return prefs.getBoolean("showAds");
	}
	
	public boolean doTutorial() {
		return !prefs.getBoolean("tutorial");
	}
	
	public boolean getBooleanPref(String prefName) {
		return prefs.getBoolean(prefName);
	}
	
	public void toggleBooleanPref(String prefName) {
		if (prefs.getBoolean(prefName)) {
			prefs.putBoolean(prefName, false);
			prefs.flush();
		}
		else {
			prefs.putBoolean(prefName, true);
			prefs.flush();
		}
	}

	public void finishedTutorial() {
		prefs.putBoolean("tutorial", true);
		prefs.flush();
	}
}
