package com.restaurant.exercise_03.service;

import com.restaurant.exercise_03.model.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminDishService {

    private final List<Dish> dishes = new ArrayList<>();

    public AdminDishService() {
        dishes.add(new Dish(1, "Phở Bò", 65000, true));
        dishes.add(new Dish(2, "Bún Chả", 55000, true));
        dishes.add(new Dish(3, "Bánh Mì", 25000, false));
        dishes.add(new Dish(4, "Gỏi Cuốn", 40000, true));
    }

    public List<Dish> getAllDishes() {
        return dishes;
    }

    public Dish getDishById(int id) {
        Optional<Dish> dishOptional = dishes.stream().filter(d -> d.getId() == id).findFirst();
        return dishOptional.orElse(null);
    }

    public void updateDish(Dish updatedDish) {
        for (int i = 0; i < dishes.size(); i++) {
            if (dishes.get(i).getId() == updatedDish.getId()) {
                dishes.set(i, updatedDish);
                break;
            }
        }
    }
}
