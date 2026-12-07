package com.example.lr4_spring.service;

import com.example.lr4_spring.entity.Order;
import com.example.lr4_spring.repository.OrderRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RESTService
{
  private final OrderRepository orderRepository;

  public RESTService(OrderRepository orderRepository) {
    this.orderRepository = orderRepository;
  }

  public List<Order> findAll() {
    return orderRepository.findAll();
  }

  public List<Order> searchByKeyword(String keyword) {
    return orderRepository.findByNameContainingIgnoreCase(keyword);
  }

  public List<Order> findAllSorted(String name) {
    return orderRepository.findAll(Sort.by(Sort.Direction.ASC, name));
  }

  public Order save(Order order) {
    return orderRepository.save(order);
  }

  public void deleteById(int id) {
    orderRepository.deleteById(id);
  }

  public Order findById(int id) {
    return orderRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Invalid order Id: " + id));
  }
}
