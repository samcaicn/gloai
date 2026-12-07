package com.yunke.taskmanager.other;
public class TMLog {
    public static final int LOG_D = 1;
    public static final int LOG_E = 2;
    static com.yunke.taskmanager.deliver.ITracker loger;

    public TMLog()
    {
        return;
    }

    public static varargs void d(String p3, Object[] p4)
    {
        int v0_0 = com.yunke.taskmanager.other.TMLog.loger;
        if (v0_0 == 0) {
            if ((p4 != null) && (p4.length > 0)) {
                int v0_2 = p4.length;
                int v1_0 = 0;
                while (v1_0 < v0_2) {
                    android.util.Log.d(p3, p4[v1_0].toString());
                    v1_0++;
                }
            }
            return;
        } else {
            v0_0.track(1, p3, p4);
            return;
        }
    }

    public static varargs void e(String p3, Object[] p4)
    {
        int v0_0 = com.yunke.taskmanager.other.TMLog.loger;
        if (v0_0 == 0) {
            if ((p4 != null) && (p4.length > 0)) {
                int v0_2 = p4.length;
                int v1_0 = 0;
                while (v1_0 < v0_2) {
                    android.util.Log.e(p3, p4[v1_0].toString());
                    v1_0++;
                }
            }
            return;
        } else {
            v0_0.track(2, p3, p4);
            return;
        }
    }

    public static boolean isDebug()
    {
        int v0_1;
        int v0_0 = com.yunke.taskmanager.other.TMLog.loger;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.isDebug();
        }
        return v0_1;
    }

    public static void log(String p3, Object p4)
    {
        com.yunke.taskmanager.deliver.ITracker v0 = com.yunke.taskmanager.other.TMLog.loger;
        if (v0 == null) {
            if (p4 != null) {
                android.util.Log.d(p3, p4.toString());
            }
            return;
        } else {
            Object[] v1_1 = new Object[2];
            v1_1[0] = p3;
            v1_1[1] = p4;
            v0.track(v1_1);
            return;
        }
    }

    public static void setLogger(com.yunke.taskmanager.deliver.ITracker p0)
    {
        com.yunke.taskmanager.other.TMLog.loger = p0;
        return;
    }
}
