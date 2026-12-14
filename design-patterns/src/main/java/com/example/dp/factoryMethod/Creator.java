package com.example.dp.factoryMethod;

public abstract class Creator {
    /**
     * 创建一个产品对象，其输入参数类型可以自行设置，通常为String,Enum,Class等
     * @param clazz
     * @return
     * @param <T>
     */
    public abstract <T extends Product> T createProduct(Class<T> clazz);
}
