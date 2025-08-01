package org.example.jdk21demo.test.reflact;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

// 假设同样有上面的 User 类，这里从外部配置读取要加载的类名
public class DynamicReflectionExample {
    public static void main(String[] args) throws Exception {
        // 1. 从配置或输入中获取类名（运行时才能确定）
        String className = "com.example.User";  // 假设这个来自配置文件

        // 2. 动态加载 Class
        Class<?> clazz = Class.forName(className);

        // 3. 动态获取构造器并创建实例
        Constructor<?> ctor = clazz.getConstructor(String.class, int.class);
        Object instance = ctor.newInstance("Bob", 25);

        // 4. 动态调用方法
        Method method = clazz.getMethod("sayHello");
        method.invoke(instance);
    }
}
