package org.example.front.services;

import org.example.common.entity.Order;
import org.example.front.repositories.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository){
        this.orderRepository = orderRepository;
    }

    public List<Order> getList(String token) {
      return orderRepository.getList(token);
    }

    public Order getOrder(Integer id, String token) {
        return orderRepository.getDetail(id,token);
    }

    public void changeStatus(Integer id, String token, Integer statusId) {
         orderRepository.update(id,token,statusId);
    }

}
