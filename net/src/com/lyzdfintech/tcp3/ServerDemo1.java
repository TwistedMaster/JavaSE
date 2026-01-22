package com.lyzdfintech.tcp3;

import java.net.ServerSocket;
import java.net.Socket;

public class ServerDemo1 {
    public static void main(String[] args) throws Exception {
        // 目标：实现tcp通信的服务端开发，实现一个服务端接收多个客户端消息
        System.out.println("服务端启动了...");
        // 1.创建服务端对象
        ServerSocket ss = new ServerSocket(9999);

        // 2.调用accept方法阻塞式等待连接
        while (true) {
            Socket socket = ss.accept();
            new ServerThread(socket).start();
        }
    }
}
