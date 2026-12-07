package com.yunke.taskmanager.deliver;
public class TaskManagerDeliverHelper {
    public static final int DELIVER_LOG_CRITICAL = 2;
    public static final int DELIVER_LOG_NORMAL = 1;
    private static final String TAG = "TM_TaskManagerDeliverHelper";
    private static com.yunke.taskmanager.deliver.ITracker logTracker;

    public TaskManagerDeliverHelper()
    {
        return;
    }

    public static void deliver(int p1)
    {
        com.yunke.taskmanager.deliver.ITracker v0 = com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.logTracker;
        if (v0 != null) {
            v0.deliver(p1);
        }
        return;
    }

    public static void init(com.yunke.taskmanager.deliver.ITracker p2)
    {
        com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.logTracker = p2;
        Object[] v2_2 = new Object[1];
        v2_2[0] = java.util.UUID.randomUUID();
        com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.track(v2_2);
        return;
    }

    public static void printDump()
    {
        com.yunke.taskmanager.deliver.ITracker v0 = com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.logTracker;
        if (v0 != null) {
            v0.printDump();
        }
        return;
    }

    public static varargs void track(Object[] p1)
    {
        com.yunke.taskmanager.deliver.ITracker v0 = com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.logTracker;
        if (v0 != null) {
            v0.track(p1);
        }
        return;
    }

    public static void trackCritical(Throwable p7)
    {
        if (p7 != null) {
            int v0_0 = com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.logTracker;
            if (v0_0 != 0) {
                int v2_2 = new Object[1];
                v2_2[0] = p7.getMessage();
                v0_0.trackCritical(v2_2);
                StackTraceElement[] v7_1 = p7.getStackTrace();
                if (v7_1 != null) {
                    int v0_1 = 12;
                    if (v7_1.length <= 12) {
                        v0_1 = v7_1.length;
                    }
                    int v2_1 = 0;
                    while (v2_1 < v0_1) {
                        Object[] v6 = new Object[1];
                        v6[0] = v7_1[v2_1].toString();
                        com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.logTracker.trackCritical(v6);
                        v2_1++;
                    }
                }
            }
        }
        return;
    }

    public static varargs void trackCritical(Object[] p1)
    {
        com.yunke.taskmanager.deliver.ITracker v0 = com.yunke.taskmanager.deliver.TaskManagerDeliverHelper.logTracker;
        if (v0 != null) {
            v0.trackCritical(p1);
        }
        return;
    }
}
