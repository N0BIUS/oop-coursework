package lab2;

import java.lang.reflect.Method;

public class Invoker {

    public static void invoke(Object target) throws Exception {
        for (Method m : target.getClass().getDeclaredMethods()) {
            if (!m.isAnnotationPresent(Repeat.class)) continue;

            int n = m.getAnnotation(Repeat.class).value();
            m.setAccessible(true);

            Object[] args = new Object[m.getParameterCount()];
            Class<?>[] types = m.getParameterTypes();
            for (int i = 0; i < types.length; i++) {
                args[i] = defaultValue(types[i]);
            }

            for (int i = 0; i < n; i++) {
                m.invoke(target, args);
            }
        }
    }

    private static Object defaultValue(Class<?> t) {
    if (t == int.class || t == Integer.class) return 0;
    if (t == long.class || t == Long.class) return 0L;
    if (t == double.class || t == Double.class) return 0.0;
    if (t == float.class || t == Float.class) return 0.0f;
    if (t == boolean.class || t == Boolean.class) return false;
    if (t == char.class || t == Character.class) return '\0';
    if (t == byte.class || t == Byte.class) return (byte) 0;
    if (t == short.class || t == Short.class) return (short) 0;
    if (t == String.class) return "";

    try {
        return t.getDeclaredConstructor().newInstance();
    } catch (NoSuchMethodException ignored) {
    } catch (Exception e) {
        throw new IllegalStateException("Cannot create value for type " + t.getName(), e);
    }

    try {
        java.lang.reflect.Constructor<?> ctor = t.getDeclaredConstructors()[0];
        ctor.setAccessible(true);
        Class<?>[] paramTypes = ctor.getParameterTypes();
        Object[] args = new Object[paramTypes.length];
        for (int i = 0; i < paramTypes.length; i++) {
            args[i] = defaultValue(paramTypes[i]);
        }
        return ctor.newInstance(args);
    } catch (Exception e) {
        throw new IllegalStateException("Cannot create value for type " + t.getName(), e);
    }
}
}