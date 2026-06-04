package com.supermarket.model;

public class NormalPlan implements Plan{
	public double computeDiscount(double rawTotal) {
		return 0.0;
	}
	public double getDeliveryFactor() {return 1;}
}
 