package ru.netology.jdbc_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.jdbc_demo.repository.OrderRepository;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    private OrderRepository orderRepository;

    @GetMapping("/products/fetch-product")
    public List<String> fetchProduct(@RequestParam("name") String name) {
        return orderRepository.getProductName(name);
    }
}