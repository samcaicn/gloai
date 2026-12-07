package com.yunke.lib_common.util;
public final class LogUtil {
    private static final long DEFAULT_THROTTLE_INTERVAL_MS = 2000;
    public static final com.yunke.lib_common.util.LogUtil INSTANCE = None;
    private static final String TAG = "L";
    private static boolean isDebug;
    private static final java.util.concurrent.ConcurrentHashMap throttleStates;
    private static boolean xlogInitialized;

    static LogUtil()
    {
        com.yunke.lib_common.util.LogUtil.INSTANCE = new com.yunke.lib_common.util.LogUtil();
        com.yunke.lib_common.util.LogUtil.isDebug = 1;
        com.yunke.lib_common.util.LogUtil.throttleStates = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    private LogUtil()
    {
        return;
    }

    public static final void e(String p2, String p3)
    {
        p2.getClass();
        p3.getClass();
        if (com.yunke.lib_common.util.LogUtil.isDebug) {
            android.util.Log.e(p2, p3);
        }
        if (com.yunke.lib_common.util.LogUtil.xlogInitialized) {
            String v2_1 = ee.i("【", p2, "】");
            int v0_1 = new xe2();
            if (!y35.d) {
                br2.j("Do you forget to initialize XLog?");
            } else {
                v0_1.a = v2_1;
                String v2_3 = v0_1.a();
                ((ue2) v2_3.b).getClass();
                v2_3.N(6, p3);
                return;
            }
        }
        return;
    }

    public static final void eThrottled(String p7, String p8, String p9)
    {
        s12.t(p7, p8, p9);
        com.yunke.lib_common.util.LogUtil.eThrottled$default(p7, p8, p9, 0, 8, 0);
        return;
    }

    public static final void eThrottled(String p8, String p9, String p10, long p11)
    {
        s12.t(p8, p9, p10);
        java.util.concurrent.ConcurrentHashMap v0 = com.yunke.lib_common.util.LogUtil.throttleStates;
        Object v1_0 = v0.get(p9);
        if (v1_0 == null) {
            v1_0 = new com.yunke.lib_common.util.LogUtil$ThrottleState();
            String v9_5 = v0.putIfAbsent(p9, v1_0);
            if (v9_5 != null) {
                v1_0 = v9_5;
            }
        }
        Object v1_1 = ((com.yunke.lib_common.util.LogUtil$ThrottleState) v1_0);
        try {
            long v2 = android.os.SystemClock.elapsedRealtime();
        } catch (int v8_1) {
            throw v8_1;
        }
        if ((v1_1.getLastLogAtMs() == 0) || ((v2 - v1_1.getLastLogAtMs()) >= p11)) {
            String v9_3 = v1_1.getSuppressed();
            v1_1.setSuppressed(0);
            v1_1.setLastLogAtMs(v2);
            if (v9_3 > null) {
                StringBuilder v11_3 = new StringBuilder();
                v11_3.append(p10);
                v11_3.append(" (同类已抑制 ");
                v11_3.append(v9_3);
                v11_3.append(" 条)");
                p10 = v11_3.toString();
            }
            com.yunke.lib_common.util.LogUtil.e(p8, p10);
            return;
        } else {
            v1_1.setSuppressed((v1_1.getSuppressed() + 1));
            return;
        }
    }

    public static synthetic void eThrottled$default(String p0, String p1, String p2, long p3, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p3 = 2000;
        }
        com.yunke.lib_common.util.LogUtil.eThrottled(p0, p1, p2, p3);
        return;
    }

    public static final void i(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        if (com.yunke.lib_common.util.LogUtil.isDebug) {
            android.util.Log.i(p1, p2);
        }
        return;
    }

    public static final void w(String p2, String p3)
    {
        p2.getClass();
        p3.getClass();
        if (com.yunke.lib_common.util.LogUtil.xlogInitialized) {
            String v2_3 = ee.i("【", p2, "】");
            int v0_6 = new xe2();
            if (!y35.d) {
                br2.j("Do you forget to initialize XLog?");
            } else {
                v0_6.a = v2_3;
                String v2_2 = v0_6.a();
                ((ue2) v2_2.b).getClass();
                v2_2.N(5, p3);
                return;
            }
        }
        return;
    }

    public final void init(boolean p1)
    {
        com.yunke.lib_common.util.LogUtil.isDebug = p1;
        return;
    }

    public final void setXLogInitialized()
    {
        com.yunke.lib_common.util.LogUtil.xlogInitialized = 1;
        return;
    }
}
