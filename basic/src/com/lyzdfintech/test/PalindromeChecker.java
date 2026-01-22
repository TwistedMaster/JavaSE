package com.lyzdfintech.test;


import java.util.Scanner;

public class PalindromeChecker {

    /**
     * 判断一个数是否是回文数
     *
     * @param number 待检测的正整数
     * @return 如果是回文数返回true，否则返回false
     * @throws IllegalArgumentException 如果不是正整数则抛出异常
     */
    public static boolean isPalindrome(int number) {
        // 参数校验：检查是否为正整数
        if (number <= 0) {
            throw new IllegalArgumentException("输入必须是正整数");
        }

        // 保存原始数字用于比较
        int originalNumber = number;

        // 反转数字
        int reversedNumber = 0;
        while (number > 0) {
            // 取出最后一位数字
            int digit = number % 10;
            // 构建反转后的数字
            reversedNumber = reversedNumber * 10 + digit;
            // 去掉最后一位数字
            number /= 10;
        }

        // 比较原数字与反转后的数字
        return originalNumber == reversedNumber;
    }

    // 测试方法
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入一个正整数：");
        String s = sc.nextLine();
        int number = Integer.parseInt(s);
        if (number < 0 || number > 2000000000) {
            System.out.println("输入的数字超出范围");
        }
        System.out.println(isPalindrome(number));

    }
}
