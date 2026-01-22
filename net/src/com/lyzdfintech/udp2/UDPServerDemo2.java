package com.lyzdfintech.udp2;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class UDPServerDemo2 {
    public static void main(String[] args) throws Exception {
        // 目标：完成UDP通信一发一送，服务端开发
        System.out.println("===服务端启动了===");
        // 1.创建接收端对象，注册端口
        DatagramSocket socket = new DatagramSocket(8081);

        // 2.创建一个数据包对象负责接收数据
        byte[] buf = new byte[1024 * 64];
        DatagramPacket packet = new DatagramPacket(buf, buf.length);

        while (true) {
            // 3.接收数据，将数据封装到数据包对象的字节数组中去
            socket.receive(packet);

            // 4.将接收到的数据打印出来
            int length = packet.getLength();
            String s = new String(buf, 0, length);
            System.out.println("服务端收到：" + s);

            // 5.获取发送端的IP以及端口
            String address = packet.getAddress().getHostAddress();
            int port = packet.getPort();
            System.out.println("发送端的IP：" + address + "，端口：" + port);
            System.out.println("=========");
        }
    }
}
