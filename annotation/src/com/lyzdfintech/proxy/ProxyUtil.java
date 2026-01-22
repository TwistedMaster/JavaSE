package com.lyzdfintech.proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class ProxyUtil {

    public static StarService getProxy(Star s) {

        StarService proxy = (StarService) Proxy.newProxyInstance(ProxyUtil.class.getClassLoader(), s.getClass().getInterfaces(), new InvocationHandler() {
            @Override
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                String name = method.getName();
                if ("sing".equals(name)) {
                    System.out.println("准备话筒，收20万");
                } else if ("dance".equals(name)) {
                    System.out.println("准备场地，收10万");
                }
                Object result = method.invoke(s, args);
                return result;
            }
        });
        return proxy;
    }
}
