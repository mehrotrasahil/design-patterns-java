
public class MultithreadTest {
    public static void main(String[] args) {
        Runnable task = () -> {
            DoubleCheckedLockingConfigManager configManager = DoubleCheckedLockingConfigManager
                    .getDoubleLockingInstance();
            System.out.println(Thread.currentThread().getName() + " --> " + configManager.hashCode());
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);
        Thread t4 = new Thread(task);

        t1.start();
        t2.start();
        t3.start();
        t4.start();

    }
}
