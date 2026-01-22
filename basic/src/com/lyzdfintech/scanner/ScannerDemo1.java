package com.lyzdfintech.scanner;

import java.util.Scanner;

public class ScannerDemo1 {
    public static void main(String[] args) {
        show();
    }

    // 需求：写一个方法，让用户可以在键盘输入自己的名字跟年龄
    public static void show() {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入名字：");
        String name = sc.next();
        System.out.println("名字是：" + name);
        System.out.println("请输入年龄：");
        int age = sc.nextInt();
        System.out.println("年龄是：" + age);
    }
}
