package com.example.lr5.repository;

import com.example.lr5.entity.Drink;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DrinkRepository extends JpaRepository<Drink, Integer> {

  @Override
  @EntityGraph(attributePaths = {"category", "orders"})
  List<Drink> findAll();

  @Override
  @EntityGraph(attributePaths = {"category", "orders"})
  List<Drink> findAll(Sort sort);

  @EntityGraph(attributePaths = {"category", "orders"})
  List<Drink> findByDrinkNameContainingIgnoreCase(String drinkName);

  @EntityGraph(attributePaths = "category")
  Optional<Drink> findWithCategoryById(Integer id);

  List<Drink> findByCategoryId(Integer categoryId);
}