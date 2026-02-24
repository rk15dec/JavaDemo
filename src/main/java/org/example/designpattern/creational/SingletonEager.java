package org.example.designpattern.creational;

public class SingletonEager {

    private static SingletonEager instance = new SingletonEager();

    private SingletonEager(){

    }

    public static SingletonEager getInstance(){
        return instance;
    }

    public static void main(String[] args) {
        SingletonEager obj1 = SingletonEager.getInstance();
        SingletonEager obj2 = SingletonEager.getInstance();

        System.out.println(obj1 == obj2); // true
    }
}
