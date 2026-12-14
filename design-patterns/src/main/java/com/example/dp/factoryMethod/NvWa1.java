package com.example.dp.factoryMethod;

public class NvWa1 {
    public static void main(String[] args) {
        // 女娲第一次造人，火候不足，产生了白人
        System.out.println("———造出的第一批人是白色人种——");
        Human whiteHuman = HumanFactory1.createHuman(WhiteHuman.class);
        whiteHuman.getColor();
        whiteHuman.talk();
        // 女娲第二次造人，火候过足，产生了黑色人种
        System.out.println("———造出的第二批人是黑色人种——");
        Human blackHuman = HumanFactory1.createHuman(BlackHuman.class);
        blackHuman.getColor();
        blackHuman.talk();
        // 女娲第三次造人，火候刚刚好，产生了黄色人种
        System.out.println("———造出的第三批人是黄色人种——");
        Human yellowHuman = HumanFactory1.createHuman(YellowHuman.class);
        yellowHuman.getColor();
        yellowHuman.talk();
    }
}
