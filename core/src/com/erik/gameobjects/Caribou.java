package com.erik.gameobjects;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Rectangle;

public class Caribou {
	
	// Caribou will rotate left or right depending on movement
	private float rotation;
	private float rotationVel;
	@SuppressWarnings("unused")
	private int width;
	@SuppressWarnings("unused")
	private int height;
	
	// Caribou can only move in x-direction
	private float position;
	private float velocity;
	private float acceleration;
	
	private ScrollHandler scroller;
	
	private boolean isRunning = false;
	
	private Rectangle hitBox;
	
	private Direction direction;
	
	private boolean isAlive;
	
	public Caribou(float position, int width, int height, ScrollHandler scroller) {
		this.position = position;
		this.width = width;
		this.height = height;
		
		this.velocity = 0;
		this.acceleration = 0;
		
		this.rotationVel = 0;
		
		this.scroller = scroller;
		this.hitBox = new Rectangle();
		
		isAlive = true;
		Gdx.app.log("Caribou", "constructed");
		direction = Direction.STILL;
	}
	
	public void update(float delta) {
		
		velocity += (acceleration * delta);
		position += velocity;
		hitBox.set(position - 11 , 222, 19, 32);
		rotation += rotationVel;
		
		if ((direction.equals(Direction.RIGHT) && velocity <= 0) || (direction.equals(Direction.LEFT) && velocity >= 0)) {
			stop();
		}
		
		if (Math.abs(velocity) > 5) {
			velocity = Math.signum(velocity) * 5;
		}
		
		if (rotationVel < 0 && rotation < -60) {
			rotation = -60;
		}
		
		if (rotationVel > 0 && rotation > 60) {
			rotation = 60;
		}
		
		if (position < 120) {
			position = 120;
			scroller.getGrass1().resetVelocity(-velocity);
			scroller.getGrass2().resetVelocity(-velocity);
			scroller.getLane11().resetVelocity(-velocity);
			scroller.getLane12().resetVelocity(-velocity);
			scroller.getLane21().resetVelocity(-velocity);
			scroller.getLane22().resetVelocity(-velocity);
			scroller.getLane31().resetVelocity(-velocity);
			scroller.getLane32().resetVelocity(-velocity);
			scroller.getLane41().resetVelocity(-velocity);
			scroller.getLane42().resetVelocity(-velocity);
			scroller.getLane51().resetVelocity(-velocity);
			scroller.getLane52().resetVelocity(-velocity);
			scroller.getLane61().resetVelocity(-velocity);
			scroller.getLane62().resetVelocity(-velocity);
			scroller.getL1v1().resetVelocity(scroller.getL1v1().getOriginalXVelocity() - velocity);
			scroller.getL1v2().resetVelocity(scroller.getL1v2().getOriginalXVelocity() - velocity);
			scroller.getL1v3().resetVelocity(scroller.getL1v3().getOriginalXVelocity() - velocity);
			scroller.getL2v1().resetVelocity(scroller.getL2v1().getOriginalXVelocity() - velocity);
			scroller.getL2v2().resetVelocity(scroller.getL2v2().getOriginalXVelocity() - velocity);
			scroller.getL2v3().resetVelocity(scroller.getL2v3().getOriginalXVelocity() - velocity);
			scroller.getL3v1().resetVelocity(scroller.getL3v1().getOriginalXVelocity() - velocity);
			scroller.getL3v2().resetVelocity(scroller.getL3v2().getOriginalXVelocity() - velocity);
			scroller.getL3v3().resetVelocity(scroller.getL3v3().getOriginalXVelocity() - velocity);
			scroller.getL4v1().resetVelocity(scroller.getL4v1().getOriginalXVelocity() - velocity);
			scroller.getL4v2().resetVelocity(scroller.getL4v2().getOriginalXVelocity() - velocity);
			scroller.getL4v3().resetVelocity(scroller.getL4v3().getOriginalXVelocity() - velocity);
			scroller.getL5v1().resetVelocity(scroller.getL5v1().getOriginalXVelocity() - velocity);
			scroller.getL5v2().resetVelocity(scroller.getL5v2().getOriginalXVelocity() - velocity);
			scroller.getL5v3().resetVelocity(scroller.getL5v3().getOriginalXVelocity() - velocity);
			scroller.getL6v1().resetVelocity(scroller.getL6v1().getOriginalXVelocity() - velocity);
			scroller.getL6v2().resetVelocity(scroller.getL6v2().getOriginalXVelocity() - velocity);
			scroller.getL6v3().resetVelocity(scroller.getL6v3().getOriginalXVelocity() - velocity);

		}
		else if (position > 360) {
			position = 360;
			scroller.getGrass1().resetVelocity(-velocity);
			scroller.getGrass2().resetVelocity(-velocity);
			scroller.getLane11().resetVelocity(-velocity);
			scroller.getLane12().resetVelocity(-velocity);
			scroller.getLane21().resetVelocity(-velocity);
			scroller.getLane22().resetVelocity(-velocity);
			scroller.getLane31().resetVelocity(-velocity);
			scroller.getLane32().resetVelocity(-velocity);
			scroller.getLane41().resetVelocity(-velocity);
			scroller.getLane42().resetVelocity(-velocity);
			scroller.getLane51().resetVelocity(-velocity);
			scroller.getLane52().resetVelocity(-velocity);
			scroller.getLane61().resetVelocity(-velocity);
			scroller.getLane62().resetVelocity(-velocity);
			scroller.getL1v1().resetVelocity(scroller.getL1v1().getOriginalXVelocity() - velocity);
			scroller.getL1v2().resetVelocity(scroller.getL1v2().getOriginalXVelocity() - velocity);
			scroller.getL1v3().resetVelocity(scroller.getL1v3().getOriginalXVelocity() - velocity);
			scroller.getL2v1().resetVelocity(scroller.getL2v1().getOriginalXVelocity() - velocity);
			scroller.getL2v2().resetVelocity(scroller.getL2v2().getOriginalXVelocity() - velocity);
			scroller.getL2v3().resetVelocity(scroller.getL2v3().getOriginalXVelocity() - velocity);
			scroller.getL3v1().resetVelocity(scroller.getL3v1().getOriginalXVelocity() - velocity);
			scroller.getL3v2().resetVelocity(scroller.getL3v2().getOriginalXVelocity() - velocity);
			scroller.getL3v3().resetVelocity(scroller.getL3v3().getOriginalXVelocity() - velocity);
			scroller.getL4v1().resetVelocity(scroller.getL4v1().getOriginalXVelocity() - velocity);
			scroller.getL4v2().resetVelocity(scroller.getL4v2().getOriginalXVelocity() - velocity);
			scroller.getL4v3().resetVelocity(scroller.getL4v3().getOriginalXVelocity() - velocity);
			scroller.getL5v1().resetVelocity(scroller.getL5v1().getOriginalXVelocity() - velocity);
			scroller.getL5v2().resetVelocity(scroller.getL5v2().getOriginalXVelocity() - velocity);
			scroller.getL5v3().resetVelocity(scroller.getL5v3().getOriginalXVelocity() - velocity);
			scroller.getL6v1().resetVelocity(scroller.getL6v1().getOriginalXVelocity() - velocity);
			scroller.getL6v2().resetVelocity(scroller.getL6v2().getOriginalXVelocity() - velocity);
			scroller.getL6v3().resetVelocity(scroller.getL6v3().getOriginalXVelocity() - velocity);
		}
		
	}
	
	@SuppressWarnings("incomplete-switch")
	public void onClickDown(Direction direction) {
		if (isAlive) {
			switch (direction) {
			case LEFT:
				acceleration = -30;
				rotationVel = -5;
				this.direction = Direction.LEFT;
				break;
			case RIGHT:
				acceleration = 30;
				rotationVel = 5;
				this.direction = Direction.RIGHT;
				break;
			}
		}
	}

	@SuppressWarnings("incomplete-switch")
	public void onClickUp() {
		if (isAlive) {
			switch (direction) {
			case LEFT:
				acceleration = 30;
				rotationVel = 5;
				break;
			case RIGHT:
				acceleration = -30;
				rotationVel = 5;
				break;
			}
		}
	}
	
	public void stop() {
		if (isAlive) {
			acceleration = 0;
			velocity = 0;
			rotation = 0;
			rotationVel = 0;
			scroller.getGrass1().resetVelocity();
			scroller.getGrass2().resetVelocity();
			scroller.getLane11().resetVelocity();
			scroller.getLane12().resetVelocity();
			scroller.getLane21().resetVelocity();
			scroller.getLane22().resetVelocity();
			scroller.getLane31().resetVelocity();
			scroller.getLane32().resetVelocity();
			scroller.getLane41().resetVelocity();
			scroller.getLane42().resetVelocity();
			scroller.getLane51().resetVelocity();
			scroller.getLane52().resetVelocity();
			scroller.getLane61().resetVelocity();
			scroller.getLane62().resetVelocity();
			scroller.getL1v1().resetVelocity();
			scroller.getL1v2().resetVelocity();
			scroller.getL1v3().resetVelocity();
			scroller.getL2v1().resetVelocity();
			scroller.getL2v2().resetVelocity();
			scroller.getL2v3().resetVelocity();
			scroller.getL3v1().resetVelocity();
			scroller.getL3v2().resetVelocity();
			scroller.getL3v3().resetVelocity();
			scroller.getL4v1().resetVelocity();
			scroller.getL4v2().resetVelocity();
			scroller.getL4v3().resetVelocity();
			scroller.getL5v1().resetVelocity();
			scroller.getL5v2().resetVelocity();
			scroller.getL5v3().resetVelocity();
			scroller.getL6v1().resetVelocity();
			scroller.getL6v2().resetVelocity();
			scroller.getL6v3().resetVelocity();
		}
	}

	public void die() {
		isAlive = false;
		isRunning = false;
		velocity = 0;
		acceleration = 0;
	}
	
	public boolean isAlive() {
		return isAlive;
	}

	public enum Direction {
		
		LEFT, RIGHT, STILL
		
	}
	
	public boolean isMovingLeft() {
		return direction == Direction.LEFT;
	}

	public boolean isMovingRight() {
		return direction == Direction.RIGHT;
	}

	public void jump() {
		if (isAlive) {
			scroller.getGrass1().jump();
			scroller.getGrass2().jump();
			scroller.getLane11().jump();
			scroller.getLane12().jump();
			scroller.getLane21().jump();
			scroller.getLane22().jump();
			scroller.getLane31().jump();
			scroller.getLane32().jump();
			scroller.getLane41().jump();
			scroller.getLane42().jump();
			scroller.getLane51().jump();
			scroller.getLane52().jump();
			scroller.getLane61().jump();
			scroller.getLane62().jump();
			scroller.getL1v1().jump();
			scroller.getL1v2().jump();
			scroller.getL1v3().jump();
			scroller.getL2v1().jump();
			scroller.getL2v2().jump();
			scroller.getL2v3().jump();
			scroller.getL3v1().jump();
			scroller.getL3v2().jump();
			scroller.getL3v3().jump();
			scroller.getL4v1().jump();
			scroller.getL4v2().jump();
			scroller.getL4v3().jump();
			scroller.getL5v1().jump();
			scroller.getL5v2().jump();
			scroller.getL5v3().jump();
			scroller.getL6v1().jump();
			scroller.getL6v2().jump();
			scroller.getL6v3().jump();
		}
	}
	
	public void onRestart(float position, int width, int height, ScrollHandler scroller) {
		this.position = position;
		this.width = width;
		this.height = height;
		
		this.velocity = 0;
		this.acceleration = 0;
		
		this.rotationVel = 0;
		
		this.scroller = scroller;
		this.hitBox = new Rectangle();
		
		isAlive = true;
		Gdx.app.log("Caribou", "reconstructed");
	}

	public Rectangle getHitBox() {
		return hitBox;
	}

	public boolean isJumping() {
		return scroller.getLane11().isJumping();
	}
	
	public float getPosition() {
		return position;
	}
	
	public float getRotation() {
		return rotation;
	}

	public boolean isRunning() {
		return isRunning;
	}

	public void setRunning(boolean isRunning) {
		this.isRunning = isRunning;
	}

}
