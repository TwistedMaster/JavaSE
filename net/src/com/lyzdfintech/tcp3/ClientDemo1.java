package com.lyzdfintech.tcp3;

import java.io.DataOutputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

public class ClientDemo1 {
    public static void main(String[] args) throws Exception {
        // 目标：实现tcp通信的客户端，实现多发多收
        System.out.println("===客户端启动了===");
        // 1.创建客户端对象
        Socket socket = new Socket("127.0.0.1", 9999);

        // 2.获取输出流，发送数据
        OutputStream os = socket.getOutputStream();

        // 3.包装输出流
        DataOutputStream dos = new DataOutputStream(os);

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入：");
            String msg = sc.nextLine();
            if ("exit".equals(msg)) {
                System.out.println("退出成功");
                dos.close();
                socket.close();
                break;
            }
            dos.writeUTF(msg);
            dos.flush();
        }
    }
}
