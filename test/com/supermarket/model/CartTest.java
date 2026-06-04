package com.supermarket.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CartTest {

    private Cart cart;
    private Item apple;
    private Item milk;

    
    @BeforeEach
    public void setUp() {
        cart = new Cart();
        Category fruits = new Category("Fruits");
        Category dairy = new Category("Dairy");
        
        //On crée quelques articles pour les tests
        apple = new Item("Apple", fruits, 1.5, 0.2);
        milk = new Item("Milk", dairy, 1.2, 1.0);
    }
    
    @Test
    public void testAddItemIncreasesCartSize() {
        Category fruitCategory = new Category("Fruits");
        Item apple = new Item("Apple", fruitCategory, 1.5, 0.2);
        Cart cart = new Cart();

        cart.addItem(apple, 3); 

        assertEquals(1, cart.getItems().size(), "Le panier devrait contenir 1 ligne d'article");
        
        CartItem addedItem = cart.getItems().get(0);
        assertEquals(3, addedItem.getQuantity(), "La quantité de pommes devrait être de 3");
    }
    
    //Tests pour isEmpty() et clear()

    @Test
    public void testCartInitialState() {
        // Un panier tout juste créé doit être vide
        assertTrue(cart.isEmpty(), "Le panier devrait être vide à l'initialisation.");
    }

    @Test
    public void testClearCart() {
        cart.addItem(apple, 2);
        assertFalse(cart.isEmpty());

        // On vide le panier
        cart.clear();
        assertTrue(cart.isEmpty(), "Le panier devrait être vide après un clear().");
    }

    //Test pour removeItem()

    @Test
    public void testRemoveItemSuccessfully() {
        cart.addItem(apple, 5);
        cart.addItem(milk, 2);

        // On supprime l'article 'apple'
        cart.removeItem(apple);

        // Le panier ne devrait plus contenir que le lait
        assertFalse(cart.isEmpty());
        // On vérifie qu'il ne reste que le lait
        assertEquals(2.4, cart.getRawTotal(), 0.001, "Il ne devrait rester que le lait dans le panier.");
    }

    //Test pour updateQuantity()

    @Test
    public void testUpdateQuantitySuccessfully() {
        cart.addItem(apple, 2);
        
        // On modifie la quantité de pommes
        cart.updateQuantity(apple, 5);
        
        // On vérifie qu'il y ait 5 pommes
        assertEquals(7.5, cart.getRawTotal(), 0.001);
    }

    @Test
    public void testUpdateQuantityToZeroRemovesItem() {
        cart.addItem(apple, 2);
        
        // Cas limite : passer la quantité à 0 doit appeler removeItem
        cart.updateQuantity(apple, 0);
        
        assertTrue(cart.isEmpty(), "Passer la quantité à 0 devrait retirer l'article du panier.");
    }

    // Tests Poids et Prix brut

    @Test
    public void testGetTotalWeight() {
        // 3 pommes (3 * 0.2 kg = 0.6 kg) et 2 laits (2 * 1.0 kg = 2.0 kg)
        cart.addItem(apple, 3);
        cart.addItem(milk, 2);

        double expectedWeight = (3 * 0.2) + (2 * 1.0); // 2.6 kg
        assertEquals(expectedWeight, cart.getTotalWeight(), 0.001, "Le calcul du poids total est incorrect.");
    }

    @Test
    public void testGetRawTotal() {
        // 2 pommes (2 * 1.5€ = 3.0€) et 3 laits (3 * 1.2€ = 3.6€)
        cart.addItem(apple, 2);
        cart.addItem(milk, 3);

        double expectedPrice = (2 * 1.5) + (3 * 1.2); // 6.6€
        assertEquals(expectedPrice, cart.getRawTotal(), 0.001, "Le calcul du prix total brut est incorrect.");
    }
}