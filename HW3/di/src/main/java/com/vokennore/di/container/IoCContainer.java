package com.vokennore.di.container;

import org.reflections.Reflections;
import com.vokennore.di.annotation.Autowire;
import com.vokennore.di.annotation.Component;
import com.vokennore.di.annotation.Value;

import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public final class IoCContainer {

    private static final Map<Class<?>, Object> beans = new HashMap<>();
    private static final Properties properties = new Properties();
    private static Set<Class<?>> componentClasses = new HashSet<>();
    private static boolean initialized = false;

    private IoCContainer() {
    }

    public static synchronized void init(String basePackage) {
        if (initialized) {
            return;
        }

        try (InputStream is = IoCContainer.class.getClassLoader().getResourceAsStream("application.properties")) {
            properties.load(is);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        Reflections reflections = new Reflections(basePackage);
        componentClasses = reflections.getTypesAnnotatedWith(Component.class);

        for (Class<?> clazz : componentClasses) {
            getBeanInternal(clazz);
        }

        initialized = true;
    }

    @SuppressWarnings("unchecked")
    public static <T> T getBean(Class<T> type) {
        if (beans.containsKey(type)) {
            return (T) beans.get(type);
        }
        for (Map.Entry<Class<?>, Object> entry : beans.entrySet()) {
            if (type.isAssignableFrom(entry.getKey())) {
                return (T) entry.getValue();
            }
        }
        throw new RuntimeException("Bean not founded: " + type.getName());
    }

    private static Object getBeanInternal(Class<?> clazz) {
        if (beans.containsKey(clazz)) {
            return beans.get(clazz);
        }

        Object instance = createInstance(clazz);
        beans.put(clazz, instance);

        injectFields(instance, clazz);
        injectSetters(instance, clazz);

        return instance;
    }

    private static Object createInstance(Class<?> clazz) {
        try {
            for (Constructor<?> constructor : clazz.getDeclaredConstructors()) {
                if (constructor.isAnnotationPresent(Autowire.class)) {
                    Class<?>[] paramTypes = constructor.getParameterTypes();
                    Object[] args = new Object[paramTypes.length];
                    for (int i = 0; i < paramTypes.length; i++) {
                        args[i] = resolveDependency(paramTypes[i]);
                    }
                    constructor.setAccessible(true);
                    return constructor.newInstance(args);
                }
            }
            Constructor<?> defaultConstructor = clazz.getDeclaredConstructor();
            defaultConstructor.setAccessible(true);
            return defaultConstructor.newInstance();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static void injectFields(Object instance, Class<?> clazz) {
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            try {
                if (field.isAnnotationPresent(Value.class)) {
                    String key = field.getAnnotation(Value.class).value();
                    String value = properties.getProperty(key);
                    field.set(instance, value);
                } else if (field.isAnnotationPresent(Autowire.class)) {
                    field.set(instance, resolveDependency(field.getType()));
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    private static void injectSetters(Object instance, Class<?> clazz) {
        for (Method method : clazz.getDeclaredMethods()) {
            if (!method.isAnnotationPresent(Autowire.class)) {
                continue;
            }
            try {
                Object dependency = resolveDependency(method.getParameterTypes()[0]);
                method.setAccessible(true);
                method.invoke(instance, dependency);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    private static Object resolveDependency(Class<?> type) {
        if (beans.containsKey(type)) {
            return beans.get(type);
        }
        if (type.isAnnotationPresent(Component.class)) {
            return getBeanInternal(type);
        }
        for (Class<?> candidate : componentClasses) {
            if (type.isAssignableFrom(candidate)) {
                return getBeanInternal(candidate);
            }
        }
        throw new RuntimeException("Realization not founded for " + type.getName());
    }
}
