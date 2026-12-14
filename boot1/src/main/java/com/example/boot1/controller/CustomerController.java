package com.example.boot1.controller;

import com.example.boot1.entity.Customer;
import com.example.boot1.service.CustomerService;
import com.example.boot1common.Result;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public Result<Customer> add(@RequestBody Customer customer) {
        return Result.success(customerService.addCustomer(customer));
    }

    @GetMapping("/{id}")
    public Result<Customer> get(@PathVariable Long id) {
        return Result.success(customerService.getCustomer(id));
    }

    @GetMapping
    public Result<List<Customer>> list() {
        return Result.success(customerService.listCustomers());
    }

    @PutMapping
    public Result<Customer> update(@RequestBody Customer customer) {
        return Result.success(customerService.updateCustomer(customer));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return Result.success(null);
    }
}
