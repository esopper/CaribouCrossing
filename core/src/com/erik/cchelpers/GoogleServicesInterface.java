package com.erik.cchelpers;

public interface GoogleServicesInterface {
	public void signIn();
	public void signOut();
	public void rateGame();
	public void submitScore(long score);
	public void submitAchievement(String achievement);
	public void showScores();
	public void showAchievements();
	public boolean isSignedIn();
}
