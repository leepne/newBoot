package com.example.dp.abstractFactory;

import com.example.dp.abstractFactory.Human;

public class NvWa {
    public static void main(String[] args) {
        // 声明造人工厂
        HumanFactory maleFactory = new MaleFactory();
        HumanFactory femaleFactory = new FemaleFactory();
        // 女娲第一次造人，火候不足，产生了白人
        System.out.println("———造一个白人男性——");
        Human whiteHuman = maleFactory.createWhiteHuman();
        whiteHuman.getSex();
        whiteHuman.getColor();
        whiteHuman.talk();

        System.out.println("———造一个白人女性——");
        Human whiteFemaleHuman = femaleFactory.createWhiteHuman();
        whiteFemaleHuman.getSex();
        whiteFemaleHuman.getColor();
        whiteFemaleHuman.talk();

        System.out.println("———造一个黑人男性——");
        Human blackHuman = maleFactory.createBlackHuman();
        blackHuman.getSex();
        blackHuman.getColor();
        blackHuman.talk();

        System.out.println("———造一个黑人女性——");
        Human blackFemaleHuman = femaleFactory.createBlackHuman();
        blackFemaleHuman.getSex();
        blackFemaleHuman.getColor();
        blackFemaleHuman.talk();

        System.out.println("———造一个黄色男性——");
        Human yellowHuman = maleFactory.createYellowHuman();
        yellowHuman.getSex();
        yellowHuman.getColor();
        yellowHuman.talk();

        System.out.println("———造一个黄色女性——");
        Human yellowFemaleHuman = femaleFactory.createYellowHuman();
        yellowFemaleHuman.getSex();
        yellowFemaleHuman.getColor();
        yellowFemaleHuman.talk();

    }
}
