package com.example.lr4_spring.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Orders")
public class Order {
  @Id
  @Column(name = "id", nullable = false)
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Column(name = "customer_name")
  private String name;

  @Column(name = "drink", nullable = false)
  private String drink;

  @Column(name = "price", nullable = false)
  private Double price;

  @Column(name = "status", nullable = false)
  private String status = "In process";

  @Column(name = "order_time", updatable = false, nullable = false)
  private LocalDateTime orderTime = LocalDateTime.now();

  public Order() {}

  public Order(String name, String drink, Double price) {
    this.name = name;
    this.drink = drink;
    this.price = price;
  }

  public Integer getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getDrink() {
    return drink;
  }

  public Double getPrice() {
    return price;
  }

  public String getStatus() {
    return status;
  }

  public LocalDateTime getOrderTime() {
    return orderTime;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setDrink(String drink) {
    this.drink = drink;
  }

  public void setPrice(Double price) {
    this.price = price;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public void setOrderTime(LocalDateTime orderTime) {
    this.orderTime = orderTime;
  }
}