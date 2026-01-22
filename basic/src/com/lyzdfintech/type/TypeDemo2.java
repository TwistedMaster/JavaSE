package com.lyzdfintech.type;

public class TypeDemo2 {
    public static void main(String[] args) {
        // 目标：理解表达式的自动类型提升

    }

    // 需求：接收各种类型的数据运算
    public static double calc1(int a, int b, double c, char r) {
        // 表达式的最终结果类型是由最高类型决定的
        return a + b + c + r;
    }

    public static int calc2(byte a, byte b) {
        // byte short char 在运算时会直接提升为int运算
        return a + b;
    }
}
