package com.supermarket.delivery;

import com.supermarket.model.Cart;
import com.supermarket.model.Customer;
import com.supermarket.model.PrimePlan;
import com.supermarket.model.PlatinumPlan;

public class DeliverySystem {

    private static final double MAX_WEIGHT_KG = 50.0;
    
    private final double pricePerKilometer;

    public DeliverySystem(double pricePerKilometer) {
        this.pricePerKilometer = pricePerKilometer;
    }

    public double computeDeliveryFees(Cart cart, Customer customer, double distanceInKm) {
        if (cart == null || customer == null || distanceInKm <= 0) {
            return 0.0;
        }

        double totalWeight = cart.getTotalWeight();
        if (totalWeight > MAX_WEIGHT_KG) {
            System.out.println("Livraison impossible : Le poids total du panier (" 
                + totalWeight + " kg) dépasse la limite autorisée de " + MAX_WEIGHT_KG + " kg.");
            return -1.0; 
        }

        double baseDeliveryPrice = distanceInKm * this.pricePerKilometer;
        double deliveryFactor = customer.getPlan().getDeliveryFactor();

        double finalDeliveryFees = baseDeliveryPrice * deliveryFactor;

        return finalDeliveryFees;
    }
}