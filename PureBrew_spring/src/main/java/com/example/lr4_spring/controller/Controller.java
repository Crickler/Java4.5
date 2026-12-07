package com.example.lr4_spring.controller;

import com.example.lr4_spring.entity.Order;
import com.example.lr4_spring.service.RESTService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
class Controller
{
  private final RESTService orderService;

  public Controller(RESTService  orderService) {
    this.orderService = orderService;
  }

  @GetMapping
  public ResponseEntity<List<Order>> mainPage() {
    return ResponseEntity.ok().body(orderService.findAll());
  }

  @GetMapping("/search")
  public ResponseEntity<List<Order>> search(@RequestParam("keyword") String keyword) {
    return ResponseEntity.ok().body(orderService.searchByKeyword(keyword));
  }

  @GetMapping("/orders/sort/{name}")
  public ResponseEntity<List<Order>> sortByName(@PathVariable("name") String name) {
    return ResponseEntity.ok().body(orderService.findAllSorted(name));
  }

  @PostMapping("/orders")
  public ResponseEntity<Order> saveOrder(@RequestBody Order order) {
    orderService.save(order);
    return ResponseEntity.ok().body(order);
  }

  @DeleteMapping("/orders/delete/{id}")
  public ResponseEntity<Void> deleteOrder(@PathVariable int id) {
    orderService.deleteById(id);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/orders/update/{id}")
  public ResponseEntity<Order> showFormForUpdate(@PathVariable("id") int id) {
    Order order = orderService.findById(id);
    return ResponseEntity.ok().body(order);
  }

}
