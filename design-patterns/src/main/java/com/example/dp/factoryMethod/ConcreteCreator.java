package com.example.dp.factoryMethod;

/**
 * 具体工厂类
 */
public class ConcreteCreator extends Creator {
    public <T extends Product> T createProduct(Class<T> clazz) {
        Product product =  null;
        try {
            product = (Product)Class.forName(clazz.getName()).newInstance();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return (T)product;
    }
}
