package com.example.boot1.service;

import com.example.boot1.common.exception.BusinessException;
import com.example.boot1.entity.Customer;
import com.example.boot1.mapper.CustomerMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerMapper customerMapper;

    public CustomerService(CustomerMapper customerMapper) {
        this.customerMapper = customerMapper;
    }

    public Customer addCustomer(Customer customer) {
        if (customer.getName() == null || customer.getName().isEmpty()) {
            throw new BusinessException(400, "客户姓名不能为空");
        }
        customerMapper.insert(customer);
        return customer;
    }

    public Customer getCustomer(Long id) {
        Customer customer = customerMapper.selectById(id);
        if (customer == null) {
            throw new BusinessException(404, "客户不存在");
        }
        return customer;
    }

    public List<Customer> listCustomers() {
        return customerMapper.selectAll();
    }

    public Customer updateCustomer(Customer customer) {
        if (customerMapper.selectById(customer.getId()) == null) {
            throw new BusinessException(404, "客户不存在");
        }
        customerMapper.update(customer);
        return customerMapper.selectById(customer.getId());
    }

    public void deleteCustomer(Long id) {
        if (customerMapper.selectById(id) == null) {
            throw new BusinessException(404, "客户不存在");
        }
        customerMapper.deleteById(id);
    }
}
