
public class EagerSingletonLogger {
    private static final EagerSingletonLogger instance = new EagerSingletonLogger();

    private EagerSingletonLogger() {
        System.out.println("Logger initialization...");
    }

    public static EagerSingletonLogger getEagerInstace() {
        return instance;
    }

    public void log(String message) {
        System.out.println(" [Log] " + message);
    }
}
