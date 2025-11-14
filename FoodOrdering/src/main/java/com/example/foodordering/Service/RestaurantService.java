package com.example.foodordering.Service;

import com.example.foodordering.Model.Restaurant;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class RestaurantService {

    ArrayList<Restaurant> restaurants = new ArrayList<>();

    public ArrayList<Restaurant> getAllRestaurants() {
        return restaurants;
    }


    public void addRestaurant(Restaurant restaurant) {
        restaurants.add(restaurant);
    }


    public boolean updateRestaurant(String id, Restaurant restaurant) {
        for (int i = 0; i < restaurants.size(); i++) {
            if (restaurants.get(i).getId().equalsIgnoreCase(id)) {
                restaurants.set(i, restaurant);
                return true;
            }
        }
        return false;
    }


    public boolean deleteRestaurant(String id) {
        return restaurants.removeIf(r -> r.getId().equalsIgnoreCase(id));
    }


    // Method to return all restaurants with a rating greater than or equal to the given minimum rating
    public ArrayList<Restaurant> filterByRating(double minRating) {
        ArrayList<Restaurant> result = new ArrayList<>();
        for (Restaurant r : restaurants) {
            if (r.getRating() >= minRating) {
                result.add(r);
            }
        }
        return result;
    }

    // Method to return all restaurants that match the given category (fastFood or healthy)
    public ArrayList<Restaurant> getRestaurantsByCategory(String category) {
        ArrayList<Restaurant> result = new ArrayList<>();

        for (Restaurant r : restaurants) {
            if (r.getCategory().equalsIgnoreCase(category)) {
                result.add(r);
            }
        }

        return result;
    }

    // Method to sort all restaurants by rating from highest rating first
    public ArrayList<Restaurant> sortByRating() {
        ArrayList<Restaurant> sorted = new ArrayList<>(restaurants);

        sorted.sort((r1, r2) -> Double.compare(r2.getRating(), r1.getRating()));

        return sorted;
    }


}
