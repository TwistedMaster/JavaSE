package com.lyzdfintech.udp2;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class UDPClientDemo1 {
    public static void main(String[] args) throws Exception {
        // 目标：完成UDP通信多发多收，客户端开发
        System.out.println("===客户端启动了===");
        // 1.创建发送端对象
        DatagramSocket socket = new DatagramSocket();

        // 2.创建数据包对象封装要发送的数据
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请说：");
            String s = sc.nextLine();
            if ("exit".equals(s)) {
                System.out.println("客户端退出了");
                socket.close();
                break;
            }
            byte[] data = s.getBytes();
            DatagramPacket packet = new DatagramPacket(data, data.length, InetAddress.getLocalHost(), 8081);

            // 3.发送数据
            socket.send(packet);
        }

        // 4.关闭发送端
        socket.close();
    }
}
