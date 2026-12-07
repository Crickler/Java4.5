package com.example.lr5.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "Orders")
public class Order {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Column(name = "customer_name")
  private String name;

  @Column(name = "status", nullable = false)
  private String status = "In process";

  @Column(name = "order_time", updatable = false, nullable = false)
  private LocalDateTime orderTime = LocalDateTime.now();

  @ManyToMany(fetch = FetchType.LAZY)
  @JoinTable(
          name = "order_drink",
          joinColumns = @JoinColumn(name = "order_id"),
          inverseJoinColumns = @JoinColumn(name = "drink_id")
  )
  private Set<Drink> drinks = new LinkedHashSet<>();

  public Order() {
  }

  public Order(String name) {
    this.name = name;
  }

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public LocalDateTime getOrderTime() {
    return orderTime;
  }

  public void setOrderTime(LocalDateTime orderTime) {
    this.orderTime = orderTime;
  }

  public Set<Drink> getDrinks() {
    return drinks;
  }

  public void setDrinks(Set<Drink> drinks) {
    this.drinks = drinks;
  }

  public Double getPrice() {
    double sum = 0;
    for (Drink drink : drinks) {
      sum += drink.getPrice();
    }
    return sum;
  }
}