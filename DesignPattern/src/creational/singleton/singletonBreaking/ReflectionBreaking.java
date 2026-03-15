package singletonBreaking;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class ReflectionBreaking {
    public static void main(String[] args) {
        ReflectionConfigManager instance1 = ReflectionConfigManager.getInstance();

        try {
            Constructor<ReflectionConfigManager> constructor = ReflectionConfigManager.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            ReflectionConfigManager instance2 = constructor.newInstance();

            System.out.println(instance1.hashCode());
            System.out.println(instance2.hashCode());

        } catch (NoSuchMethodException | InstantiationException | IllegalAccessException | IllegalArgumentException
                | InvocationTargetException e) {
            e.printStackTrace();
        }

    }
}
