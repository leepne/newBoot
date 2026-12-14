package com.example.dp.abstractFactory;

import com.example.dp.abstractFactory.Human;

public interface HumanFactory {
    // 制造一个黄色人种
    public Human createYellowHuman();
    // 制造一个白色人种
    public Human createWhiteHuman();
    // 制造一个黑色人种
    public Human createBlackHuman();
}
