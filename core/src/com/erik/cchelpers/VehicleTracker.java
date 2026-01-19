package com.erik.cchelpers;

import com.badlogic.gdx.Gdx;
import com.erik.gameobjects.Vehicle.VehicleType;

public class VehicleTracker {
	
	private VehicleType[] vehicleQueue;
	
	private int currentIndex = 0;
	
	public VehicleTracker() {
		vehicleQueue = new VehicleType[6];
		for (int i = 0; i < 6; i++) {
			add(VehicleType.NONE);
		}
	}
	
	public void add(VehicleType v) {
		vehicleQueue[currentIndex] = v;
		Gdx.app.log("tracker", "added to index " + currentIndex);
		currentIndex++;
		currentIndex %= 6;
	}
	
	public boolean checkSpeedy() {
		if(get(1) == VehicleType.SPORTSCAR && 
				get(2) == VehicleType.SPORTSCAR &&
				get(3) == VehicleType.SPORTSCAR) {
			return true;
		}
		
		return false;
	}
	
	public boolean checkRainbow() {
		boolean hasSportscar = false;
		boolean hasSportsbike = false;
		boolean hasSemi = false;
		boolean hasScooter = false;
		boolean hasSedan = false;
		boolean hasBus = false;
		
		for (int i = 0; i < 6; i++) {
			switch(get(i)) {
			case NONE:
				return false;
			case BUS:
				if (hasBus == false) {
					hasBus = true;
				}
				else {
					return false;
				}
				break;
			case SPORTSCAR:
				if (hasSportscar == false) {
					hasSportscar = true;
				}
				else {
					return false;
				}
				break;
			case SEMI:
				if (hasSemi == false) {
					hasSemi = true;
				}
				else {
					return false;
				}
				break;
			case SPORTSBIKE:
				if (hasSportsbike == false) {
					hasSportsbike = true;
				}
				else {
					return false;
				}
				break;
			case SCOOTER:
				if (hasScooter == false) {
					hasScooter = true;
				}
				else {
					return false;
				}
				break;
			case SEDAN:
				if (hasSedan == false) {
					hasSedan = true;
				}
				else {
					return false;
				}
				break;
			}
		}
		
		return true;
	}
	
	public VehicleType get(int offset) {
		int r = (currentIndex - offset);
		if (r < 0)
		{
		    r += 6;
		}
		
		return vehicleQueue[r];
	}
	
	public void onRestart() {
		currentIndex = 0;
		for (int i = 0; i < 6; i++) {
			add(VehicleType.NONE);
		}
	}

}
