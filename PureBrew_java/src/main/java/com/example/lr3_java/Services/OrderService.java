package com.example.lr3_java.Services;

import com.example.lr3_java.Entity.Order;
import com.example.lr3_java.Repository.OrderRep;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class OrderService
{
  @Inject
  private OrderRep orderRep;

  public List<Order> findAll() {
    return orderRep.findAll().collect(Collectors.toList());
  }

  public void addNewOrder(Order order) { orderRep.save(order); }


  public List<Order> findOrdersByName(String name)
  {
    return orderRep.findByName(name);
  }

  public void delete(Integer id)
  {
    orderRep.deleteById(id);
  }


  public void update(List<Order> orders)
  {
    for (Order o : orders) {
      orderRep.save(o);
    }
  }
}
