package com.lyzdfintech.tcp;

import java.io.DataOutputStream;
import java.io.OutputStream;
import java.net.Socket;

public class ClientDemo1 {
    public static void main(String[] args) throws Exception {
        // 目标：实现tcp通信的客户端，实现一发一收
        System.out.println("===客户端启动了===");
        // 1.创建客户端对象
        Socket socket = new Socket("127.0.0.1", 9999);

        // 2.获取输出流，发送数据
        OutputStream os = socket.getOutputStream();

        // 3.包装输出流
        DataOutputStream dos = new DataOutputStream(os);
        dos.writeInt(1);
        dos.writeUTF("hello,server");
        dos.writeBoolean(true);

        // 4.释放资源，关闭管道
        socket.close();
    }
}
