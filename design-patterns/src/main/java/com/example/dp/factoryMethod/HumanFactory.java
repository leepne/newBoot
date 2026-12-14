package com.example.dp.factoryMethod;

public class HumanFactory extends AbstractHumanFactory {
    @Override
    public <T extends Human> T createHuman(Class<T> clazz) {
        // 定义一个生产的人种
        Human human = null;
        try {
            // 产生一个人种
            human = (T)Class.forName(clazz.getName()).newInstance();
        } catch (Exception e) {
            System.out.println("人种生成错误！");
            throw new RuntimeException(e);
        }
        return (T)human;
    }
}
