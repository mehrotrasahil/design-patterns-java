package singletonBreaking;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class SerializableCacheManager implements Serializable {
    private static final SerializableCacheManager instance = new SerializableCacheManager();

    private Map<String, String> map = new HashMap<>();

    private SerializableCacheManager() {
    }

    public static SerializableCacheManager getInstance() {
        return instance;
    }

    public void set(String key, String value) {
        map.put(key, value);
    }

    public void get(String key) {
        map.get(key);
    }

    // Add this block to protect it from serialization
    protected Object readResolve() {
        return instance;
    }
}
