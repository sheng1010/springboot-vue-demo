package com.example.demo.utils;

public class ThreadLocalUtil {

    // 存放当前线程的数据
    private static final ThreadLocal<Object> THREAD_LOCAL = new ThreadLocal<>();

    /**
     * 设置当前线程的数据
     */
    public static void set(Object value) {
        THREAD_LOCAL.set(value);
    }

    /**
     * 获取当前线程的数据
     */
    public static Object get() {
        return THREAD_LOCAL.get();
    }

    /**
     * 删除当前线程的数据（必须调用！）
     */
    public static void remove() {
        THREAD_LOCAL.remove();
    }
}

