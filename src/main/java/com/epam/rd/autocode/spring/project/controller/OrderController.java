package com.epam.rd.autocode.spring.project.controller;

import com.epam.rd.autocode.spring.project.dto.OrderDTO;
import com.epam.rd.autocode.spring.project.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/client/{email}")
    @PreAuthorize("hasRole('CLIENT')")
    public List<OrderDTO> getOrdersByClient(@PathVariable String email) {
        return orderService.getOrdersByClient(email);
    }

    @GetMapping("/employee/{email}")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public List<OrderDTO> getOrdersByEmployee(@PathVariable String email) {
        return orderService.getOrdersByEmployee(email);
    }

    @PostMapping
    @PreAuthorize("hasRole('CLIENT')")
    public OrderDTO addOrder(@Valid @RequestBody OrderDTO order) {
        return orderService.addOrder(order);
    }

    @PutMapping("/{id}/confirm")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public OrderDTO confirmOrder(@PathVariable Long id) {
        return orderService.confirmOrder(id);
    }
}
