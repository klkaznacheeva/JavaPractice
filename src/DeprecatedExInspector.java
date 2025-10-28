import java.lang.reflect.Method;

public class DeprecatedExInspector {

    public static void inspect(Class<?> clazz) {
        if (clazz.isAnnotationPresent(DeprecatedEx.class)) {
            DeprecatedEx ann = clazz.getAnnotation(DeprecatedEx.class);
            System.out.printf("! класс '%s' устарел – альтернатива: '%s'%n",
                    clazz.getSimpleName(), ann.message());
        }

        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(DeprecatedEx.class)) {
                DeprecatedEx ann = method.getAnnotation(DeprecatedEx.class);
                System.out.printf("! метод '%s' устарел – альтернатива: '%s'%n",
                        method.getName(), ann.message());
            }
        }
    }
}
