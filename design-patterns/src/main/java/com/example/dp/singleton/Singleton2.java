package com.example.dp.singleton;
/**
 * 线程安全的单例模式，饿汉式
 */
public class Singleton2 {
    private static final Singleton2 singleton2 = new Singleton2();
    // 设置私有限制产生多个对象
    private Singleton2() {
    }
    // 通过该方法获取对象
    public static Singleton2 getSingleton2() {
        return singleton2;
    }

    public static void doSomething() {
        System.out.println("Doing something...");
    }

    public static void main(String[] args) {
        Singleton2 singleton2 = Singleton2.getSingleton2();
        singleton2.doSomething();
    }
}
