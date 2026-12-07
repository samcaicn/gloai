package com.yunke.dispatcher.api.manager;
public class Scheduler {
    private static final int CORE_POOL_SIZE = 2;
    private static final long KEEP_ALIVE_SECONDS = 60;
    private static final int MAX_POOL_SIZE = 2;
    private static final int QUEUE_CAPACITY = 1000;
    private static final String TAG = "Scheduler";
    private static final String THREAD_NAME_PREFIX = "h-dispatchAsync-pool-";
    private static volatile java.util.concurrent.ThreadPoolExecutor sExecutor;
    static volatile android.os.Handler sHandlerCall;
    static volatile android.os.Handler sHandlerEvent;

    public Scheduler()
    {
        return;
    }

    public static void clearQueue()
    {
        if (com.yunke.dispatcher.api.manager.Scheduler.sExecutor != null) {
            String v0_5 = com.yunke.dispatcher.api.manager.Scheduler.sExecutor.getQueue().size();
            com.yunke.dispatcher.api.manager.Scheduler.sExecutor.getQueue().clear();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("clearQueue size: ");
            v2_2.append(v0_5);
            com.yunke.dispatcher.api.AssistLog.info("Scheduler", v2_2.toString());
            return;
        } else {
            com.yunke.dispatcher.api.AssistLog.info("Scheduler", "clearQueue executor is null");
            return;
        }
    }

    private static java.util.concurrent.ThreadPoolExecutor createExecutor()
    {
        java.util.concurrent.ThreadPoolExecutor v0_1 = new java.util.concurrent.ThreadPoolExecutor(2, 2, 60, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.ArrayBlockingQueue(1000), new com.yunke.dispatcher.api.manager.Scheduler$DispatchThreadFactory(0), new java.util.concurrent.ThreadPoolExecutor$DiscardPolicy());
        v0_1.allowCoreThreadTimeOut(1);
        return v0_1;
    }

    public static android.os.Handler getCallHandler()
    {
        if (com.yunke.dispatcher.api.manager.Scheduler.sHandlerCall == null) {
            if (com.yunke.dispatcher.api.manager.Scheduler.sHandlerCall == null) {
                android.os.Looper v1_5 = new android.os.HandlerThread("h-dispatchAsync-sHandlerCall");
                v1_5.start();
                com.yunke.dispatcher.api.manager.Scheduler.sHandlerCall = new android.os.Handler(v1_5.getLooper());
                return com.yunke.dispatcher.api.manager.Scheduler.sHandlerCall;
            } else {
                return com.yunke.dispatcher.api.manager.Scheduler.sHandlerCall;
            }
        } else {
            return com.yunke.dispatcher.api.manager.Scheduler.sHandlerCall;
        }
    }

    public static android.os.Handler getEventHandler()
    {
        if (com.yunke.dispatcher.api.manager.Scheduler.sHandlerEvent == null) {
            if (com.yunke.dispatcher.api.manager.Scheduler.sHandlerEvent == null) {
                android.os.Looper v1_5 = new android.os.HandlerThread("h-dispatchAsync-sHandlerEvent");
                v1_5.start();
                com.yunke.dispatcher.api.manager.Scheduler.sHandlerEvent = new android.os.Handler(v1_5.getLooper());
                return com.yunke.dispatcher.api.manager.Scheduler.sHandlerEvent;
            } else {
                return com.yunke.dispatcher.api.manager.Scheduler.sHandlerEvent;
            }
        } else {
            return com.yunke.dispatcher.api.manager.Scheduler.sHandlerEvent;
        }
    }

    public static java.util.concurrent.ExecutorService getExecutor()
    {
        if (com.yunke.dispatcher.api.manager.Scheduler.sExecutor == null) {
            if (com.yunke.dispatcher.api.manager.Scheduler.sExecutor == null) {
                com.yunke.dispatcher.api.manager.Scheduler.sExecutor = com.yunke.dispatcher.api.manager.Scheduler.createExecutor();
                return com.yunke.dispatcher.api.manager.Scheduler.sExecutor;
            } else {
                return com.yunke.dispatcher.api.manager.Scheduler.sExecutor;
            }
        } else {
            return com.yunke.dispatcher.api.manager.Scheduler.sExecutor;
        }
    }
}
