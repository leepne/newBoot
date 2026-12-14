package com.example.boot1.mapper;

import com.example.boot1.entity.Customer;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CustomerMapper {
    int insert(Customer customer);
    Customer selectById(Long id);
    List<Customer> selectAll();
    int update(Customer customer);
    int deleteById(Long id);
}
