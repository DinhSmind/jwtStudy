package org.example.front.controllers;

import io.micrometer.common.util.StringUtils;
import jakarta.servlet.http.HttpSession;
import org.example.common.entity.Order;
import org.example.common.form.order.SearchForm;
import org.example.front.services.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }

    @GetMapping("/list")
    public String list(Model model, HttpSession session, @ModelAttribute("searchForm") SearchForm form){
        String token = (String)session.getAttribute("jwtToken");
        List<Order> results = orderService.getList(token)
                .stream()
                .filter(o -> StringUtils.isBlank(form.getProductName())
                        || o.getProductName().equals(form.getProductName()))
                .toList();

        model.addAttribute("results",results);
        model.addAttribute("title","受注一覧");
        return "order/list";
    }

    @GetMapping("/{id}")
    public String detail(Model model, HttpSession session, @PathVariable Integer id){
        String token = (String)session.getAttribute("jwtToken");
        Order detail = orderService.getOrder(id,token);
        if(detail.getStatus() == Order.Status.preReceipt.getId()){
            model.addAttribute("status",Order.Status.preReceipt.getName());
            model.addAttribute("button","受付");
        }else if(detail.getStatus() == Order.Status.receipt.getId()){
            model.addAttribute("status",Order.Status.receipt.getName());
            model.addAttribute("button","確認");
        }else if(detail.getStatus() == Order.Status.processing.getId()){
            model.addAttribute("status",Order.Status.processing.getName());
            model.addAttribute("button", "承認");
        } else if (detail.getStatus() == Order.Status.accept.getId()) {
            model.addAttribute("status",Order.Status.accept.getName());
        }
        model.addAttribute("detail",detail);
        model.addAttribute("id",id);
        return "order/detail";
    }

    @PostMapping("/{id}/changeStatus")
    public String receipt(@PathVariable Integer id, HttpSession session ){
        String token = (String)session.getAttribute("jwtToken");
        Order detail = orderService.getOrder(id,token);
        Integer status = detail.getStatus();
        orderService.changeStatus(id,token,status+1);
        return "redirect:/order/" + id;
    }

}
