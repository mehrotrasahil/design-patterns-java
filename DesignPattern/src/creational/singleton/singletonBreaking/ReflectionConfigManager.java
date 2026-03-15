package singletonBreaking;

public class ReflectionConfigManager {

    // To prevent from reflection add this flag
    private static boolean isInstanceCreated = false;

    private static ReflectionConfigManager instance = new ReflectionConfigManager();

    private ReflectionConfigManager() {
        // And add this block for the same
        /*
         * -----------------------------------------------------------------------------
         */
        if (isInstanceCreated) {
            throw new RuntimeException("Use getInstance() methid: ");
        }
        isInstanceCreated = true;
        /*
         * -----------------------------------------------------------------------------
         */

        System.out.println("Instance created: ");
    }

    public static ReflectionConfigManager getInstance() {
        return instance;
    }
}
