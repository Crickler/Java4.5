package com.example.lr5.repository;

import com.example.lr5.entity.Order;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Integer> {

  @Override
  @EntityGraph(attributePaths = {"drinks"})
  List<Order> findAll();

  @Override
  @EntityGraph(attributePaths = {"drinks"})
  List<Order> findAll(Sort sort);

  @EntityGraph(attributePaths = {"drinks"})
  Optional<Order> findWithDetailsById(Integer id);

  @EntityGraph(attributePaths = {"drinks"})
  @Query("SELECT o FROM Order o " +
          "WHERE LOWER(o.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
          "   OR LOWER(o.status) LIKE LOWER(CONCAT('%', :keyword, '%'))")
  List<Order> search(@Param("keyword") String keyword);

  @Query("SELECT DISTINCT o FROM Order o " +
          "JOIN o.drinks d " +
          "WHERE d.id = :drinkId")
  List<Order> findByDrinksId(@Param("drinkId") Integer drinkId);

  @Query("SELECT DISTINCT o FROM Order o " +
          "JOIN o.drinks d " +
          "WHERE d.category.id = :categoryId")
  List<Order> findByDrinksCategoryId(@Param("categoryId") Integer categoryId);
}