package org.example.api.services;

import org.example.api.repositories.OrderRepository;
import org.example.api.repositories.ProductRepository;
import org.example.common.entity.Order;
import org.example.common.entity.Product;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public List<Order> getList() {
        return orderRepository.list();
    }

    public Order getDetail(Integer id) {
        return orderRepository.getDetail(id);
    }

    public void update(Integer id, Integer statusId) {
        Order order = getDetail(id);
        Product product = productRepository.getDetail(order.getProductId());
        if(statusId == 4){
          Integer newStock = product.getStock() - order.getOrderCount();
          orderRepository.updateWithAccept(id,statusId,newStock,product.getProductId());
        }
        orderRepository.updateWithoutAccept(id,statusId);
    }
}
