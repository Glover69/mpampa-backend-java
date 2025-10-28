package com.danielglover.services;

import com.danielglover.entities.Order;
import com.danielglover.repositories.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private MongoTemplate mongoTemplate;
    private OrderRepository orderRepository;


    // Get all user's orders (takes in the email)
    public List<Order> getAllUsersOrders(String email){
        return orderRepository.getOrdersByShippingAddressEmail(email);
    }

    // Get specific user's order by their email and order ID
    public Order getSpecificOrder(String email, String orderID){
        Query query = new Query();

        if (email != null && !email.isEmpty()){
            query.addCriteria(Criteria.where("shippingAddress.email").is(email));
        }

        if (orderID != null && !orderID.isEmpty()){
            query.addCriteria(Criteria.where("orderID").is(orderID));
        }

        return mongoTemplate.findOne(query, Order.class);
    }
}
