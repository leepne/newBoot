package com.example.dp.factoryMethod;

import java.util.HashMap;
import java.util.Map;

/**
 * 延迟加载的工厂类
 */
public class ProductFactory {
    private static final Map<String,Product> prMap = new HashMap<>();
    public static synchronized Product createProduct(String type) throws Exception {
        Product product = null;
        // 如果map中已经有这个对象
        if (prMap.containsKey(type)){
            return prMap.get(type);
        }else {
            if(type.equals("Product1")){
                product = new ConcreteProduct1();
            }else {
                product = new ConcreteProduct2();
            }
            // 同时把对象放入map中缓存中
            prMap.put(type, product);
        }
        return product;
    }
}
