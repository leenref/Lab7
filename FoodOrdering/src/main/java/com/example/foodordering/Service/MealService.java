package com.example.foodordering.Service;

import com.example.foodordering.Model.Meal;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MealService {

    ArrayList<Meal> meals = new ArrayList<>();


    public ArrayList<Meal> getAllMeals() {
        return meals;
    }


    public void addMeal(Meal meal) {
        meals.add(meal);
    }


    public boolean updateMeal(String mealId, Meal meal) {
        for (int i = 0; i < meals.size(); i++) {
            if (meals.get(i).getMealId().equalsIgnoreCase(mealId)) {
                meals.set(i, meal);
                return true;
            }
        }
        return false;
    }


    public boolean deleteMeal(String mealId) {
        return meals.removeIf(m -> m.getMealId().equalsIgnoreCase(mealId));
    }


    //Method to search meals by restaurant
    public ArrayList<Meal> getMealsByRestaurant(String restaurantId) {
        ArrayList<Meal> result = new ArrayList<>();
        for (Meal m : meals) {
            if (m.getRestaurantId().equalsIgnoreCase(restaurantId)) {
                result.add(m);
            }
        }
        return result;
    }

    // Method to mark meal unavailable
    public boolean markUnavailable(String name) {
        for (Meal m : meals) {
            if (m.getName().equalsIgnoreCase(name)) {
                m.setAvailable(false);
                return true;
            }
        }
        return false;
    }

    // Method to add a new allergic ingredient to a specific meal
    public boolean addAllergicIngredient(String mealId, String ingredient) {

        for (Meal m : meals) {
            if (m.getMealId().equalsIgnoreCase(mealId)) {
                m.getAllergicIngredients().add(ingredient);
                m.setAllergic(true);
                return true;
            }
        }
        return false;
    }

    // Method to return all allergic ingredients for a specific meal
    public ArrayList<String> getAllergicIngredients(String mealId) {
        for (Meal m : meals) {
            if (m.getMealId().equalsIgnoreCase(mealId)) {
                return m.getAllergicIngredients();
            }
        }
        return null;
    }


}
