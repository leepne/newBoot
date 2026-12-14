package com.example.dp.factoryMethod;

/**
 * 简单工程模式
 */
public class HumanFactory1 {

    public static  <T extends Human> T createHuman(Class<T> clazz) {
        // 定义一个生产的人种
        Human human = null;
        try {
            // 产生一个人种
            human = (Human)Class.forName(clazz.getName()).newInstance();
        } catch (Exception e) {
            System.out.println("人种生成错误！");
        }
        return (T)human;
    }
}
