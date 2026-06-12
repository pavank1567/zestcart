package com.codomania.zestcart.service;

import com.codomania.zestcart.model.GroceryItem;
import com.codomania.zestcart.repository.GroceryRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroceryService {
    private final GroceryRepo groceryRepo;

    public GroceryService(GroceryRepo groceryRepo) {
        this.groceryRepo = groceryRepo;
    }

    public GroceryItem createGroceryItem(GroceryItem groceryItem) {
        return groceryRepo.save(groceryItem);
    }

    public List<GroceryItem> getAllGroceryItems() {
        return groceryRepo.findAll();
    }

    public GroceryItem getGroceryItemById(Long groceryItemId) {
        return groceryRepo.findById(groceryItemId).orElse(null);
    }

    public void deleteGroceryItemById(Long groceryItemId) {
        groceryRepo.deleteById(groceryItemId);
    }

    public GroceryItem updateGroceryItem(Long groceryItemId, GroceryItem groceryItem) {
        groceryRepo.findById(groceryItemId).orElseThrow(
                () -> new RuntimeException("Grocery Item Not found with Id :: " + groceryItemId)
        );
        groceryItem.setId(groceryItemId);
        return groceryRepo.save(groceryItem);
    }
}
