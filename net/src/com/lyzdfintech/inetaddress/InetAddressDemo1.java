package com.lyzdfintech.inetaddress;

import java.net.InetAddress;

public class InetAddressDemo1 {
    public static void main(String[] args) {
        // 目标：认识InetAddress类，获取本机IP对象或对方IP对象
        InetAddress localHost = null;
        try {
            localHost = InetAddress.getLocalHost();
            System.out.println(localHost.getHostAddress());
            System.out.println(localHost.getHostName());

            // 获取对方的IP对象
            InetAddress byName = InetAddress.getByName("www.baidu.com");
            System.out.println(byName.getHostAddress());
            System.out.println(byName.getHostName());

            System.out.println(byName.isReachable(5000));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
