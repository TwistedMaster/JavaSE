package com.lyzdfintech.exception;

public class ExceptionDemo1 {
    public static void main(String[] args) {
        // 目标：学习建立运行时异常
        System.out.println("开始保存年龄");
        saveAge(100);
        System.out.println("保存年龄结束");
    }

    public static void saveAge(int age) {
        if (age < 0 || age > 200) {
            throw new IllegalRuntimeException("年龄不合法");
        }
        System.out.println("保存年龄成功");
    }
}
