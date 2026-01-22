package com.lyzdfintech.method;

public class MethodDemo {

    public static void main(String[] args) {
        //  调用方法
        System.out.println(getSum(10, 20));
    }

    // 定义一个方法，求两个整数的和
    public static int getSum(int a, int b) {
        return a + b;
    }

    // 需求：打印3行hello world，不需要参数，也不需要返回值
    public static void print() {
        System.out.println("hello world");
        System.out.println("hello world");
        System.out.println("hello world");
    }
}
