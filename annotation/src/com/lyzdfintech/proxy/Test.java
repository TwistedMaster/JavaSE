package com.lyzdfintech.proxy;

public class Test {
    public static void main(String[] args) {
        // 目标：学习使用动态代理
        Star star = new Star("刘德华");

        StarService proxy = ProxyUtil.getProxy(star);

        proxy.sing("恭喜发财");

        System.out.println(proxy.dance());
    }
}
