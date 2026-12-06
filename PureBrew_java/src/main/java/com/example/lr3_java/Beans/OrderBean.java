package com.example.lr3_java.Beans;
import com.example.lr3_java.Entity.Order;
import com.example.lr3_java.Services.OrderService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named("orderBean")
@ViewScoped
public class OrderBean implements Serializable {

  private List<Order> orders;
  private Order order = new Order();
  private String searchQuery;

  @Inject
  private OrderService orderService;

  @PostConstruct
  public void init() {
    this.orders = orderService.findAll();
  }

  public void delete(Order order) {
    orderService.delete(order.getId());
    this.orders.remove(order);
  }

  public void add() {
    orderService.addNewOrder(order);
    this.orders = orderService.findAll();
    this.order = new Order();
  }

  public void update() {
    orderService.update(orders);
    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Update successful"));
  }

  public void search()
  {
    if (searchQuery == null || searchQuery.trim().isEmpty()) {
      this.orders = orderService.findAll();
    } else {
      this.orders = orderService.findOrdersByName(searchQuery.trim());
    }
  }

  public String getSearchQuery() {
    return searchQuery;
  }

  public void setSearchQuery(String searchQuery) {
    this.searchQuery = searchQuery;
  }

  public List<Order> getOrders() {
    return orders;
  }

  public void setOrders(List<Order> orders) {
    this.orders = orders;
  }

  public Order getOrder() {
    return order;
  }

  public void setOrder(Order order) {
    this.order = order;
  }
}