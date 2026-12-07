package com.yunke.taskmanager;
public class TM {
    static final int GROUP_ID_RANGE = 4096;
    private static java.util.concurrent.atomic.AtomicInteger eventId;
    private static com.yunke.taskmanager.TMExecutor executor;
    private static java.util.concurrent.atomic.AtomicInteger groupId;
    private static com.yunke.taskmanager.TaskManager manager;

    static TM()
    {
        com.yunke.taskmanager.TM.manager = com.yunke.taskmanager.TaskManager.getInstance();
        com.yunke.taskmanager.TM.eventId = new java.util.concurrent.atomic.AtomicInteger(1342177280);
        com.yunke.taskmanager.TM.groupId = new java.util.concurrent.atomic.AtomicInteger(1);
        com.yunke.taskmanager.TM.executor = new com.yunke.taskmanager.TMExecutor();
        return;
    }

    public TM()
    {
        return;
    }

    public static void cancelTaskById(int p1)
    {
        com.yunke.taskmanager.TM.manager.cancelTask(p1);
        return;
    }

    public static void cancelTaskByToken(Object p1)
    {
        com.yunke.taskmanager.TM.manager.cancelTaskByToken(p1);
        return;
    }

    public static void crashIf(boolean p0, String p1)
    {
        if ((p0 != null) && (com.yunke.taskmanager.other.TMLog.isDebug())) {
            throw new IllegalStateException(p1);
        } else {
            return;
        }
    }

    public static com.yunke.taskmanager.struct.DataMaker createDataBuilder()
    {
        return new com.yunke.taskmanager.struct.DataMaker();
    }

    public static void enableObjectReuse(boolean p0)
    {
        com.yunke.taskmanager.pool.ObjectPool.enableDataPool(p0);
        return;
    }

    public static void executeAsyncNow(Runnable p1)
    {
        new com.yunke.taskmanager.RunnableTask(p1).executeAsyncNow();
        return;
    }

    public static varargs void executeParallel(int p1, com.yunke.taskmanager.Task[] p2)
    {
        com.yunke.taskmanager.TM.manager.executeParallel(p1, p2);
        return;
    }

    static int genEventIdbyGroup(int p1, int p2)
    {
        return (((p1 << 16) + 1073741824) + p2);
    }

    public static int genGroupId(Object p0)
    {
        return com.yunke.taskmanager.TaskRecorder.generateGroupId(p0);
    }

    public static short genGroupId()
    {
        return ((short) com.yunke.taskmanager.TM.groupId.incrementAndGet());
    }

    public static int genNewEventId()
    {
        return com.yunke.taskmanager.TM.eventId.incrementAndGet();
    }

    public static java.util.concurrent.Executor getExecutor()
    {
        return com.yunke.taskmanager.TM.executor;
    }

    public static android.os.Handler getMainHandler()
    {
        return com.yunke.taskmanager.TM.manager.getMainHandler();
    }

    public static android.os.Handler getWorkHandler()
    {
        return com.yunke.taskmanager.TM.manager.getWorkHandler();
    }

    public static boolean isFullLogEnabled()
    {
        return com.yunke.taskmanager.TM.manager.isFullLogEnabled();
    }

    public static boolean isTaskRegistered(int p1)
    {
        return com.yunke.taskmanager.TM.manager.isTaskRegistered(p1);
    }

    public static void needTaskAsync(int p1)
    {
        com.yunke.taskmanager.TM.manager.needTaskAsync(p1);
        return;
    }

    public static void needTaskSync(int p1)
    {
        com.yunke.taskmanager.TM.manager.needTaskSync(p1);
        return;
    }

    public static void needTaskSyncWithTimeout(int p1, int p2)
    {
        com.yunke.taskmanager.TM.manager.needTaskSyncWithTimeout(p1, p2);
        return;
    }

    public static void postAsync(Runnable p1)
    {
        new com.yunke.taskmanager.RunnableTask(p1).postAsync();
        return;
    }

    public static void postAsyncDelay(Runnable p1, int p2)
    {
        new com.yunke.taskmanager.RunnableTask(p1).postAsyncDelay(p2);
        return;
    }

    public static void postSerial(Runnable p1, String p2)
    {
        if (p1 != null) {
            new com.yunke.taskmanager.RunnableTask(p1).postSerial(p2);
        }
        return;
    }

    public static void postUI(Runnable p1)
    {
        new com.yunke.taskmanager.RunnableTask(p1).postUI();
        return;
    }

    public static void postUIDelay(Runnable p1, int p2)
    {
        new com.yunke.taskmanager.RunnableTask(p1).postUIDelay(p2);
        return;
    }

    public static void setMaxRunningThreadCount(int p1)
    {
        com.yunke.taskmanager.TM.manager.setMaxRunningThreadCount(p1);
        return;
    }

    public static void triggerEvent(int p1)
    {
        com.yunke.taskmanager.TM.manager.triggerEvent(p1);
        return;
    }

    public static void triggerEvent(int p1, int p2, Object p3)
    {
        com.yunke.taskmanager.TM.manager.triggerEvent(p1, p2, p3);
        return;
    }

    public static void triggerEvent(int p1, Object p2)
    {
        com.yunke.taskmanager.TM.manager.triggerEvent(p1, p2);
        return;
    }

    public static void triggerEvent(Object p1, int p2, Object p3)
    {
        com.yunke.taskmanager.TM.manager.triggerEvent(p1, p2, p3);
        return;
    }

    public static void triggerEventTaskFinished(int p1)
    {
        com.yunke.taskmanager.TM.manager.triggerEventTaskFinished(p1);
        return;
    }

    public static void triggerEventTaskFinished(int p1, Object p2)
    {
        com.yunke.taskmanager.TM.manager.triggerEventTaskFinished(p1, p2);
        return;
    }

    public static void waitForTaskWithTimeout(int p1, int p2)
    {
        com.yunke.taskmanager.TM.manager.waitForTaskWithTimeout(p1, p2);
        return;
    }

    public varargs void executeParallel(com.yunke.taskmanager.Task[] p2)
    {
        com.yunke.taskmanager.TM.manager.executeParallel(p2);
        return;
    }
}
