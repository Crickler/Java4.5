package com.example.lr5.repository;

import com.example.lr5.entity.Category;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

  @Override
  @EntityGraph(attributePaths = {"drinks"})
  List<Category> findAll();

  @Override
  @EntityGraph(attributePaths = {"drinks"})
  List<Category> findAll(Sort sort);

  @EntityGraph(attributePaths = {"drinks"})
  List<Category> findByCategoryNameContainingIgnoreCase(String categoryName);
}