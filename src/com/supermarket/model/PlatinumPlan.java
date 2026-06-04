package com.supermarket.model;

public class PlatinumPlan implements Plan{
	public double computeDiscount(double rawTotal) {
		return rawTotal*0.3;
	}
	
	public double getDeliveryFactor() {return 0;}
}
