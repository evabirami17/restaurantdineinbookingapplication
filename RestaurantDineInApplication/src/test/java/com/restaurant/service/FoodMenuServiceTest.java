package com.restaurant.service;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.restaurant.entity.FoodMenu;
import com.restaurant.repository.FoodMenuRepository;
@ExtendWith(MockitoExtension.class)
class FoodMenuServiceTest {
   @Mock
   private FoodMenuRepository foodMenuRepository;
   @InjectMocks
   private FoodMenuService foodMenuService;
   // Test 1: Get all foods
   @Test
   void testGetAllFoods() {
       FoodMenu food1 = new FoodMenu();
       food1.setName("Paneer Tikka");
       food1.setCategory("STARTER");
       FoodMenu food2 = new FoodMenu();
       food2.setName("Veg Biryani");
       food2.setCategory("MAIN");
       when(foodMenuRepository.findAll())
               .thenReturn(List.of(food1, food2));
       List<FoodMenu> foods = foodMenuService.getAllFoods();
       assertEquals(2, foods.size());
   }
   // Test 2: Get foods by category
   @Test
   void testGetFoodsByCategory() {
       FoodMenu food = new FoodMenu();
       food.setName("Chicken 65");
       food.setCategory("STARTER");
       when(foodMenuRepository.findByCategoryIgnoreCase("STARTER"))
               .thenReturn(List.of(food));
       List<FoodMenu> foods = foodMenuService.getFoodsByCategory("STARTER");
       assertEquals(1, foods.size());
       assertEquals("STARTER", foods.get(0).getCategory());
   }
   // Test 3: Add food
   @Test
   void testAddFood() {
       FoodMenu food = new FoodMenu();
       food.setName("Gulab Jamun");
       food.setCategory("DESSERT");
       when(foodMenuRepository.save(food)).thenReturn(food);
       FoodMenu savedFood = foodMenuService.addFood(food);
       assertEquals("Gulab Jamun", savedFood.getName());
   }
}