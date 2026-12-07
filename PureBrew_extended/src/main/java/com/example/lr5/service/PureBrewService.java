package com.example.lr5.service;

import com.example.lr5.entity.Category;
import com.example.lr5.entity.Drink;
import com.example.lr5.entity.Order;
import com.example.lr5.repository.CategoryRepository;
import com.example.lr5.repository.DrinkRepository;
import com.example.lr5.repository.OrderRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
public class PureBrewService {

  private final DrinkRepository drinkRepository;
  private final OrderRepository orderRepository;
  private final CategoryRepository categoryRepository;

  public PureBrewService(DrinkRepository drinkRepository,
                         OrderRepository orderRepository,
                         CategoryRepository categoryRepository) {
    this.drinkRepository = drinkRepository;
    this.orderRepository = orderRepository;
    this.categoryRepository = categoryRepository;
  }

  public List<Drink> findAllDrinks() {
    return drinkRepository.findAll();
  }

  public List<Drink> findAllDrinksSorted(String field) {
    return drinkRepository.findAll(Sort.by(Sort.Direction.ASC, field));
  }

  public List<Drink> searchDrinks(String keyword) {
    if (keyword == null || keyword.isBlank()) {
      return drinkRepository.findAll();
    }
    return drinkRepository.findByDrinkNameContainingIgnoreCase(keyword.trim());
  }

  public Drink findDrinkById(Integer id) {
    return drinkRepository.findWithCategoryById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid drink Id: " + id));
  }

  @Transactional
  public void saveDrink(Drink form, Integer categoryId) {
    Drink drink;
    if (form.getId() != null) {
      drink = findDrinkById(form.getId());
      drink.setDrinkName(form.getDrinkName());
      drink.setPrice(form.getPrice());
    } else {
      drink = form;
    }

    drink.setCategory(findCategoryById(categoryId));
    drinkRepository.save(drink);
  }

  @Transactional
  public void deleteDrink(Integer id) {
    List<Order> drinkOrders = orderRepository.findByDrinksId(id);
    for (Order order : drinkOrders) {
      order.getDrinks().removeIf(d -> d.getId().equals(id));
      orderRepository.save(order);
    }
    orderRepository.flush();

    drinkRepository.deleteById(id);
  }

  public List<Order> findAllOrders() {
    return orderRepository.findAll();
  }

  public List<Order> findAllOrdersSorted(String field) {
    return orderRepository.findAll(Sort.by(Sort.Direction.ASC, field));
  }

  public List<Order> searchOrders(String keyword) {
    if (keyword == null || keyword.isBlank()) {
      return orderRepository.findAll();
    }
    return orderRepository.search(keyword.trim());
  }

  public Order findOrderById(Integer id) {
    return orderRepository.findWithDetailsById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid order Id: " + id));
  }

  @Transactional
  public void saveOrder(Integer id,
                        String name,
                        List<Integer> drinkIds,
                        String status) {
    Order order;
    if (id != null) {
      order = findOrderById(id);
    } else {
      order = new Order();
    }

    order.setName(name);
    if (status != null && !status.isBlank()) {
      order.setStatus(status);
    }

    Set<Drink> selectedDrinks = new LinkedHashSet<>();
    if (drinkIds != null && !drinkIds.isEmpty()) {
      selectedDrinks.addAll(drinkRepository.findAllById(drinkIds));
    }
    order.setDrinks(selectedDrinks);

    orderRepository.save(order);
  }

  @Transactional
  public void deleteOrder(Integer id) {
    Order order = orderRepository.findWithDetailsById(id).orElse(null);
    if (order == null) {
      return;
    }
    orderRepository.delete(order);
  }

  public List<Category> findAllCategories() {
    return categoryRepository.findAll();
  }

  public List<Category> findAllCategoriesSorted(String field) {
    return categoryRepository.findAll(Sort.by(Sort.Direction.ASC, field));
  }

  public List<Category> searchCategories(String keyword) {
    if (keyword == null || keyword.isBlank()) {
      return categoryRepository.findAll();
    }
    return categoryRepository.findByCategoryNameContainingIgnoreCase(keyword.trim());
  }

  public Category findCategoryById(Integer id) {
    return categoryRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid category Id: " + id));
  }

  @Transactional
  public void saveCategory(Category form) {
    if (form.getId() != null) {
      Category existing = findCategoryById(form.getId());
      existing.setCategoryName(form.getCategoryName());
      categoryRepository.save(existing);
    } else {
      categoryRepository.save(form);
    }
  }

  @Transactional
  public void deleteCategory(Integer id) {
    List<Drink> categoryDrinks = drinkRepository.findByCategoryId(id);
    for (Drink drink : categoryDrinks) {
      List<Order> drinkOrders = orderRepository.findByDrinksId(drink.getId());
      for (Order order : drinkOrders) {
        order.getDrinks().removeIf(d -> d.getId().equals(drink.getId()));
        orderRepository.save(order);
      }
    }
    orderRepository.flush();

    if (!categoryDrinks.isEmpty()) {
      drinkRepository.deleteAll(categoryDrinks);
      drinkRepository.flush();
    }

    categoryRepository.deleteById(id);
  }
}
