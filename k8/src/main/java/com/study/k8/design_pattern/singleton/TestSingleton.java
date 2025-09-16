package com.study.k8.design_pattern.singleton;

import java.io.Serializable;

public final class TestSingleton implements Serializable, Cloneable {

    private static final TestSingleton instance;

    static {
        System.out.println("Static initiallized");
        instance = new TestSingleton();
    }

    private TestSingleton() {
        // Prevent instantiation via reflection
        if (instance != null) {
            throw new RuntimeException("Use getInstance() method");
        }
    }

    public static TestSingleton getInstance() {
        return instance;
    }

    // Prevent cloning
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Cloning not allowed");
    }

    // Prevent new instance via deserialization
    protected Object readResolve() {
        return instance;
    }
}
