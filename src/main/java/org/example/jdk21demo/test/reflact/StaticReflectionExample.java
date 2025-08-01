package org.example.jdk21demo.test.reflact;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

// 静态反射调用示例
public class StaticReflectionExample {
    public static void main(String[] args) throws Exception {
        // 1. 获取 Class 对象（编译时类型已知）
        Class<User> clazz = User.class;

        // 2. 获取构造函数并实例化
        Constructor<User> ctor = clazz.getConstructor(String.class, int.class);
        User user = ctor.newInstance("Alice", 30);

        // 3. 获取方法并调用
        Method hello = clazz.getMethod("sayHello");
        hello.invoke(user);
    }
}