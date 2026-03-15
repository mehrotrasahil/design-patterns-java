
public class SynchronizedSingletonMetricsCollector {
    private static SynchronizedSingletonMetricsCollector instance;

    private int requestCounter = 0;

    private SynchronizedSingletonMetricsCollector() {
    }

    public static synchronized SynchronizedSingletonMetricsCollector getsynchronizedInstance() {
        if (instance == null) {
            instance = new SynchronizedSingletonMetricsCollector();
        }
        return instance;
    }

    public void recordRequest() {
        requestCounter++;
    }

    public int getRecordCount() {
        return requestCounter;
    }
}
