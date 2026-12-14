package com.example.dp.factoryMethod;

public class BlackHumanFactory extends AbstractHumanFactory1 {
    @Override
    public Human createHuman() {
        return new BlackHuman();
    }
}
