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
        if (t == int.class) return 1;
        if (t == double.class) return 1.5;
        if (t == boolean.class) return true;
        if (t == String.class) return "x";
        return null; // сюда не попадём, если в Target только эти типы
    }
}