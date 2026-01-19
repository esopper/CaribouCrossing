package com.erik.gameobjects;

import com.badlogic.gdx.math.Vector2;
import com.erik.cchelpers.CCConfig;

public class Scrollable {
	
	protected Vector2 position;
	protected Vector2 oldPosition;
	protected Vector2 velocity;
	protected Vector2 originalVelocity;
	protected int width;
	protected int height;
	protected boolean isScrolledLeft, isScrolledRight, isScrolledDown;
	protected boolean isJumping;
	
	public Scrollable(float x, float y, int width, int height, float scrollSpeed) {
		position = new Vector2(x, y);
		velocity = new Vector2(scrollSpeed, 0);
		originalVelocity = new Vector2(scrollSpeed, 0);
		this.width = width;
		this.height = height;
		isScrolledLeft = false;
		isScrolledRight = false;
		isScrolledDown = false;
		isJumping = false;
	}
	
	public void update(float delta) {
		position.add(velocity);
		
		if (isJumping) {
			if (position.y > oldPosition.y + CCConfig.JUMP_DISTANCE_Y) {
				isJumping = false;
				velocity.y = 0;				
			}
		}
		
		if (position.x + width < 0 && velocity.x < 0) {
			isScrolledLeft = true;
		}
		
		if (position.x > CCConfig.SCROLLED_RIGHT_X && velocity.x > 0) {
			isScrolledRight = true;
		}
		
		if (position.y >= CCConfig.SCROLLED_DOWN_Y) {
			isScrolledDown = true;
		}
	}
	
	public void jump() {
		velocity.y = 10;
		oldPosition = new Vector2(position.x, position.y);
		isJumping = true;

	}
	
	public void stop() {
		velocity.x = 0;
		velocity.y = 0;
		isJumping = false;
	}
	
	public void modifyVelocity(float changeX, float changeY) {
		velocity.set(changeX, changeY);
	}
	
	public float getXVelocity() {
		return velocity.x;
	}
	
	public float getOriginalXVelocity() {
		return originalVelocity.x;
	}
	
	public void reset(float newX, float newY) {
		position.set(newX, newY);
		isScrolledLeft = false;
		isScrolledRight = false;
		isScrolledDown = false;
	}
	
	
	public void resetVelocity() {
		//if(isJumping)
			setXVelocity(originalVelocity.x);
		//else
			//setVelocity(originalVelocity);
	}
	
	public void resetVelocity(float x) {
		setXVelocity(x);
	}
	
	public void onRestart(float x, float y, int width, int height, float scrollSpeed) {
		position.x = x;
		position.y = y;
		velocity.x = scrollSpeed;
		velocity.y = 0;
		this.width = width;
		this.height = height;
		isScrolledLeft = false;
		isScrolledRight = false;
		isScrolledDown = false;
		isJumping = false;
	}
	
	public boolean isScrolledLeft() {
		return isScrolledLeft;
	}
	
	public boolean isScrolledRight() {
		return isScrolledRight;
	}
	
	public boolean isScrolledDown() {
		return isScrolledDown;
	}
	
	public Vector2 getVelocity() {
		return velocity;
	}
	
	public void setVelocity(Vector2 newVelocity) {
		velocity = newVelocity.cpy();
	}
	
	public void setXVelocity(float xVel) {
		velocity.x = xVel;
	}
	
	public void setVelocityY(float yVel) {
		velocity.set(velocity.x, yVel);
	}
	
	public Vector2 getOriginalVelocity() {
		return originalVelocity;
	}
	
	public void setOriginalVelocity(Vector2 newOriginalVelocity) {
		this.originalVelocity = newOriginalVelocity;
	}
	
	public boolean isJumping() {
		return isJumping;
	}
	
	public float getX() {
		return position.x;
	}
	
	public float getY() {
		return position.y;
	}
	
	public int getWidth() {
		return width;
	}
	
	public int getHeight() {
		return height;
	}

}
