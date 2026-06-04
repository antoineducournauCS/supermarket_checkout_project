package com.supermarket.inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.supermarket.model.Category;
import com.supermarket.model.Item;

import static org.junit.jupiter.api.Assertions.*;

public class StockObserverTest {

    private Inventory inventory;
    private Item meatItem;
    private Item nonPerishableItem;
    private MockStockObserver spyObserver;

    @BeforeEach
    public void setUp() {
        inventory = new Inventory();
        
        Category meatCategory = new Category("Meat");
        Category fruitCategory = new Category("Fruits");

        meatItem = new Item("Steak", meatCategory, 5.0, 0.4);
        nonPerishableItem = new Item("Apple", fruitCategory, 1.0, 0.2);

        inventory.addItemInventory(meatItem, 10);
        inventory.addItemInventory(nonPerishableItem, 10);

        spyObserver = new MockStockObserver();
        
        inventory.addObserver(spyObserver);
        
        inventory.setLowStockThreshold(5);
    }

    @Test
    public void testNotificationAboveThreshold() {
        // On décrémente pas suffisemment pour déclencher l'alerte
        inventory.decrementStock(meatItem, 3);

        assertFalse(spyObserver.isNotificationReceived(), 
            "Aucune notification ne devrait être envoyée.");
    }

    @Test
    public void testNotificationBelowThreshold() {
        // On décrémente sous la limite
        inventory.decrementStock(meatItem, 6);

        assertTrue(spyObserver.isNotificationReceived(), 
            "L'observateur aurait dû recevoir une notification car le stock est inférieur au seuil.");
        
        assertEquals(meatItem, spyObserver.getLastNotifiedItem(), 
            "La notification doit concerner le bon article.");
        
        assertEquals(4, spyObserver.getLastNotifiedStock(), 
            "La notification doit transmettre le niveau de stock actuel exact.");
    }

    @Test
    public void testNotificationNonPerishable() {
        // On décrémente sous la limite pour des produits non périssables
        inventory.decrementStock(nonPerishableItem, 8);

        assertFalse(spyObserver.isNotificationReceived(), 
            "Le système ne doit pas notifier le manager pour les produits non périssables, même si le stock est bas.");
    }

    @Test
    public void testNoNotificationAfterUnsubscribes() {
        // Le client/manager se désabonne des alertes
        inventory.removeObserver(spyObserver);

        inventory.decrementStock(meatItem, 10);

        assertFalse(spyObserver.isNotificationReceived(), 
            "Un observateur désabonné ne doit plus recevoir aucune alerte de stock.");
    }

    // Classe pour le test respectant l'interface StockObserver
    private static class MockStockObserver implements StockObserver {
        private boolean notificationReceived = false;
        private Item lastNotifiedItem = null;
        private int lastNotifiedStock = -1;

        @Override
        public void onLowStock(Item item, int currentStock) {
            this.notificationReceived = true;
            this.lastNotifiedItem = item;
            this.lastNotifiedStock = currentStock;
        }

        public boolean isNotificationReceived() {
            return notificationReceived;
        }

        public Item getLastNotifiedItem() {
            return lastNotifiedItem;
        }

        public int getLastNotifiedStock() {
            return lastNotifiedStock;
        }
    }
}