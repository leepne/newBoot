package com.example.dp.factoryMethod;

/**
 * 场景类
 */
public class Client {
    public static void main(String[] args) {
        Creator creator = new ConcreteCreator();
        Product product = creator.createProduct(ConcreteProduct1.class);
        // 继续业务处理
    }
}
