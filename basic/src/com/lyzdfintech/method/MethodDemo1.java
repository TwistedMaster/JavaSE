package com.lyzdfintech.method;

public class MethodDemo1 {

    public static void main(String[] args) {
        // 目标：认识方法重载
    }

    // 定义一个方法，打印一个整数
    public static void print(int a) {
        System.out.println(a);
    }

    // 方法重载
    public static void print(String a) {
        System.out.println(a);
    }

    // 方法重载2
    public static void print(double a) {
        System.out.println(a);
    }
}
