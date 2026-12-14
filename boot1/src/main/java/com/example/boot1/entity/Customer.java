package com.example.boot1.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Customer {
    private Long id;
    private String name;
    private String phone;
    private String idCard;
    private Integer creditScore;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
