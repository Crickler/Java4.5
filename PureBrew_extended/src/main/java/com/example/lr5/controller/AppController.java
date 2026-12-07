package com.example.lr5.controller;

import com.example.lr5.entity.Category;
import com.example.lr5.entity.Drink;
import com.example.lr5.entity.Order;
import com.example.lr5.service.PureBrewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
public class AppController {

  private static final Set<String> ORDER_SORT_FIELDS = Set.of("id", "name", "status", "orderTime");
  private static final Set<String> DRINK_SORT_FIELDS = Set.of("id", "drinkName", "price", "category.categoryName");
  private static final Set<String> CATEGORY_SORT_FIELDS = Set.of("id", "categoryName");

  private final PureBrewService service;

  public AppController(PureBrewService service) {
    this.service = service;
  }

  @GetMapping("/")
  public String root() {
    return "redirect:/orders";
  }

  @GetMapping("/orders")
  public String listOrders(Model model) {
    model.addAttribute("activeTab", "orders");
    model.addAttribute("orders", service.findAllOrders());
    model.addAttribute("allDrinks", service.findAllDrinks());
    model.addAttribute("selectedDrinkIds", Set.of());
    return "orders";
  }

  @GetMapping({"/search", "/orders/search"})
  public String searchOrders(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
    model.addAttribute("activeTab", "orders");
    model.addAttribute("orders", service.searchOrders(keyword));
    model.addAttribute("allDrinks", service.findAllDrinks());
    model.addAttribute("selectedDrinkIds", Set.of());
    model.addAttribute("keyword", keyword);
    return "orders";
  }

  @GetMapping("/orders/sort/{field}")
  public String sortOrders(@PathVariable("field") String field, Model model) {
    String safeField = ORDER_SORT_FIELDS.contains(field) ? field : "id";
    model.addAttribute("activeTab", "orders");
    model.addAttribute("orders", service.findAllOrdersSorted(safeField));
    model.addAttribute("allDrinks", service.findAllDrinks());
    model.addAttribute("selectedDrinkIds", Set.of());
    return "orders";
  }

  @PostMapping("/orders")
  public String saveOrder(@RequestParam(value = "id", required = false) Integer id,
                          @RequestParam("name") String name,
                          @RequestParam(value = "drinkIds", required = false) List<Integer> drinkIds,
                          @RequestParam(value = "status", required = false) String status) {
    service.saveOrder(id, name, drinkIds, status);
    return "redirect:/orders";
  }

  @GetMapping("/orders/update/{id}")
  public String editOrder(@PathVariable("id") Integer id, Model model) {
    Order order = service.findOrderById(id);
    Set<Integer> selectedIds = order.getDrinks().stream()
            .map(Drink::getId)
            .collect(Collectors.toSet());
    model.addAttribute("activeTab", "orders");
    model.addAttribute("orders", service.findAllOrders());
    model.addAttribute("allDrinks", service.findAllDrinks());
    model.addAttribute("order", order);
    model.addAttribute("selectedDrinkIds", selectedIds);
    return "orders";
  }

  @GetMapping("/orders/delete/{id}")
  public String deleteOrder(@PathVariable("id") Integer id) {
    service.deleteOrder(id);
    return "redirect:/orders";
  }


  @GetMapping("/drinks")
  public String listDrinks(Model model) {
    populateDrinkPageModel(model, service.findAllDrinks(), null, null);
    return "drinks";
  }

  @GetMapping("/drinks/search")
  public String searchDrinks(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
    populateDrinkPageModel(model, service.searchDrinks(keyword), null, keyword);
    return "drinks";
  }

  @GetMapping("/drinks/sort/{field}")
  public String sortDrinks(@PathVariable("field") String field, Model model) {
    String safeField = DRINK_SORT_FIELDS.contains(field) ? field : "id";
    populateDrinkPageModel(model, service.findAllDrinksSorted(safeField), null, null);
    return "drinks";
  }

  @PostMapping("/drinks")
  public String saveDrink(@ModelAttribute("drink") Drink drink,
                          @RequestParam("categoryId") Integer categoryId) {
    service.saveDrink(drink, categoryId);
    return "redirect:/drinks";
  }

  @GetMapping("/drinks/update/{id}")
  public String editDrink(@PathVariable("id") Integer id, Model model) {
    Drink drink = service.findDrinkById(id);
    populateDrinkPageModel(model, service.findAllDrinks(), drink, null);
    return "drinks";
  }

  @GetMapping("/drinks/delete/{id}")
  public String deleteDrink(@PathVariable("id") Integer id) {
    service.deleteDrink(id);
    return "redirect:/drinks";
  }

  private void populateDrinkPageModel(Model model, List<Drink> drinks, Drink editDrink, String keyword) {
    model.addAttribute("activeTab", "drinks");
    model.addAttribute("drinks", drinks);
    model.addAttribute("categories", service.findAllCategories());
    if (editDrink != null) {
      model.addAttribute("drink", editDrink);
    }
    if (keyword != null) {
      model.addAttribute("keyword", keyword);
    }
  }

  @GetMapping("/categories")
  public String listCategories(Model model) {
    model.addAttribute("activeTab", "categories");
    model.addAttribute("categories", service.findAllCategories());
    return "categories";
  }

  @GetMapping("/categories/search")
  public String searchCategories(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
    model.addAttribute("activeTab", "categories");
    model.addAttribute("categories", service.searchCategories(keyword));
    model.addAttribute("keyword", keyword);
    return "categories";
  }

  @GetMapping("/categories/sort/{field}")
  public String sortCategories(@PathVariable("field") String field, Model model) {
    String safeField = CATEGORY_SORT_FIELDS.contains(field) ? field : "id";
    model.addAttribute("activeTab", "categories");
    model.addAttribute("categories", service.findAllCategoriesSorted(safeField));
    return "categories";
  }

  @PostMapping("/categories")
  public String saveCategory(@ModelAttribute("category") Category category) {
    service.saveCategory(category);
    return "redirect:/categories";
  }

  @GetMapping("/categories/update/{id}")
  public String editCategory(@PathVariable("id") Integer id, Model model) {
    model.addAttribute("activeTab", "categories");
    model.addAttribute("categories", service.findAllCategories());
    model.addAttribute("category", service.findCategoryById(id));
    return "categories";
  }

  @GetMapping("/categories/delete/{id}")
  public String deleteCategory(@PathVariable("id") Integer id) {
    service.deleteCategory(id);
    return "redirect:/categories";
  }
}