package com.danielglover.repositories;

import com.danielglover.entities.Order;
import com.danielglover.models.ShippingAddress;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OrderRepository extends MongoRepository<Order, String> {
    List<Order> getOrdersByShippingAddressEmail(String email);
}
