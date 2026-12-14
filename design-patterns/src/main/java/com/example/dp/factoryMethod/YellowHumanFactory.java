package com.example.dp.factoryMethod;

public class YellowHumanFactory extends AbstractHumanFactory1 {
    @Override
    public Human createHuman() {
        return new YellowHuman();
    }
}
