package com.erik.gameobjects;

public class Lane extends Scrollable {
	
	private boolean isScored = false;

	public boolean isScored() {
		return isScored;
	}

	public void setScored(boolean isScored) {
		this.isScored = isScored;
	}

	public Lane(float x, float y) {
		super(x, y, 500, 60, 0);
	}

	public void resetVert(float newX, float newY) {
		super.reset(newX, newY);
		isScored = false;
	}
	
	public void onRestart(float x, float y, int width, int height, float scrollSpeed) {
		super.onRestart(x, y, width, height, scrollSpeed);
		isScored = false;
	}
}
