package com.lyzdfintech.type;

public class TypeDemo1 {

    public static void main(String[] args) {
        // 目标：认识自动类型转换，强制类型转换
        byte a = 10;
        print1(a); // 自动类型转换
        print2(a); // 自动类型转换
        System.out.println("====================");
        int i = 20;
        // 强制类型转换
        byte j = (byte) i;
        print3(j);

    }

    public static void print1(int b) {
        System.out.println(b);
    }

    public static void print2(double c) {
        System.out.println(c);
    }

    public static void print3(byte d) {
        System.out.println(d);
    }
}
