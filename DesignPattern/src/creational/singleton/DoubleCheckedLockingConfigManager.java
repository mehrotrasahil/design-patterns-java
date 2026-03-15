
import java.util.HashMap;
import java.util.Map;

public class DoubleCheckedLockingConfigManager {
    private static volatile DoubleCheckedLockingConfigManager instance;

    private Map<String, String> config = new HashMap<>();

    private DoubleCheckedLockingConfigManager() {
        System.out.println("Config manager initialized...");

        config.put("db.url", "localhost:9090");
        config.put("db.username", "dvUser");
        config.put("db.password", "Werbd-jsh");
    }

    public static DoubleCheckedLockingConfigManager getDoubleLockingInstance() {
        if (instance == null) {
            synchronized (DoubleCheckedLockingConfigManager.class) {
                if (instance == null) {
                    instance = new DoubleCheckedLockingConfigManager();
                }
            }
        }
        return instance;
    }

    public String getValue(String key) {
        return config.get(key);
    }

}
