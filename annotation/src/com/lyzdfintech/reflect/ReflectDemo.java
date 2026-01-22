package com.lyzdfintech.reflect;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class ReflectDemo {
    public static void main(String[] args) throws Exception {
        // 目标：使用反射暴力解除封装
        List<String> list = new ArrayList<>();
        list.add("张三");
        list.add("里斯");
        list.add("lisi");
        list.add("王五");

        Class c = list.getClass();
        Method add = c.getMethod("add", Object.class);
        add.invoke(list, 1);
        add.invoke(list,true);
        add.invoke(list,3.14);
        System.out.println(list);
    }
}
