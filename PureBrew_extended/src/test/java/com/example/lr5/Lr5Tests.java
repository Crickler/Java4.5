package com.example.lr5;

import com.example.lr5.entity.Category;
import com.example.lr5.entity.Drink;
import com.example.lr5.entity.Order;
import com.example.lr5.service.PureBrewService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@Transactional
class Lr5Tests {

  @Autowired
  private WebApplicationContext context;

  @Autowired
  private PureBrewService service;

  @Test
  void allTabsRenderSuccessfully() throws Exception {
    MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(context).build();

    mockMvc.perform(get("/"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/orders"));

    mockMvc.perform(get("/orders")).andExpect(status().isOk());
    mockMvc.perform(get("/orders/search").param("keyword", "Anna")).andExpect(status().isOk());
    mockMvc.perform(get("/search").param("keyword", "Anna")).andExpect(status().isOk());
    mockMvc.perform(get("/orders/sort/orderTime")).andExpect(status().isOk());

    mockMvc.perform(get("/drinks")).andExpect(status().isOk());
    mockMvc.perform(get("/drinks/search").param("keyword", "Latte")).andExpect(status().isOk());
    mockMvc.perform(get("/drinks/sort/category.categoryName")).andExpect(status().isOk());

    mockMvc.perform(get("/categories")).andExpect(status().isOk());
    mockMvc.perform(get("/categories/search").param("keyword", "Coffee")).andExpect(status().isOk());
    mockMvc.perform(get("/categories/sort/categoryName")).andExpect(status().isOk());
  }

  @Test
  void orderCrudHandlesStatusDrinksAndCascadesCleanly() {
    Category category = new Category("Test Category");
    service.saveCategory(category);
    Integer categoryId = service.searchCategories("Test Category").get(0).getId();

    service.saveDrink(new Drink("Test Drink 1", 3.5, category), categoryId);
    Integer drink1Id = service.searchDrinks("Test Drink 1").get(0).getId();
    service.saveDrink(new Drink("Test Drink 2", 4.0, category), categoryId);
    Integer drink2Id = service.searchDrinks("Test Drink 2").get(0).getId();

    service.saveOrder(null, "Test Customer", List.of(drink1Id, drink2Id), null);
    Order savedOrder = findOrderByName("Test Customer");
    Integer orderId = savedOrder.getId();
    assertEquals("In process", savedOrder.getStatus());
    assertEquals(2, savedOrder.getDrinks().size());
    assertEquals(7.5, savedOrder.getPrice(), 0.001);

    service.deleteDrink(drink2Id);
    assertTrue(service.searchDrinks("Test Drink 2").isEmpty());
    savedOrder = service.findOrderById(orderId);
    assertEquals(1, savedOrder.getDrinks().size());
    assertEquals(3.5, savedOrder.getPrice(), 0.001);

    service.saveOrder(orderId, "Test Customer Edited", List.of(drink1Id), "Completed");
    savedOrder = service.findOrderById(orderId);
    assertEquals("Test Customer Edited", savedOrder.getName());
    assertEquals("Completed", savedOrder.getStatus());

    service.saveOrder(orderId, "Test Customer Edited", null, null);
    savedOrder = service.findOrderById(orderId);
    assertEquals("Completed", savedOrder.getStatus());
    assertTrue(savedOrder.getDrinks().isEmpty());
    assertEquals(0.0, savedOrder.getPrice(), 0.001);

    service.saveOrder(orderId, "Test Customer Edited", List.of(drink1Id), null);
    assertEquals(1, service.findOrderById(orderId).getDrinks().size());
    service.deleteCategory(categoryId);
    assertTrue(service.searchCategories("Test Category").isEmpty());
    assertTrue(service.searchDrinks("Test Drink 1").isEmpty());
    assertTrue(service.findOrderById(orderId).getDrinks().isEmpty());

    service.deleteOrder(orderId);
    assertThrows(IllegalArgumentException.class, () -> service.findOrderById(orderId));
    assertDoesNotThrow(() -> service.deleteOrder(orderId));
  }

  @Test
  void drinkAndCategoryEditingKeepsRelations() {
    service.saveCategory(new Category("Test Category A"));
    Integer categoryAId = service.searchCategories("Test Category A").get(0).getId();
    service.saveCategory(new Category("Test Category B"));
    Integer categoryBId = service.searchCategories("Test Category B").get(0).getId();

    service.saveDrink(new Drink("Test Drink", 2.0, null), categoryAId);
    Integer drinkId = service.searchDrinks("Test Drink").get(0).getId();
    assertEquals(categoryAId, service.findDrinkById(drinkId).getCategory().getId());

    Drink form = new Drink("Test Drink Edited", 2.5, null);
    form.setId(drinkId);
    service.saveDrink(form, categoryBId);
    Drink savedDrink = service.findDrinkById(drinkId);
    assertEquals("Test Drink Edited", savedDrink.getDrinkName());
    assertEquals(2.5, savedDrink.getPrice(), 0.001);
    assertEquals(categoryBId, savedDrink.getCategory().getId());

    Category categoryForm = new Category("Test Category B Edited");
    categoryForm.setId(categoryBId);
    service.saveCategory(categoryForm);
    assertEquals("Test Category B Edited", service.findCategoryById(categoryBId).getCategoryName());
    assertTrue(service.searchCategories("Test Category B Edited").stream()
            .anyMatch(c -> c.getId().equals(categoryBId)));

    assertEquals(service.findAllDrinks().size(), service.searchDrinks(" ").size());
    assertEquals(service.findAllCategories().size(), service.searchCategories(null).size());
    assertEquals(service.findAllOrders().size(), service.searchOrders("").size());
  }

  private Order findOrderByName(String name) {
    return service.findAllOrders().stream()
            .filter(o -> name.equals(o.getName()))
            .findFirst()
            .orElseThrow();
  }
}