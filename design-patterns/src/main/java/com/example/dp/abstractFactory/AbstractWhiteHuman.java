package com.example.dp.abstractFactory;

import com.example.dp.abstractFactory.Human;

public abstract class AbstractWhiteHuman implements Human {
    @Override
    public void getColor() {
        System.out.println("白色人种的皮肤颜色是白色");
    }

    @Override
    public void talk() {
        System.out.println("白色人种会说话，但是说的是英文");
    }

}
