package com.lyzdfintech.method;

public class MethodDemo2 {

    public static void main(String[] args) {
        // 目标：掌握在一个没有返回值的方法中，返回
    }

    // 需求：定义一个除数的方法
    public static void div(int a, int b) {
        if (b == 0)
            return;
        System.out.println(a / b);
    }
}
