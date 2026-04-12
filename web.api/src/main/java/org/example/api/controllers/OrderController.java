package org.example.api.controllers;

import org.example.api.services.OrderService;
import org.example.common.entity.Order;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/list")
    public List<Order> list() {
       return orderService.getList();
    }

    @GetMapping("/{id}")
    public Order detail(@PathVariable Integer id){
        return orderService.getDetail(id);
    }

    @PostMapping("/{id}")
    public void update(@PathVariable Integer id,
                       @RequestParam("statusId") Integer statusId ){
        orderService.update(id,statusId);
    }
}
