package com.example.dp.abstractFactory;

import com.example.dp.abstractFactory.Human;

public abstract class AbstractYellowHuman implements Human {
    @Override
    public void getColor() {
        System.out.println("黄色人种的皮肤颜色是黄色的");
    }

    @Override
    public void talk() {
        System.out.println("黄色人种会说话，一般会说普通话");
    }
}
