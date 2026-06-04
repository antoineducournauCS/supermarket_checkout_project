package com.supermarket.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {

    @Test
    public void testSetPlanChangesCustomerStrategy() {
        // Création d'un client
        Customer customer = new Customer("Jean", "Dupont");
        
        // Vérification initiale : le plan par défaut doit être le NormalPlan
        assertEquals(0.0, customer.getPlan().computeDiscount(100.0), 0.001,
            "Par défaut, le client devrait avoir un NormalPlan qui n'applique aucune réduction.");

        // Le client passe au plan Platinum 
        Plan platinum = new PlatinumPlan();
        customer.setPlan(platinum);

        // On vérifie que le plan a bien changé et applique maintenant la stratégie Platinum
        double expectedDiscount = 30.0; 
        double actualDiscount = customer.getPlan().computeDiscount(100.0);
        
        assertEquals(expectedDiscount, actualDiscount, 0.001,
            "Le plan du client aurait dû être mis à jour vers PlatinumPlan et appliquer 30% de réduction.");
    }
}