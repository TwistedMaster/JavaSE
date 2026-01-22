package com.lyzdfintech.paradigm;

import java.util.ArrayList;

public class MyArrayList<E> {

    private ArrayList<E> list = new ArrayList<>();

    public boolean add(E e) {
        list.add(e);
        return true;
    }

    public String toString() {
        return list.toString();
    }

    public boolean remove(E e) {
        return list.remove(e);
    }
}
