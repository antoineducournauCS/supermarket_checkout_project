package com.supermarket.model;

public interface Plan {
	public double computeDiscount(double rawTotal);
	public double getDeliveryFactor();
}
