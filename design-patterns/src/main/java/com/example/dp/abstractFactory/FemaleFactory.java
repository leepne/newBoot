package com.example.dp.abstractFactory;

import com.example.dp.abstractFactory.Human;

public class FemaleFactory implements HumanFactory {
    // 生产出黑人女性
    public Human createBlackHuman() {
        return new FemaleBlackHuman();
    }
    // 制造一个黄色女性
    public Human createYellowHuman() {
        return new FemaleYellowHuman();
    }
    // 制造一个白色女性
    public Human createWhiteHuman() {
        return new FemaleWhiteHuman();
    }
}
