package com.restaurant.controller;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.restaurant.entity.FoodMenu;
import com.restaurant.service.FoodMenuService;
@RestController
@RequestMapping("/api/foods")
public class FoodMenuController {
   private final FoodMenuService foodMenuService;
   public FoodMenuController(FoodMenuService foodMenuService) {
       this.foodMenuService = foodMenuService;
   }
   
   // ADD FOOD
   
   @PostMapping
   public FoodMenu addFood(@RequestBody FoodMenu foodMenu) {
       return foodMenuService.addFood(foodMenu);
   }
  
   // GET ALL FOODS
   
   @GetMapping
   public List<FoodMenu> getAllFoods() {
       return foodMenuService.getAllFoods();
   }
  
   // GET FOOD BY ID
   
   @GetMapping("/{id}")
   public FoodMenu getFoodById(@PathVariable Long id) {
       return foodMenuService.getFoodById(id);
   }
 
   // GET FOODS BY CATEGORY
 
   @GetMapping("/category/{category}")
   public List<FoodMenu> getFoodsByCategory(@PathVariable String category) {
       return foodMenuService.getFoodsByCategory(category);
   }

   // DELETE FOOD
   
   @DeleteMapping("/{id}")
   public String deleteFood(@PathVariable Long id) {
       foodMenuService.deleteFood(id);
       return "Food deleted successfully";
   }
   @PutMapping("/{id}/price")

   public FoodMenu updateFoodPrice(

           @PathVariable Long id,

           @RequestBody Map<String, Double> request) {

       return foodMenuService.updateFoodPrice(id, request.get("price"));

   }
    
   
   @PutMapping("/{id}/availability")
   public FoodMenu updateAvailability(
          @PathVariable Long id,
          @RequestBody Map<String, Boolean> request) {
      return foodMenuService.updateAvailability(id, request.get("available"));
   }
   
  
	@GetMapping("/available")
	public List<FoodMenu> getAvailableFoods() {
	   return foodMenuService.getAvailableFoods();
	}
    
	
		@GetMapping("/price-range")
		public List<FoodMenu> getFoodsByPriceRange(
		       @RequestParam Double min,
		       @RequestParam Double max) {
		   return foodMenuService.getFoodsByPriceRange(min, max);
		}
}