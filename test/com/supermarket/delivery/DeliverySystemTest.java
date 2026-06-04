package com.supermarket.delivery;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.supermarket.model.*;

import static org.junit.jupiter.api.Assertions.*;

public class DeliverySystemTest {

    private DeliverySystem deliverySystem;
    private Cart lightCart;
    private Cart heavyCart;
    private Customer customer;
    
    @BeforeEach
    public void setUp() {
        deliverySystem = new DeliverySystem(2.0);
        
        Category general = new Category("General");
        
        Item feather = new Item("Feather", general, 10.0, 0.5);
        Item anvil = new Item("Anvil", general, 50.0, 26.0);
        
        lightCart = new Cart();
        lightCart.addItem(feather, 2);
        
        heavyCart = new Cart();
        heavyCart.addItem(anvil, 2);
        
        customer = new Customer("Alice", "Smith");
    }

    @Test
    public void testDeliveryFeesNormalPlan() {
        customer.setPlan(new NormalPlan());
        double distance = 10.0; 

        double fees = deliverySystem.computeDeliveryFees(lightCart, customer, distance);

        assertEquals(20.0, fees, 0.001, "Le tarif plein pour un client Normal devrait être de 20.0€.");
    }

    @Test
    public void testDeliveryFeesPrimePlan() {
        customer.setPlan(new PrimePlan());
        double distance = 10.0;

        double fees = deliverySystem.computeDeliveryFees(lightCart, customer, distance);

        assertEquals(10.0, fees, 0.001, "Le client Prime devrait bénéficier de 50% de réduction (10.0€).");
    }

    @Test
    public void testDeliveryFeesPlatinumPlan() {
        customer.setPlan(new PlatinumPlan());
        double distance = 25.0; 

        double fees = deliverySystem.computeDeliveryFees(lightCart, customer, distance);

        assertEquals(0.0, fees, 0.001, "La livraison doit être totalement gratuite pour un client Platinum.");
    }

    @Test
    public void testDeliveryFeesOverweight() {
        customer.setPlan(new NormalPlan());
        double distance = 5.0;

        double fees = deliverySystem.computeDeliveryFees(heavyCart, customer, distance);

        assertEquals(-1.0, fees, 0.001, "Le système doit rejeter la livraison (renvoyer -1.0) si le poids dépasse 50 kg.");
    }

    @Test
    public void testDeliveryFeesInvalidDistance() {
        customer.setPlan(new NormalPlan());
        
        assertEquals(0.0, deliverySystem.computeDeliveryFees(lightCart, customer, -5.0), 0.001);
        assertEquals(0.0, deliverySystem.computeDeliveryFees(null, customer, 10.0), 0.001);
        assertEquals(0.0, deliverySystem.computeDeliveryFees(lightCart, null, 10.0), 0.001);
    }
}