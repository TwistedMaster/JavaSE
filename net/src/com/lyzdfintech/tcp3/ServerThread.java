package com.lyzdfintech.tcp3;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;

public class ServerThread extends Thread {

    private Socket socket;

    public ServerThread(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            InputStream is = socket.getInputStream();
            // 1.封装输入流
            DataInputStream dis = new DataInputStream(is);

            while (true) {
                String msg = dis.readUTF();
                // 2.输出数据
                System.out.println("接收到的msg是：" + msg);

                // 3.获取发送端的IP与端口
                System.out.println("发送端的IP:" + socket.getInetAddress().getHostAddress());
                System.out.println("发送端的端口:" + socket.getPort());
                System.out.println("=========");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
