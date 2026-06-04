package com.supermarket.inventory;
import com.supermarket.model.Item;

public class ManagerNotifier implements StockObserver{
	@Override
    public void onLowStock(Item item, int currentStock) {
        // Comportement lors de l'alerte
        System.out.println("[ALERTE MANAGER] Le produit '" + item.getName() 
            + "' est presque en rupture ! Stock actuel : " + currentStock);
    }
}

