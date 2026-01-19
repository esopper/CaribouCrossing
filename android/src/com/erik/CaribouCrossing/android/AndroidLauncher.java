package com.erik.CaribouCrossing.android;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.android.AndroidApplication;
import com.badlogic.gdx.backends.android.AndroidApplicationConfiguration;
import com.chartboost.sdk.CBLocation;
import com.chartboost.sdk.Chartboost;
import com.erik.CaribouCrossing.CCGame;
import com.games.erik.cariboucrossing.R;
import com.google.android.gms.games.Games;
import com.google.android.gms.games.GamesActivityResultCodes;
import com.google.example.games.basegameutils.GameHelper;
import com.google.example.games.basegameutils.GameHelper.GameHelperListener;

public class AndroidLauncher extends AndroidApplication {

	private GameHelper _gameHelper;
	private boolean chartboostEnabled = false;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		AndroidApplicationConfiguration config = new AndroidApplicationConfiguration();
		initialize(new CCGame(new AndroidGoogleServices(this),
				new AndroidChartboost(this)), config);
		// NOTE (portfolio/legacy): API keys have been removed from the public repo.
		// If you want to re-enable Chartboost, provide your own credentials.
		String appId = "";
		String appSignature = "";
		chartboostEnabled = (!"".equals(appId) && !"".equals(appSignature));
		if (chartboostEnabled) {
			Chartboost.startWithAppId(this, appId, appSignature);
			Chartboost.setImpressionsUseActivities(true);
			Chartboost.onCreate(this);
		}

		// Create the GameHelper.
		_gameHelper = new GameHelper(this, GameHelper.CLIENT_GAMES);
		_gameHelper.enableDebugLog(false);

		GameHelperListener gameHelperListener = new GameHelper.GameHelperListener() {
			@Override
			public void onSignInSucceeded() {
			}

			@Override
			public void onSignInFailed() {
			}
		};
		_gameHelper.setMaxAutoSignInAttempts(0);
		_gameHelper.setup(gameHelperListener);

	}

	@Override
	public void onStart() {
		super.onStart();
		_gameHelper.onStart(this);
		if (chartboostEnabled) {
			Chartboost.onStart(this);
			Chartboost.cacheInterstitial(CBLocation.LOCATION_DEFAULT);
		}
	}

	@Override
	public void onResume() {
		super.onResume();
		if (chartboostEnabled) {
			Chartboost.onResume(this);
		}
	}

	@Override
	public void onPause() {
		super.onPause();
		if (chartboostEnabled) {
			Chartboost.onPause(this);
		}
	}

	@Override
	public void onStop() {
		super.onStop();
		_gameHelper.onStop();
		if (chartboostEnabled) {
			Chartboost.onStop(this);
		}
	}

	@Override
	public void onDestroy() {
		super.onDestroy();
		if (chartboostEnabled) {
			Chartboost.onDestroy(this);
		}
	}

	@Override
	public void onBackPressed() {
		// If an interstitial is on screen, close it.
		if (chartboostEnabled && Chartboost.onBackPressed())
			return;
		else
			super.onBackPressed();
	}

	@Override
	protected void onActivityResult(int requestCode, int resultCode, Intent data) {
		
		if((requestCode == 9002
                && resultCode == GamesActivityResultCodes.RESULT_RECONNECT_REQUIRED) ||
                (requestCode == 9001
                && resultCode == GamesActivityResultCodes.RESULT_RECONNECT_REQUIRED)) {
			_gameHelper.disconnect();
		}
		else {
			super.onActivityResult(requestCode, resultCode, data);
			_gameHelper.onActivityResult(requestCode, resultCode, data);
		}
	}

	public void showInterstitial() {
		Gdx.app.log("AndroidLauncher", "showInterstitial");
		if (chartboostEnabled) {
			Chartboost.showInterstitial(CBLocation.LOCATION_DEFAULT);
			Chartboost.cacheInterstitial(CBLocation.LOCATION_DEFAULT);
		}
	}

	public void signIn() {
		try {
			runOnUiThread(new Runnable() {
				// @Override
				public void run() {
					_gameHelper.beginUserInitiatedSignIn();
				}
			});
		} catch (Exception e) {
			Gdx.app.log("AndroidLauncher", "Log in failed: " + e.getMessage()
					+ ".");
		}

	}

	public void signOut() {
		try {
			runOnUiThread(new Runnable() {
				// @Override
				public void run() {
					_gameHelper.signOut();
				}
			});
		} catch (Exception e) {
			Gdx.app.log("MainActivity", "Log out failed: " + e.getMessage()
					+ ".");
		}
	}

	public void rateGame() {
		Gdx.app.log("AndroidLauncher", "Starting Rate Activity");

		String str = "https://play.google.com/store/apps/details?id=com.games.erik.cariboucrossing";
		startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(str)));
	}

	public void submitScore(long score) {
		if (isSignedIn() == true) {
			Games.Leaderboards.submitScore(_gameHelper.getApiClient(),
					getString(R.string.leaderboard_id), score);
			startActivityForResult(Games.Leaderboards.getLeaderboardIntent(
					_gameHelper.getApiClient(),
					getString(R.string.leaderboard_id)), 9002);
		} else {
			
		}
	}

	public void submitAchievement(String achievement) {
		if (isSignedIn() == true) {
			if (achievement.equals("speedy")) {
				Games.Achievements.unlock(_gameHelper.getApiClient(),
						getString(R.string.achievement_speedy));
			} else if (achievement.equals("slowpoke")) {
				Games.Achievements.unlock(_gameHelper.getApiClient(),
						getString(R.string.achievement_slowpoke));
			} else if (achievement.equals("rainbow")) {
				Games.Achievements.unlock(_gameHelper.getApiClient(),
						getString(R.string.achievement_rainbow));
			} else if (achievement.equals("endurance")) {
				Games.Achievements.unlock(_gameHelper.getApiClient(),
						getString(R.string.achievement_endurance));
			} else if (achievement.equals("amateur")) {
				Games.Achievements.increment(_gameHelper.getApiClient(),
						getString(R.string.achievement_amateur), 1);
			} else if (achievement.equals("pro")) {
				Games.Achievements.increment(_gameHelper.getApiClient(),
						getString(R.string.achievement_pro), 1);
			} else if (achievement.equals("veteran")) {
				Games.Achievements.increment(_gameHelper.getApiClient(),
						getString(R.string.achievement_veteran), 1);
			}
		} else {
		}
	}

	public void showScores() {
		if (isSignedIn() == true) {
			Gdx.app.log("AndroidLauncher", "Starting Leaderboard");
			startActivityForResult(Games.Leaderboards.getLeaderboardIntent(
					_gameHelper.getApiClient(),
					getString(R.string.leaderboard_id)), 9002);
		}
		else {
			signIn();
		}
	}
	
	public void showAchievements() {
		if (isSignedIn() == true) {
			Gdx.app.log("AndroidLauncher", "Starting Achievements");
			startActivityForResult(Games.Achievements.getAchievementsIntent(
					_gameHelper.getApiClient()), 9001);
		}
		else {
			signIn();
		}
	}

	public boolean isSignedIn() {
		return _gameHelper.isSignedIn();
	}
	

}
