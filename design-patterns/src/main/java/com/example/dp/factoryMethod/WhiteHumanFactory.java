package com.example.dp.factoryMethod;

public class WhiteHumanFactory extends AbstractHumanFactory1 {
    @Override
    public Human createHuman() {
        return new WhiteHuman();
    }
}
