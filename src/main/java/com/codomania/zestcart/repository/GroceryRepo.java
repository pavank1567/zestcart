package com.codomania.zestcart.repository;

import com.codomania.zestcart.model.GroceryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GroceryRepo extends JpaRepository<GroceryItem, Long> {
}
