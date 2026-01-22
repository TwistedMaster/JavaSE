package com.lyzdfintech.annotation;

import java.lang.reflect.Method;

public class AnnotationDemo {
    public static void main(String[] args) throws Exception {
        // 目标：学习使用注解的应用场景，自定义注解
        AnnotationDemo ad = new AnnotationDemo();
        // 1.获取类对象
        Class c = AnnotationDemo.class;
        // 2.获取方法对象
        Method[] methods = c.getMethods();
        // 3.循环遍历方法，获取方法上的注解
        for (Method method : methods) {
            if (method.isAnnotationPresent(MyTest.class)) {
                // 拿到方法上的注解
                MyTest myTest = method.getDeclaredAnnotation(MyTest.class);
                int count = myTest.count();
                for (int i = 0; i < count; i++) {
                    method.invoke(ad);
                }
            }
        }
    }

    @MyTest
    public void test1() {
        System.out.println("test1");
    }

    public void test2() {
        System.out.println("test2");
    }

    public void test3() {
        System.out.println("test3");
    }

    @MyTest(count = 2)
    public void test4() {
        System.out.println("test4");
    }
}
