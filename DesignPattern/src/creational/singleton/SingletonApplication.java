
public class SingletonApplication {
    public static void main(String[] args) {

        // Logger
        EagerSingletonLogger logger = EagerSingletonLogger.getEagerInstace();
        logger.log("Application Started");

        // Cache manager
        LazySingletonCachemanager cache = LazySingletonCachemanager.getLazyInstance();
        cache.put("User1", "Sahil");
        cache.put("User2", "chaitanya");
        System.out.println("cache value: " + cache.get("User1"));
        System.out.println("cache value: " + cache.get("User2"));

        // Metric counter
        SynchronizedSingletonMetricsCollector counter = SynchronizedSingletonMetricsCollector.getsynchronizedInstance();
        counter.recordRequest();
        counter.recordRequest();
        System.out.println("Request Count: " + counter.getRecordCount());

        // Config manager
        DoubleCheckedLockingConfigManager config = DoubleCheckedLockingConfigManager.getDoubleLockingInstance();
        System.out.println("Config value : " + config.getValue("db.url"));

        //
        boolean feature = EnumSingletonFeatureFlagManager.INSTANCE.isEnabled("LOGGING_ENABLED");
        System.out.println("New Checkout Enabled: " + feature);

    }
}
