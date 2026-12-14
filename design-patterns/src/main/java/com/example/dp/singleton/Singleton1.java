package com.example.dp.singleton;
/**
 * 线程安全的单例模式，懒汉式，同步方法
 */
public class Singleton1 {
    private static Singleton1 instance = null;
    private Singleton1() {
    }
    public static synchronized Singleton1 getInstance() {
        if (instance == null) {
            instance = new Singleton1();
        }
        return instance;
    }
}
