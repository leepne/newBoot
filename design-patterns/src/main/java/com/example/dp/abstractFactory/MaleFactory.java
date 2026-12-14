package com.example.dp.abstractFactory;

import com.example.dp.abstractFactory.Human;

public class MaleFactory implements HumanFactory {
    // 制造一个黑人男性
    public Human createBlackHuman() {
        return new MaleBlackHuman();
    }
    // 制造一个黄色男性
    public Human createYellowHuman() {
        return new MaleYellowHuman();
    }
    // 制造一个白色男性
    public Human createWhiteHuman() {
        return new MaleWhiteHuman();
    }
}
