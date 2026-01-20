package com.restaurant.repository;
import com.restaurant.entity.FoodMenu;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface FoodMenuRepository extends JpaRepository<FoodMenu, Long> {
   List<FoodMenu> findByCategoryIgnoreCase(String category);

   List<FoodMenu> findByAvailableTrue();
   
   List<FoodMenu> findByPriceBetween(Double min,Double max);
   
   
   
}