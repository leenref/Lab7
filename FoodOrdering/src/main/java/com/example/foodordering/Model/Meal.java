package com.example.foodordering.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;

@Data
@AllArgsConstructor
public class Meal {
    @NotEmpty(message = "Restaurant ID must not be empty")
    private String restaurantId;

    @NotEmpty(message = "Meal ID must not be empty")
    private String mealId;

    @NotEmpty(message = "Name must not be empty")
    private String name;

    @Min(value = 1, message = "Price must be greater than 0")
    private double price;

    @AssertTrue
    private boolean isAllergic;

    private ArrayList<String> allergicIngredients = new ArrayList<>();


    @AssertTrue
    private boolean isAvailable;

}
