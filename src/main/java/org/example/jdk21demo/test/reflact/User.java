package org.example.jdk21demo.test.reflact;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

// 假设有一个普通的 POJO：
public class User {
    private String name;
    private int age;
    public User() {}
    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public void sayHello() {
        System.out.println("Hello, " + name + "，今年 " + age + " 岁");
    }
}


