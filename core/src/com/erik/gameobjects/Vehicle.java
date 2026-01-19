package com.erik.gameobjects;

import java.util.Random;

import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Rectangle;

public class Vehicle extends Scrollable {
	
	public Vehicle(float x, float y, int width, int height, float scrollSpeed) {
		super(x, y, width, height, scrollSpeed);
		
		r = new Random();
		vehicleTyper(r.nextInt(6));
		
		hitBox = new Rectangle();
		hitBoxSetter(x, y);
	}
	
	private Random r;
	
	private VehicleType type;
	
	private Rectangle hitBox;
	
	public Rectangle getHitBox() {
		return hitBox;
	}

	public void setType(Vehicle v) {
		this.type = v.type;
		this.width = v.width;
		this.height = v.height;
		hitBoxSetter(position.x, position.y);
	}

	public enum VehicleType {
		
		SCOOTER, SPORTSBIKE, SPORTSCAR, SEMI, BUS, SEDAN, NONE
		
	}
	
	
	public void resetVert(float newX, float newY) {
		reset(newX, newY);
		
		vehicleTyper(r.nextInt(6));
	}
	
	public boolean collides(Caribou caribou) {
		if (position.y > 210 - 44)
		{
			return Intersector.overlaps(caribou.getHitBox(), hitBox);
		}
		return false;
	}
	
	public VehicleType getType() {
		return type;
	}
	
	@Override
	public void update(float delta) {
		super.update(delta);
		hitBoxSetter(position.x, position.y);
	}
	
	@Override
	public void onRestart(float x, float y, int width, int height, float scrollSpeed) {
		super.onRestart(x, y, width, height, scrollSpeed);
		vehicleTyper(r.nextInt(6));
		hitBoxSetter(x, y);
	}
	
	private void vehicleTyper(int rand) {
		switch(rand) {
		case 0:
			this.type = VehicleType.BUS;
			this.velocity.x = 2;
			this.width = 127;
			this.height = 47;
			break;
		case 1:
			this.type = VehicleType.SCOOTER;
			this.velocity.x = 1;
			this.width = 58;
			this.height = 37;
			break;
		case 2:
			this.type = VehicleType.SPORTSBIKE;
			this.velocity.x = 5;
			this.width = 70;
			this.height = 32;
			break;
		case 5:
			type = VehicleType.SEDAN;
			this.velocity.x = 4;
			this.width = 83;
			this.height = 44;
			break;
		case 3:
			this.type = VehicleType.SPORTSCAR;
			this.velocity.x = 6;
			this.width = 88;
			this.height = 47;
			break;
		case 4:
			this.type = VehicleType.SEMI;
			this.velocity.x = 3;
			this.width = 175;
			this.height = 47;
			break;
		}
				
		if (r.nextBoolean()) {
			velocity.x *= -1;
		}
		
		originalVelocity = velocity.cpy();
	}
	
	@SuppressWarnings("incomplete-switch")
	public void vehicleTyper(VehicleType type) {
		switch(type) {
		case BUS:
			this.type = VehicleType.BUS;
			this.velocity.x = 2;
			this.width = 127;
			this.height = 47;
			break;
		case SCOOTER:
			this.type = VehicleType.SCOOTER;
			this.velocity.x = 1;
			this.width = 58;
			this.height = 37;
			break;
		case SPORTSBIKE:
			this.type = VehicleType.SPORTSBIKE;
			this.velocity.x = 5;
			this.width = 70;
			this.height = 32;
			break;
		case SEDAN:
			type = VehicleType.SEDAN;
			this.velocity.x = 4;
			this.width = 83;
			this.height = 44;
			break;
		case SPORTSCAR:
			this.type = VehicleType.SPORTSCAR;
			this.velocity.x = 6;
			this.width = 88;
			this.height = 47;
			break;
		case SEMI:
			this.type = VehicleType.SEMI;
			this.velocity.x = 3;
			this.width = 175;
			this.height = 47;
			break;
		}
				
		if (r.nextBoolean()) {
			velocity.x *= -1;
		}
		
		originalVelocity = velocity.cpy();
	}
	
	// Need to scale height, width, and offsets!!!
	@SuppressWarnings("incomplete-switch")
	private void hitBoxSetter(float xPos, float yPos) {
		switch(type) {
		case BUS:
			hitBox.set(xPos + 1, yPos + 12, 124, 42);
			break;
		case SPORTSCAR:
			hitBox.set(xPos + 5, yPos + 15, 76, 37);
			break;
		case SEMI:
			hitBox.set(xPos + 5, yPos + 11, 163, 44);
			break;
		case SPORTSBIKE:
			hitBox.set(xPos + 7, yPos + 24, 55, 15);
			break;
		case SCOOTER:
			hitBox.set(xPos + 4, yPos + 24, 49, 20);
			break;
		case SEDAN:
			hitBox.set(xPos + 6, yPos + 15, 72, 36);
			break;
		}
	}

	public boolean isType(VehicleType type) {
		if (type == null)
			return false;
		return type == this.type;
	}
	
	
	public void setType(VehicleType sportscar) {
		vehicleTyper(sportscar);
	}
}
