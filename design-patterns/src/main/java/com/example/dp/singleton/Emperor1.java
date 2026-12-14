package com.example.dp.singleton;

import java.util.ArrayList;
import java.util.Random;

public class Emperor1 {
    // 设置最大实例数量
    private static int maxNum = 2;
    // 每个皇帝都有名字
    private static ArrayList<String> nameList = new ArrayList<String>();
    // 定义一个列表，容纳所有皇帝实例
    private static ArrayList<Emperor1> emperorList = new ArrayList<Emperor1>();
    // 当前皇帝序号
    private static int countNumOfEmperor = 0;
    static {
        for (int i = 0; i < maxNum; i++) {
            emperorList.add(new Emperor1("皇帝" + i));
        }
    }
    private Emperor1() {
    }
    // 传入皇帝名字，建立一个皇帝实例
    private Emperor1(String name) {
        nameList.add(name);
    }
    public static Emperor1 getInstance() {
        Random random = new Random();
        // 随机选择一个皇帝
        countNumOfEmperor = random.nextInt(maxNum);
        return emperorList.get(countNumOfEmperor);
    }
    public static void say() {
        System.out.println(nameList.get(countNumOfEmperor));
    }
}
