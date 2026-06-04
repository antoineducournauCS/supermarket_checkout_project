package com.supermarket.pricing;

import com.supermarket.model.Cart;
import com.supermarket.model.CartItem;
import com.supermarket.model.Category;
import com.supermarket.model.Customer;

public class BillCalculator {

    private final PricingPolicy pricingPolicy;

    public BillCalculator(PricingPolicy pricingPolicy) {
        this.pricingPolicy = pricingPolicy;
    }

    public double computeFinalBill(Cart cart, Customer customer) {
        if (cart == null || customer == null) {
            return 0.0;
        }

        // Calcul du total après application des réductions par catégorie
        double totalAfterCategoryDiscounts = 0.0;

        for (CartItem line : cart.getItems()) {
            double unitPrice = line.getItem().getUnitPrice();
            int quantity = line.getQuantity();
            
            Category category = line.getItem().getCategory();
            double categoryDiscountPercent = pricingPolicy.getCategoryDiscount(category);
            
            double discountedUnitPrice = unitPrice * (1.0 - (categoryDiscountPercent / 100.0));
            double lineTotal = discountedUnitPrice * quantity;
            
            totalAfterCategoryDiscounts += lineTotal;
        }

        // Réduction par plan
        double planDiscount = customer.getPlan().computeDiscount(totalAfterCategoryDiscounts);
        double finalBill = totalAfterCategoryDiscounts - planDiscount;

        // Un montant ne peut pas être négatif
        return Math.max(0.0, finalBill);
    }
}