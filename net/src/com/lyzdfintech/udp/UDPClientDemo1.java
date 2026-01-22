package com.lyzdfintech.udp;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPClientDemo1 {
    public static void main(String[] args) throws Exception {
        // 目标：完成UDP通信一发一收，客户端开发
        System.out.println("===客户端启动了===");
        // 1.创建发送端对象
        DatagramSocket socket = new DatagramSocket();

        // 2.创建数据包对象封装要发送的数据
        byte[] data = "hello,UDP".getBytes();

        /**
         * 参数1：数据
         * 参数2：数据长度
         * 参数3：指定发送的目标地址
         * 参数4：指定端口号
         */
        DatagramPacket packet = new DatagramPacket(data, data.length, InetAddress.getLocalHost(), 8081);

        // 3.发送数据
        socket.send(packet);

        // 4.关闭发送端
        socket.close();
    }
}
