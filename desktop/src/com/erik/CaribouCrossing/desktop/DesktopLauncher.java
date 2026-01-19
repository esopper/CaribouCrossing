package com.erik.CaribouCrossing.desktop;

import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;
import com.erik.CaribouCrossing.CCGame;

public class DesktopLauncher {
	public static void main (String[] arg) {
		LwjglApplicationConfiguration config = new LwjglApplicationConfiguration();
		config.title = "Caribou Crossing";
		config.width = 480;
		config.height = 270;
		new LwjglApplication(new CCGame(new DesktopGoogleServices(), new DesktopChartboost()), config);
	}
}
