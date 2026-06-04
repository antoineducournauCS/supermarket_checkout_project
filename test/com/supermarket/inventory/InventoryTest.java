package com.supermarket.inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.supermarket.model.Category;
import com.supermarket.model.Item;

import static org.junit.jupiter.api.Assertions.*;

public class InventoryTest {

    private Inventory inventory;
    private Item apple;
    private Item milk;

    @BeforeEach
    public void setUp() {
        // Initialisation de l'inventaire
        inventory = new Inventory();
        Category fruits = new Category("Fruits");
        Category dairy = new Category("Dairy");

        apple = new Item("Apple", fruits, 1.5, 0.2);
        milk = new Item("Milk", dairy, 1.2, 1.0);
    }

    // Test pour addItemInventory()

    @Test
    public void testAddItemInventorySuccessfully() {
        inventory.addItemInventory(apple, 50);

        assertTrue(inventory.getStock().containsKey(apple), "L'article devrait être présent dans le catalogue.");
        assertEquals(50, inventory.getStock().get(apple), "Le stock initial devrait être de 50.");
    }

    @Test
    public void testAddItemInventoryDuplicatePrevented() {
        inventory.addItemInventory(apple, 50);
        
        // Tentative d'ajouter une seconde fois le même article (doublon)
        inventory.addItemInventory(apple, 100);

        assertEquals(50, inventory.getStock().get(apple), "Le stock ne devrait pas être écrasé si l'article existe déjà.");
    }

    @Test
    public void testAddItemInventoryNegativeStockPrevented() {
        // Tentative d'ajout avec un stock négatif
        inventory.addItemInventory(apple, -10);

        assertFalse(inventory.getStock().containsKey(apple), "Un article avec un stock négatif ne doit pas être inséré.");
    }

    // Test pour restock()

    @Test
    public void testRestockSuccessfully() {
        inventory.addItemInventory(milk, 20); 

        // On réapprovisionne avec 15 unités de lait supplémentaires
        inventory.restock(milk, 15);

        assertEquals(35, inventory.getStock().get(milk), "Le stock de lait après restock devrait être de 35.");
    }

    @Test
    public void testRestockUnknownItemPrevented() {
        // On essaie de restocker un article qui n'est pas dans l'inventaire
        inventory.restock(apple, 10);

        assertFalse(inventory.getStock().containsKey(apple), "On ne peut pas restocker un article inconnu du catalogue.");
    }

    @Test
    public void testRestockNegativeOrZeroQuantityPrevented() {
        inventory.addItemInventory(milk, 20);

        // Tentative de restock avec une quantité négative ou nulle
        inventory.restock(milk, -5);
        inventory.restock(milk, 0);

        assertEquals(20, inventory.getStock().get(milk), "Le stock ne doit pas changer en cas de restock invalide.");
    }
}