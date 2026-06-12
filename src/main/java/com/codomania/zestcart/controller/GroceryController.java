package com.codomania.zestcart.controller;

import com.codomania.zestcart.model.GroceryItem;
import com.codomania.zestcart.service.GroceryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/groceries")
public class GroceryController {


    private final GroceryService groceryService;

    public GroceryController(GroceryService groceryService) {
        this.groceryService = groceryService;
    }

    @PostMapping
    public ResponseEntity<?> createGrocery(@RequestBody GroceryItem groceryItem){
        GroceryItem createdGrocery = groceryService.createGroceryItem(groceryItem);
        return ResponseEntity.ok().body(createdGrocery);
    }

    @GetMapping
    public ResponseEntity<?> getAllGrocerys(){
        List<GroceryItem> GroceryList = groceryService.getAllGroceryItems();
        return ResponseEntity.ok().body(GroceryList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getGroceryById(@PathVariable Long id){
        GroceryItem groceryItem = groceryService.getGroceryItemById(id);
        if(groceryItem == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok().body(groceryItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGroceryById(@PathVariable Long id){
        groceryService.deleteGroceryItemById(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateGrocery(@PathVariable Long id, @RequestBody GroceryItem groceryItem){
        GroceryItem updatedGrocery = groceryService.updateGroceryItem(id, groceryItem);
        return ResponseEntity.ok().body(updatedGrocery);
    }
}

