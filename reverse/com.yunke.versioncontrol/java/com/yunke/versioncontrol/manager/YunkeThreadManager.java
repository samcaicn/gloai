package com.yunke.versioncontrol.manager;
public class YunkeThreadManager {
    private static final Object LOCK = None;
    private static final int MAX_CONCURRENT_TASKS = 20;
    private static final String TAG = "YunkeThreadManager";
    private static volatile com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool mSingleDataThreadPool;
    private static volatile com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool mSingleDbThreadPool;
    private static volatile com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool mThreadPool;
    private static final java.util.concurrent.atomic.AtomicInteger taskCounter;

    static YunkeThreadManager()
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.LOCK = new Object();
        com.yunke.versioncontrol.manager.YunkeThreadManager.taskCounter = new java.util.concurrent.atomic.AtomicInteger(0);
        return;
    }

    public YunkeThreadManager()
    {
        return;
    }

    public static synthetic String access$100()
    {
        return com.yunke.versioncontrol.manager.YunkeThreadManager.TAG;
    }

    public static synthetic boolean access$200()
    {
        return com.yunke.versioncontrol.manager.YunkeThreadManager.isMemoryLow();
    }

    public static synthetic java.util.concurrent.atomic.AtomicInteger access$300()
    {
        return com.yunke.versioncontrol.manager.YunkeThreadManager.taskCounter;
    }

    public static void forceGC()
    {
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.manager.YunkeThreadManager.TAG, "Forcing garbage collection");
        System.gc();
        return;
    }

    public static int getCurrentTaskCount()
    {
        return com.yunke.versioncontrol.manager.YunkeThreadManager.taskCounter.get();
    }

    public static String getMemoryInfo()
    {
        String v0_0 = Runtime.getRuntime();
        String v1_3 = v0_0.maxMemory();
        double v3_3 = v0_0.totalMemory();
        Long v5_3 = v0_0.freeMemory();
        double v3_4 = (v3_3 - v5_3);
        long v7 = 1024;
        return String.format("Memory - Used: %dMB, Free: %dMB, Max: %dMB, Usage: %.1f%%", new Object[] {Long.valueOf(((v3_4 / 1024) / 1024)), Long.valueOf(((v5_3 / v7) / v7)), Long.valueOf(((v1_3 / v7) / v7)), Double.valueOf(((((double) v3_4) / ((double) v1_3)) * 4636737291354636288))}));
    }

    public static com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool getSingleDataThreadPool()
    {
        if (com.yunke.versioncontrol.manager.YunkeThreadManager.mSingleDataThreadPool == null) {
            if (com.yunke.versioncontrol.manager.YunkeThreadManager.mSingleDataThreadPool == null) {
                com.yunke.versioncontrol.manager.YunkeThreadManager.mSingleDataThreadPool = new com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool(1, 1, 30, 0);
            }
        }
        return com.yunke.versioncontrol.manager.YunkeThreadManager.mSingleDataThreadPool;
    }

    public static com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool getSingleDbThreadPool()
    {
        if (com.yunke.versioncontrol.manager.YunkeThreadManager.mSingleDbThreadPool == null) {
            if (com.yunke.versioncontrol.manager.YunkeThreadManager.mSingleDbThreadPool == null) {
                com.yunke.versioncontrol.manager.YunkeThreadManager.mSingleDbThreadPool = new com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool(1, 1, 30, 0);
            }
        }
        return com.yunke.versioncontrol.manager.YunkeThreadManager.mSingleDbThreadPool;
    }

    public static com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool getThreadPool()
    {
        if (com.yunke.versioncontrol.manager.YunkeThreadManager.mThreadPool == null) {
            if (com.yunke.versioncontrol.manager.YunkeThreadManager.mThreadPool == null) {
                int v3_0 = Runtime.getRuntime().availableProcessors();
                com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool v5_1 = new StringBuilder("cpu num:");
                v5_1.append(v3_0);
                v5_1.append(" threadNum: 4");
                com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.manager.YunkeThreadManager.TAG, v5_1.toString());
                com.yunke.versioncontrol.manager.YunkeThreadManager.mThreadPool = new com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool(4, 4, 30, 0);
            }
        }
        return com.yunke.versioncontrol.manager.YunkeThreadManager.mThreadPool;
    }

    private static boolean isMemoryLow()
    {
        int v0_0 = Runtime.getRuntime();
        if (((double) (v0_0.totalMemory() - v0_0.freeMemory())) <= (((double) v0_0.maxMemory()) * 4605380978949069210)) {
            return 0;
        } else {
            return 1;
        }
    }
}
