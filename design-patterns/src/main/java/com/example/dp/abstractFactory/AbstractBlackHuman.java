package com.example.dp.abstractFactory;

import com.example.dp.abstractFactory.Human;

public abstract class AbstractBlackHuman implements Human {
    @Override
    public void getColor() {
        System.out.println("皮肤黑色");
    }

    @Override
    public void talk() {
        System.out.println("黑人会说话，一般人听不懂");
    }
}
