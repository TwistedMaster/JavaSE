package com.lyzdfintech.tcp2;

import java.io.DataInputStream;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerDemo1 {
    public static void main(String[] args) throws Exception {
        // 目标：实现tcp通信的服务端开发，实现多发多收
        System.out.println("服务端启动了...");
        // 1.创建服务端对象
        ServerSocket ss = new ServerSocket(9999);

        // 2.调用accept方法阻塞式等待连接
        Socket socket = ss.accept();

        // 3.获取输入流，接收数据
        InputStream is = socket.getInputStream();

        // 4.封装输入流
        DataInputStream dis = new DataInputStream(is);

        while (true) {
            String msg = dis.readUTF();
            // 5.输出数据
            System.out.println("接收到的msg是：" + msg);

            // 6.获取发送端的IP与端口
            System.out.println("发送端的IP:" + socket.getInetAddress().getHostAddress());
            System.out.println("发送端的端口:" + socket.getPort());
            System.out.println("=========");
        }
    }
}
