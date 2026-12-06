package com.example.lr3_java.Repository;

import jakarta.data.repository.Repository;
import com.example.lr3_java.Entity.Order;
import jakarta.data.repository.CrudRepository;

import java.util.List;

@Repository
public interface OrderRep extends CrudRepository<Order, Integer>
{
  List<Order> findByName (String name);

}