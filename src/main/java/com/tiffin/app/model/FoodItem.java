package com.tiffin.app.model;

import jakarta.persistence.*;
import lombok.Data;
@Data
@Entity
@Table(name = "food_items")
public class FoodItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double price;

    private String imagePath;

	public static void save(FoodItem food) {
		// TODO Auto-generated method stub
		
	}  

    // getters and setters
}
