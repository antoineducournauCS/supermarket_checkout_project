package com.supermarket.inventory;

import java.util.Map;

import com.supermarket.model.Item;

import java.util.ArrayList;
import java.util.HashMap;

public class Inventory {
	private Map<Item, Integer> stock = new HashMap<>();
	private ArrayList<StockObserver> observers = new ArrayList<>();
	private int lowStockThreshold = 5;
	
	// Getters et Setters
	public Map<Item, Integer> getStock() {
        return this.stock;
    }
	public void setLowStockThreshold(int threshold) {
        this.lowStockThreshold = threshold;
    }
	
	// Méthodes pour la gestion des stocks
	public void addItemInventory(Item item, int initialStock) {
        if (item == null) {
            System.out.println("Impossible d'ajouter un article nul.");
            return;
        }
        if (stock.containsKey(item)) {
            System.out.println("L'article '" + item.getName() + "' existe déjà dans le catalogue, utilisez restock.");
            return;
        }
        if (initialStock < 0) {
            System.out.println("Le stock initial ne peut pas être négatif.");
            return;
        }
        stock.put(item, initialStock);
        System.out.println("Article ajouté au catalogue : " + item.getName() + " (Stock: " + initialStock + ")");
    }
	
	public void restock(Item item, int quantity) {
        if (item == null) {
            System.out.println("Erreur : L'article fourni est nul.");
            return;
        }
        if (!stock.containsKey(item)) {
            System.out.println("Erreur : L'article '" + item.getName() + "' n'existe pas dans le catalogue. Ajoutez-le d'abord.");
            return;
        }
        if (quantity <= 0) {
            System.out.println("Erreur : La quantité de réapprovisionnement doit être supérieure à 0.");
            return;
        }
        int currentStock = stock.get(item);
        stock.put(item, currentStock + quantity);
        System.out.println("Réapprovisionnement réussi : " + item.getName() + " (Nouveau stock: " + (currentStock + quantity) + ")");
    }
	
	public void decrementStock(Item item, int quantity) {
	    if (!stock.containsKey(item)) return;

	    int currentStock = stock.get(item);
	    int newStock = currentStock - quantity;
	    
	    if (newStock < 0) newStock = 0; 
	    
	    stock.put(item, newStock);

	    // Vérification du seuil
	    String category = item.getCategory().getName().toLowerCase();
	    boolean isPerishable = category.contains("dairy") || category.contains("meat") || category.contains("lait") || category.contains("viande");

	    if (isPerishable && newStock < lowStockThreshold) {
	        notifyObservers(item, newStock);
	    }
	}
	
	// Méthodes pour la gestions des observateurs
	public void addObserver(StockObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }
	
	public void removeObserver(StockObserver observer) {
        observers.remove(observer);
    }
	
	private void notifyObservers(Item item, int currentStock) {
        for (StockObserver observer : observers) {
            observer.onLowStock(item, currentStock);
        }
    }
}
