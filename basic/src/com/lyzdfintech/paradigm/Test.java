package com.lyzdfintech.paradigm;

public class Test {
    public static void main(String[] args) {
        MyArrayList<String> myArrayList = new MyArrayList<>();

        myArrayList.add("hello");
        myArrayList.add("world");
        myArrayList.add("java");

        System.out.println(myArrayList.remove("hello"));

        System.out.println(myArrayList);

    }
}
