package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.service.SupplierOrderService;

@RestController
@RequestMapping("/orders")
public class SupplierOrderController {

    @Autowired
    private SupplierOrderService service;

    @PostMapping
    public SupplierOrder addOrder(@RequestBody SupplierOrder order) {
        return service.addOrder(order);
    }

    @GetMapping
    public List<SupplierOrder> getOrders() {
        return service.getOrders();
    }
}