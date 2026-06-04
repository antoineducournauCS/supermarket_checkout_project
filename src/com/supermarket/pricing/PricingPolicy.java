package com.supermarket.pricing;

import java.util.HashMap;
import java.util.Map;

import com.supermarket.model.Category;

public class PricingPolicy {
	private Map<Category, Double> pricingPolicy = new HashMap<>();
	
	public Map<Category, Double> getPricingPolicy(){
		return pricingPolicy;
	}
	
	public void setCategoryDiscount(Category category, double discount) {
		if (category == null) {
            System.out.println("Erreur : Le nom de la catégorie ne peut pas être vide.");
            return;
        }
        if (discount < 0.0 || discount > 100.0) {
            System.out.println("Erreur : Le pourcentage de réduction doit être compris entre 0 et 100.");
            return;
        }
        pricingPolicy.put(category, discount);
	}
	
	public double getCategoryDiscount(Category category) {
        if (category == null) {
            return 0.0;
        }
        return pricingPolicy.getOrDefault(category, 0.0);
    }
}
