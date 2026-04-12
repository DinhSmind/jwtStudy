package org.example.front.controllers;

import jakarta.servlet.http.HttpSession;
import org.example.common.dto.product.SearchDTO;
import org.example.common.entity.Product;
import org.example.common.form.product.AddForm;
import org.example.common.form.product.DetailForm;
import org.example.front.services.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/list")
    public String list(Model model, HttpSession session){
        String token = (String)session.getAttribute("jwtToken");
        List<Product> products = productService.list(token);

        model.addAttribute("productList", products);
        model.addAttribute("searchDTO", new SearchDTO()); // ★ BẮT BUỘC
        model.addAttribute("title", "商品一覧");

        return "product/list";
    }
    @PostMapping("/search")
    public String search(Model model, HttpSession session, SearchDTO dto){
        String token = (String)session.getAttribute("jwtToken");

        List<Product> products = productService.search(dto, token);

        model.addAttribute("productList", products);
        model.addAttribute("searchDTO", dto);
        model.addAttribute("title", "商品一覧");

        return "product/list";
    }

    @GetMapping("/{id}")
    public String detail(Model model, HttpSession session,
                         @PathVariable("id") Integer id){

        String token = (String)session.getAttribute("jwtToken");
        Product product = productService.getDetail(id,token);
        model.addAttribute("id",id);
        model.addAttribute("product",product);
        model.addAttribute("title","商品詳細");
        return "product/detail";

    }

    @GetMapping("/add")
    public String addForm(Model model,AddForm form){
        model.addAttribute("form",form);
        model.addAttribute("mode", "ADD");
        model.addAttribute("title", "商品登録");
        return "product/form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute("form") AddForm form,
                      HttpSession session)   {
        String token = (String)session.getAttribute("jwtToken");
        productService.add(form, token);
        return "redirect:/product/list";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id,HttpSession session){
        String token = (String)session.getAttribute("jwtToken");
        productService.delete(id,token);
        return "redirect:/product/list";
    }

    @GetMapping("/{id}/edit")
    public String showEdit(@PathVariable Integer id,Model model,HttpSession session){
        String token = (String)session.getAttribute("jwtToken");
        Product product = productService.getDetail(id,token);
        model.addAttribute("mode","EDIT");
        model.addAttribute("form",toEditForm(product));
        model.addAttribute("title", "商品編集");
        return "product/form";
    }

    @PostMapping("/{id}/edit")
    public String edit(@PathVariable Integer id,@ModelAttribute("form") AddForm form,HttpSession session){
        String token = (String)session.getAttribute("jwtToken");
        productService.edit(form,id,token);
        return "redirect:/product/" + id;
    }

    private AddForm toEditForm(Product product){
        return AddForm.builder()
                .productId(product.getProductId())
                .price(product.getPrice())
                .name(product.getName())
                .stock(product.getStock())
                .properties(product.getProperties())
                .build();
    }

}
