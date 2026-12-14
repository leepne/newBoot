package com.example.dp.singleton;

/**
 * 有上限的多利模式
 */
public class Minister1 {
    public static void main(String[] args) {
        // 定义5个大臣
        int ministerCount = 5;
        for(int i = 0; i < ministerCount; i++) {
            Emperor1 emperor = Emperor1.getInstance();
            System.out.println("第" + (i+1) + "个大臣参拜的是：");
            emperor.say();
        }
    }
}
