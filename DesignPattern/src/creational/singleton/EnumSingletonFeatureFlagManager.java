
import java.util.HashMap;
import java.util.Map;

public enum EnumSingletonFeatureFlagManager {
    INSTANCE;

    private Map<String, Boolean> featureFlag = new HashMap<>();

    EnumSingletonFeatureFlagManager() {
        featureFlag.put("NEW_CHECKOUT", true);
        featureFlag.put("LOGGING_ENABLED", true);
        featureFlag.put("CACHE_DISABLED", false);
    }

    public boolean isEnabled(String feaString) {
        return featureFlag.getOrDefault(feaString, false);
    }
}
