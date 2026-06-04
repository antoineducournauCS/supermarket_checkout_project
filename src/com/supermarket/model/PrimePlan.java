package com.supermarket.model;

public class PrimePlan implements Plan{
	public double computeDiscount(double rawTotal) {
		if(rawTotal >= 50) {
			return rawTotal*0.2;
		}else {
			return 0.0;
		}
	}
	
	public double getDeliveryFactor() {return 0.5;}
}
