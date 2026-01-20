package com.restaurant.service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.restaurant.entity.FoodMenu;
import com.restaurant.repository.FoodMenuRepository;
@Service
public class FoodMenuService {
   private final FoodMenuRepository foodMenuRepository;
   public FoodMenuService(FoodMenuRepository foodMenuRepository) {
       this.foodMenuRepository = foodMenuRepository;
   }

   // ADD FOOD
  
   public FoodMenu addFood(FoodMenu foodMenu) {
       return foodMenuRepository.save(foodMenu);
   }
   
   // GET ALL FOODS
   
   public List<FoodMenu> getAllFoods() {
       return foodMenuRepository.findAll();
   }
   
   // GET FOOD BY ID
 
   public FoodMenu getFoodById(Long id) {
       return foodMenuRepository.findById(id)
               .orElseThrow(() -> new RuntimeException("Food not found with id: " + id));
   }
   
   // GET FOODS BY CATEGORY
  
   public List<FoodMenu> getFoodsByCategory(String category) {
       return foodMenuRepository.findByCategoryIgnoreCase(category);
   }
 
   // DELETE FOOD
   
   public void deleteFood(Long id) {
       if (!foodMenuRepository.existsById(id)) {
           throw new RuntimeException("Food not found with id: " + id);
       }
       foodMenuRepository.deleteById(id);
   }
   public FoodMenu updateFoodPrice(Long id, Double price) {
       FoodMenu food = foodMenuRepository.findById(id)
               .orElseThrow(() -> new RuntimeException("Food not found"));
       food.setPrice(price);
       return foodMenuRepository.save(food);
   }
   public FoodMenu updateAvailability(Long id, Boolean available) {
	   FoodMenu food = foodMenuRepository.findById(id)
	           .orElseThrow(() -> new RuntimeException("Food not found"));
	   food.setAvailable(available);
	   return foodMenuRepository.save(food);
	}   
   public List<FoodMenu> getAvailableFoods() {
	   return foodMenuRepository.findByAvailableTrue();
	}
   public List<FoodMenu> getFoodsByPriceRange(Double min, Double max) {
	   return foodMenuRepository.findByPriceBetween(min, max);
	}
	
}