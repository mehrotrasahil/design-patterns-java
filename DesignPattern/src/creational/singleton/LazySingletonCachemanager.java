
import java.util.HashMap;
import java.util.Map;

public class LazySingletonCachemanager {
    private static LazySingletonCachemanager instance;

    private Map<String, String> cache = new HashMap<>();

    private LazySingletonCachemanager() {
        System.out.println("Cache manager created");
    }

    public static LazySingletonCachemanager getLazyInstance() {
        if (instance == null) {
            instance = new LazySingletonCachemanager();
        }
        return instance;
    }

    public void put(String key, String value) {
        cache.put(key, value);
    }

    public String get(String key) {
        return cache.get(key);
    }
}
