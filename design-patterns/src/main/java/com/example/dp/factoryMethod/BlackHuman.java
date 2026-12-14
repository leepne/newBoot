package com.example.dp.factoryMethod;

public class BlackHuman implements Human{
    @Override
    public void getColor() {
        System.out.println("皮肤黑色");
    }

    @Override
    public void talk() {
        System.out.println("黑人会说话，一般人听不懂");
    }
}
