package com.tiffin.app.controller;

import java.io.File;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.MediaType;
import com.tiffin.app.model.FoodItem;
import com.tiffin.app.repository.FoodItemRepository;

@RestController
@RequestMapping("/api")
public class FoodController {

    private final FoodItemRepository foodItemRepository;

    public FoodController(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping(value = "/food", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> addFood(
            @RequestParam String name,
            @RequestParam Double price,
            @RequestParam MultipartFile file) {

        try {

      String uploadDir = System.getProperty("user.home") + "/uploads/";
            File dir = new File(uploadDir);

            if (!dir.exists()) dir.mkdirs();

            String fileName = UUID.randomUUID() + "_" +
                    file.getOriginalFilename().replace(" ", "_");

            File saveFile = new File(uploadDir + fileName);
            file.transferTo(saveFile);

           
            FoodItem food = new FoodItem();
            food.setName(name);
            food.setPrice(price);
            food.setImagePath(fileName);

            foodItemRepository.save(food);

            return ResponseEntity.ok("Food Added Successfully");

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @GetMapping("/food")
    public List<FoodItem> getAllFood() {
        return foodItemRepository.findAll();
    }
}
