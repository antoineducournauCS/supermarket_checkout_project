package com.supermarket.inventory;

import com.supermarket.model.Item;

public interface StockObserver {
	public void onLowStock(Item item, int currentStock);
}
