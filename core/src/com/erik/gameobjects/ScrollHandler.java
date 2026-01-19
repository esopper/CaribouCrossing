package com.erik.gameobjects;

import java.util.Random;

import com.badlogic.gdx.Gdx;
import com.erik.cchelpers.CCConfig;
import com.erik.cchelpers.GoogleServicesInterface;
import com.erik.cchelpers.VehicleTracker;
import com.erik.gameobjects.Vehicle.VehicleType;
import com.erik.gameworld.GameWorld;

public class ScrollHandler {

	private Lane lane11, lane12, lane21, lane22, lane31, lane32, lane41, lane42, lane51, lane52, lane61, lane62;
	private Grass grass1, grass2;
	private Vehicle l1v1, l1v2, l1v3, l2v1, l2v2, l2v3, l3v1, l3v2, l3v3, l4v1, l4v2, l4v3, l5v1, l5v2, l5v3, l6v1, l6v2, l6v3;
	
	private GameWorld gameWorld;
	
	public static final int VEHICLE_GAP = CCConfig.VEHICLE_GAP;
	
	private VehicleType collidedWith;
	
	private Random r;
	
	private VehicleTracker tracker;
	
	private GoogleServicesInterface gps;
	
	public VehicleTracker getTracker() {
		return tracker;
	}

	public ScrollHandler(GameWorld world, GoogleServicesInterface gps) {
		r = new Random();
		
		grass1 = new Grass(0, 210);
		grass2 = new Grass(CCConfig.STRIP_WIDTH, 210);
		
		lane11 = new Lane(0, 150);
		lane12 = new Lane(CCConfig.STRIP_WIDTH, 150);
		lane21 = new Lane(0, 90);
		lane22 = new Lane(CCConfig.STRIP_WIDTH, 90);
		lane31 = new Lane(0, 30);
		lane32 = new Lane(CCConfig.STRIP_WIDTH, 30);
		lane41 = new Lane(0, -30);
		lane42 = new Lane(CCConfig.STRIP_WIDTH, -30);
		lane51 = new Lane(0, -90);
		lane52 = new Lane(CCConfig.STRIP_WIDTH, -90);
		lane61 = new Lane(0, -150);
		lane62 = new Lane(CCConfig.STRIP_WIDTH, -150);
		
		// The constants for height and width are problematic
		l1v1 = new Vehicle(-VEHICLE_GAP + r.nextInt(360), 150, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l1v2 = new Vehicle(l1v1.getX() + VEHICLE_GAP, 150, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l1v2.setType(l1v1);
		l1v2.setVelocity(l1v1.getVelocity());
		l1v2.setOriginalVelocity(l1v1.getOriginalVelocity());
		l1v3 = new Vehicle(l1v2.getX() + VEHICLE_GAP, 150, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l1v3.setType(l1v1);
		l1v3.setVelocity(l1v1.getVelocity());
		l1v3.setOriginalVelocity(l1v1.getOriginalVelocity());
		l2v1 = new Vehicle(-VEHICLE_GAP + r.nextInt(360), 90, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l2v2 = new Vehicle(l2v1.getX() + VEHICLE_GAP, 90, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l2v2.setType(l2v1);
		l2v2.setVelocity(l2v1.getVelocity());
		l2v2.setOriginalVelocity(l2v1.getOriginalVelocity());
		l2v3 = new Vehicle(l2v2.getX() + VEHICLE_GAP, 90, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l2v3.setType(l2v1);
		l2v3.setVelocity(l2v1.getVelocity());
		l2v3.setOriginalVelocity(l2v1.getOriginalVelocity());
		l3v1 = new Vehicle(-VEHICLE_GAP + r.nextInt(360), 30, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l3v2 = new Vehicle(l3v1.getX() + VEHICLE_GAP, 30, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l3v2.setType(l3v1);
		l3v2.setVelocity(l3v1.getVelocity());
		l3v2.setOriginalVelocity(l3v1.getOriginalVelocity());
		l3v3 = new Vehicle(l3v2.getX() + VEHICLE_GAP, 30, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l3v3.setType(l3v1);
		l3v3.setVelocity(l3v1.getVelocity());
		l3v3.setOriginalVelocity(l3v1.getOriginalVelocity());
		l4v1 = new Vehicle(-VEHICLE_GAP + r.nextInt(360), -30, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l4v2 = new Vehicle(l4v1.getX() + VEHICLE_GAP, -30, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l4v2.setType(l4v1);
		l4v2.setVelocity(l4v1.getVelocity());
		l4v2.setOriginalVelocity(l4v1.getOriginalVelocity());
		l4v3 = new Vehicle(l4v2.getX() + VEHICLE_GAP, -30, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l4v3.setType(l4v1);
		l4v3.setVelocity(l4v1.getVelocity());
		l4v3.setOriginalVelocity(l4v1.getOriginalVelocity());
		l5v1 = new Vehicle(-VEHICLE_GAP + r.nextInt(360), -90, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l5v2 = new Vehicle(l5v1.getX() + VEHICLE_GAP, -90, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l5v2.setType(l5v1);
		l5v2.setVelocity(l5v1.getVelocity());
		l5v2.setOriginalVelocity(l5v1.getOriginalVelocity());
		l5v3 = new Vehicle(l5v2.getX() + VEHICLE_GAP, -90, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l5v3.setType(l5v1);
		l5v3.setVelocity(l5v1.getVelocity());
		l5v3.setOriginalVelocity(l5v1.getOriginalVelocity());
		l6v1 = new Vehicle(-VEHICLE_GAP + r.nextInt(360), -150, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l6v2 = new Vehicle(l6v1.getX() + VEHICLE_GAP, -150, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l6v2.setType(l6v1);
		l6v2.setVelocity(l6v1.getVelocity());
		l6v2.setOriginalVelocity(l6v1.getOriginalVelocity());
		l6v3 = new Vehicle(l6v2.getX() + VEHICLE_GAP, -150, CCConfig.VEHICLE_BASE_WIDTH, CCConfig.VEHICLE_BASE_HEIGHT, 0);
		l6v3.setType(l6v1);
		l6v3.setVelocity(l6v1.getVelocity());
		l6v3.setOriginalVelocity(l6v1.getOriginalVelocity());
		
		this.gameWorld = world;
		
		collidedWith = VehicleType.NONE;
		
		this.gps = gps;
		
		tracker = new VehicleTracker();
	}
	
	public void updateReady(float delta) {
		grass1.setVelocityY(1);
		grass2.setVelocityY(1);
		
		lane11.setVelocityY(1);
		lane12.setVelocityY(1);
		lane21.setVelocityY(1);
		lane22.setVelocityY(1);
		lane31.setVelocityY(1);
		lane32.setVelocityY(1);
		lane41.setVelocityY(1);
		lane42.setVelocityY(1);
		lane51.setVelocityY(1);
		lane52.setVelocityY(1);
		lane61.setVelocityY(1);
		lane62.setVelocityY(1);
		
		l1v1.setVelocityY(1);
		l1v2.setVelocityY(1);
		l1v3.setVelocityY(1);
		l2v1.setVelocityY(1);
		l2v2.setVelocityY(1);
		l2v3.setVelocityY(1);
		l3v1.setVelocityY(1);
		l3v2.setVelocityY(1);
		l3v3.setVelocityY(1);
		l4v1.setVelocityY(1);
		l4v2.setVelocityY(1);
		l4v3.setVelocityY(1);
		l5v1.setVelocityY(1);
		l5v2.setVelocityY(1);
		l5v3.setVelocityY(1);
		l6v1.setVelocityY(1);
		l6v2.setVelocityY(1);
		l6v3.setVelocityY(1);
		
		update(delta);
	}
	
	public void update(float delta) {
		grass1.update(delta);
		grass2.update(delta);
		
		lane11.update(delta);
		lane12.update(delta);
		lane21.update(delta);
		lane22.update(delta);
		lane31.update(delta);
		lane32.update(delta);
		lane41.update(delta);
		lane42.update(delta);
		lane51.update(delta);
		lane52.update(delta);
		lane61.update(delta);
		lane62.update(delta);
		
		l1v1.update(delta);
		l1v2.update(delta);
		l1v3.update(delta);
		l2v1.update(delta);
		l2v2.update(delta);
		l2v3.update(delta);
		l3v1.update(delta);
		l3v2.update(delta);
		l3v3.update(delta);
		l4v1.update(delta);
		l4v2.update(delta);
		l4v3.update(delta);
		l5v1.update(delta);
		l5v2.update(delta);
		l5v3.update(delta);
		l6v1.update(delta);
		l6v2.update(delta);
		l6v3.update(delta);
		
		// grass following logic (horizontal only)
		grassResetLogic(grass1, grass2);
		
		// lane following logic (horizontal and vertical)
		laneResetLogic(lane11, lane12, lane61);
		laneResetLogic(lane21, lane22, lane11);
		laneResetLogic(lane31, lane32, lane21);
		laneResetLogic(lane41, lane42, lane31);
		laneResetLogic(lane51, lane52, lane41);
		laneResetLogic(lane61, lane62, lane51);
		
		// vehicle following logic (horizontal and vertical)
		vehicleResetLogic(l1v1, l1v2, l1v3, l6v1);
		vehicleResetLogic(l2v1, l2v2, l2v3, l1v1);
		vehicleResetLogic(l3v1, l3v2, l3v3, l2v1);
		vehicleResetLogic(l4v1, l4v2, l4v3, l3v1);
		vehicleResetLogic(l5v1, l5v2, l5v3, l4v1);
		vehicleResetLogic(l6v1, l6v2, l6v3, l5v1);
	}
	
	private void vehicleResetLogic(Vehicle v1, Vehicle v2, Vehicle v3, Vehicle v4) {
		if(v1.isScrolledLeft()) {
			v1.reset(v3.getX() + VEHICLE_GAP, v3.getY());
		}
		else if(v1.isScrolledRight()) {
			v1.reset(v2.getX() - VEHICLE_GAP, v2.getY());

		}
		
		if(v2.isScrolledLeft()) {
			v2.reset(v1.getX() + VEHICLE_GAP, v1.getY());
		}
		else if(v2.isScrolledRight()) {
			v2.reset(v3.getX() - VEHICLE_GAP, v3.getY());

		}
		
		if(v3.isScrolledLeft()) {
			v3.reset(v2.getX() + VEHICLE_GAP, v2.getY());

		}
		else if(v3.isScrolledRight()) {
			v3.reset(v1.getX() - VEHICLE_GAP, v1.getY());

		}
		
		if(v1.isScrolledDown()) {
			if(gameWorld.isRunning()) {
				tracker.add(v1.getType());
				
				if(tracker.checkSpeedy()) {
					gps.submitAchievement("speedy");
					Gdx.app.log("Achievement", "Speedy Unlocked");
				}	
				if(tracker.checkRainbow()) {
					gps.submitAchievement("rainbow");
					Gdx.app.log("Achievement", "Rainbow Unlocked");
				}
			}
			
			v1.resetVert(-VEHICLE_GAP + 50, CCConfig.LANE_VERTICAL_RESET_Y);
			v2.setType(v1);
			v2.setVelocity(v1.getVelocity());
			v2.setOriginalVelocity(v1.getOriginalVelocity());
			v2.reset(50, CCConfig.LANE_VERTICAL_RESET_Y);
			v3.setType(v1);
			v3.setVelocity(v1.getVelocity());
			v3.setOriginalVelocity(v1.getOriginalVelocity());
			v3.reset(50, CCConfig.LANE_VERTICAL_RESET_Y);
			
		}
		
	}
	
	private void grassResetLogic(Grass g1, Grass g2) {
		if(g1.isScrolledLeft()) {
			g1.reset(g2.getX() + CCConfig.STRIP_WIDTH, g2.getY());
		}
		else if(g1.isScrolledRight()) {
			g1.reset(g2.getX() - CCConfig.STRIP_WIDTH, g2.getY());
		}
		
		if(g2.isScrolledLeft()) {
			g2.reset(g1.getX() + CCConfig.STRIP_WIDTH, g1.getY());
		}
		else if(g2.isScrolledRight()) {
			g2.reset(g1.getX() - CCConfig.STRIP_WIDTH, g1.getY());
		}
	}
	
	private void laneResetLogic(Lane l1, Lane l2, Lane l3) {
		if(l1.isScrolledLeft()) {
			l1.reset(l2.getX() + CCConfig.STRIP_WIDTH, l2.getY());
		}
		else if(l1.isScrolledRight()) {
			l1.reset(l2.getX() - CCConfig.STRIP_WIDTH, l2.getY());
		}
		
		if(l2.isScrolledLeft()) {
			l2.reset(l1.getX() + CCConfig.STRIP_WIDTH, l1.getY());
		}
		else if(l2.isScrolledRight()) {
			l2.reset(l1.getX() - CCConfig.STRIP_WIDTH, l1.getY());
		}
		
		if(l1.isScrolledDown()) {
			l1.resetVert(l1.getX(), CCConfig.LANE_VERTICAL_RESET_Y);
			l2.resetVert(l2.getX(), CCConfig.LANE_VERTICAL_RESET_Y);
		}
	}
	
	public void stop() {
		grass1.stop();
		grass2.stop();
		
		lane11.stop();
		lane12.stop();
		lane21.stop();
		lane22.stop();
		lane31.stop();
		lane32.stop();
		lane41.stop();
		lane42.stop();
		lane51.stop();
		lane52.stop();
		lane61.stop();
		lane62.stop();
		
		l1v1.stop();
		l1v2.stop();
		l1v3.stop();
		l2v1.stop();
		l2v2.stop();
		l2v3.stop();
		l3v1.stop();
		l3v2.stop();
		l3v3.stop();
		l4v1.stop();
		l4v2.stop();
		l4v3.stop();
		l5v1.stop();
		l5v2.stop();
		l5v3.stop();
		l6v1.stop();
		l6v2.stop();
		l6v3.stop();
	}
	
	public void softScore(Caribou caribou) {
		scoreChecker(caribou, lane11, lane12);
		scoreChecker(caribou, lane21, lane22);
		scoreChecker(caribou, lane31, lane32);
		scoreChecker(caribou, lane41, lane42);
		scoreChecker(caribou, lane51, lane52);
		scoreChecker(caribou, lane61, lane62);
	}
	
	public boolean collides(Caribou caribou) {
		scoreChecker(caribou, lane11, lane12);
		scoreChecker(caribou, lane21, lane22);
		scoreChecker(caribou, lane31, lane32);
		scoreChecker(caribou, lane41, lane42);
		scoreChecker(caribou, lane51, lane52);
		scoreChecker(caribou, lane61, lane62);
		
		if (l1v1.collides(caribou) || l1v2.collides(caribou) || l1v3.collides(caribou)) {
			collidedWith = l1v1.getType();
			return true;
		}
		else if (l2v1.collides(caribou) || l2v2.collides(caribou) || l2v3.collides(caribou)) {
			collidedWith = l2v1.getType();
			return true;
		}
		else if (l3v1.collides(caribou) || l3v2.collides(caribou) || l3v3.collides(caribou)) {
			collidedWith = l3v1.getType();
			return true;
		}
		else if (l4v1.collides(caribou) || l4v2.collides(caribou) || l4v3.collides(caribou)) {
			collidedWith = l4v1.getType();
			return true;
		}
		else if (l5v1.collides(caribou) || l5v2.collides(caribou) || l5v3.collides(caribou)) {
			collidedWith = l5v1.getType();
			return true;
		}
		else if (l6v1.collides(caribou) || l6v2.collides(caribou) || l6v3.collides(caribou)) {
			collidedWith = l6v1.getType();
			return true;
		}
		
		return false;
	}
	
	public VehicleType collidedWith() {
		return collidedWith;
	}
	
	public void scoreChecker(Caribou caribou, Lane lane1, Lane lane2) {
		 if (!lane1.isScored()
	                && lane1.getY() + (lane1.getHeight() / 2) > 230) {
	            addScore(1);
	            lane1.setScored(true);
	            lane2.setScored(true);
		 }
	}
	
	public void onRestart(GameWorld world) {
		grass1.onRestart(0, 210, 500, 60, 0);
		grass2.onRestart(500, 210, 500, 60, 0);
		
		lane11.onRestart(0, 150, 500, 60, 0);
		lane12.onRestart(500, 150, 500, 60, 0);
		lane21.onRestart(0, 90, 500, 60, 0);
		lane22.onRestart(500, 90, 500, 60, 0);
		lane31.onRestart(0, 30, 500, 60, 0);
		lane32.onRestart(500, 30, 500, 60, 0);
		lane41.onRestart(0, -30, 500, 60, 0);
		lane42.onRestart(500, -30, 500, 60, 0);
		lane51.onRestart(0, -90, 500, 60, 0);
		lane52.onRestart(500, -90, 500, 60, 0);
		lane61.onRestart(0, -150, 500, 60, 0);
		lane62.onRestart(500, -150, 500, 60, 0);
		
		l1v1.onRestart(-VEHICLE_GAP + r.nextInt(360), 150, 88, 25, 0);
		l1v2.onRestart(l1v1.getX() + VEHICLE_GAP, 150, 88, 25, 0);
		l1v2.setType(l1v1);
		l1v2.setVelocity(l1v1.getVelocity());
		l1v2.setOriginalVelocity(l1v1.getOriginalVelocity());
		l1v3.onRestart(l1v2.getX() + VEHICLE_GAP, 150, 88, 25, 0);
		l1v3.setType(l1v1);
		l1v3.setVelocity(l1v1.getVelocity());
		l1v3.setOriginalVelocity(l1v1.getOriginalVelocity());
		l2v1.onRestart(-VEHICLE_GAP + r.nextInt(360), 90, 88, 25, 0);
		l2v2.onRestart(l2v1.getX() + VEHICLE_GAP, 90, 88, 25, 0);
		l2v2.setType(l2v1);
		l2v2.setVelocity(l2v1.getVelocity());
		l2v2.setOriginalVelocity(l2v1.getOriginalVelocity());
		l2v3.onRestart(l2v2.getX() + VEHICLE_GAP, 90, 88, 25, 0);
		l2v3.setType(l2v1);
		l2v3.setVelocity(l2v1.getVelocity());
		l2v3.setOriginalVelocity(l2v1.getOriginalVelocity());
		l3v1.onRestart(-VEHICLE_GAP + r.nextInt(360), 30, 88, 25, 0);
		l3v2.onRestart(l3v1.getX() + VEHICLE_GAP, 30, 88, 25, 0);
		l3v2.setType(l3v1);
		l3v2.setVelocity(l3v1.getVelocity());
		l3v2.setOriginalVelocity(l3v1.getOriginalVelocity());
		l3v3.onRestart(l3v2.getX() + VEHICLE_GAP, 30, 88, 25, 0);
		l3v3.setType(l3v1);
		l3v3.setVelocity(l3v1.getVelocity());
		l3v3.setOriginalVelocity(l3v1.getOriginalVelocity());
		l4v1.onRestart(-VEHICLE_GAP + r.nextInt(360), -30, 88, 25, 0);
		l4v2.onRestart(l4v1.getX() + VEHICLE_GAP, -30, 88, 25, 0);
		l4v2.setType(l4v1);
		l4v2.setVelocity(l4v1.getVelocity());
		l4v2.setOriginalVelocity(l4v1.getOriginalVelocity());
		l4v3.onRestart(l4v2.getX() + VEHICLE_GAP, -30, 88, 25, 0);
		l4v3.setType(l4v1);
		l4v3.setVelocity(l4v1.getVelocity());
		l4v3.setOriginalVelocity(l4v1.getOriginalVelocity());
		l5v1.onRestart(-VEHICLE_GAP + r.nextInt(360), -90, 88, 25, 0);
		l5v2.onRestart(l5v1.getX() + VEHICLE_GAP, -90, 88, 25, 0);
		l5v2.setType(l5v1);
		l5v2.setVelocity(l5v1.getVelocity());
		l5v2.setOriginalVelocity(l5v1.getOriginalVelocity());
		l5v3.onRestart(l5v2.getX() + VEHICLE_GAP, -90, 88, 25, 0);
		l5v3.setType(l5v1);
		l5v3.setVelocity(l5v1.getVelocity());
		l5v3.setOriginalVelocity(l5v1.getOriginalVelocity());
		l6v1.onRestart(-VEHICLE_GAP + r.nextInt(360), -150, 88, 25, 0);
		l6v2.onRestart(l6v1.getX() + VEHICLE_GAP, -150, 88, 25, 0);
		l6v2.setType(l6v1);
		l6v2.setVelocity(l6v1.getVelocity());
		l6v2.setOriginalVelocity(l6v1.getOriginalVelocity());
		l6v3.onRestart(l6v2.getX() + VEHICLE_GAP, -150, 88, 25, 0);
		l6v3.setType(l6v1);
		l6v3.setVelocity(l6v1.getVelocity());
		l6v3.setOriginalVelocity(l6v1.getOriginalVelocity());
		
		this.gameWorld = world;
		
		collidedWith = VehicleType.NONE;
		
		tracker.onRestart();
		
		Gdx.app.log("ScrollHandler", "reconsructed");
	}
	
	public void addScore(int score) {
		gameWorld.addScore(score);
	}

	public Lane getLane11() {
		return lane11;
	}

	public Lane getLane12() {
		return lane12;
	}

	public Lane getLane21() {
		return lane21;
	}

	public Lane getLane22() {
		return lane22;
	}

	public Lane getLane31() {
		return lane31;
	}

	public Lane getLane32() {
		return lane32;
	}

	public Lane getLane41() {
		return lane41;
	}

	public Lane getLane42() {
		return lane42;
	}

	public Lane getLane51() {
		return lane51;
	}

	public Lane getLane52() {
		return lane52;
	}
	

	public Lane getLane61() {
		return lane61;
	}

	public Lane getLane62() {
		return lane62;
	}

	public Vehicle getL6v1() {
		return l6v1;
	}

	public Vehicle getL6v2() {
		return l6v2;
	}

	public Vehicle getL6v3() {
		return l6v3;
	}

	public Grass getGrass1() {
		return grass1;
	}

	public Grass getGrass2() {
		return grass2;
	}

	public Vehicle getL1v1() {
		return l1v1;
	}

	public Vehicle getL1v2() {
		return l1v2;
	}

	public Vehicle getL2v1() {
		return l2v1;
	}

	public Vehicle getL2v2() {
		return l2v2;
	}

	public Vehicle getL3v1() {
		return l3v1;
	}

	public Vehicle getL3v2() {
		return l3v2;
	}

	public Vehicle getL4v1() {
		return l4v1;
	}

	public Vehicle getL4v2() {
		return l4v2;
	}

	public Vehicle getL5v1() {
		return l5v1;
	}

	public Vehicle getL5v2() {
		return l5v2;
	}

	public Vehicle getL1v3() {
		return l1v3;
	}

	public Vehicle getL2v3() {
		return l2v3;
	}

	public Vehicle getL3v3() {
		return l3v3;
	}

	public Vehicle getL4v3() {
		return l4v3;
	}

	public Vehicle getL5v3() {
		return l5v3;
	}

	public static int getVehicleGap() {
		return VEHICLE_GAP;
	}
	
	
}
