package com.yunke.lib_common.log;
public final class BinderDiagnostics {
    public static final com.yunke.lib_common.log.BinderDiagnostics INSTANCE = None;
    private static final String TAG = "BinderDiagnostics";
    private static final int WARN_PROXY_THRESHOLD = 1500;

    static BinderDiagnostics()
    {
        com.yunke.lib_common.log.BinderDiagnostics.INSTANCE = new com.yunke.lib_common.log.BinderDiagnostics();
        return;
    }

    private BinderDiagnostics()
    {
        return;
    }

    public static synthetic void log$default(com.yunke.lib_common.log.BinderDiagnostics p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "BinderDiagnostics";
        }
        p0.log(p1, p2);
        return;
    }

    public final int localCount()
    {
        if (android.os.Build$VERSION.SDK_INT < 29) {
            return -1;
        } else {
            return android.os.Debug.getBinderLocalObjectCount();
        }
    }

    public final void log(String p5, String p6)
    {
        p5.getClass();
        p6.getClass();
        int v0 = this.proxyCount();
        if (v0 >= 0) {
            String v4_1 = ee.o("binderProxy=", v0, this.localCount(), " binderLocal=", " scene=");
            v4_1.append(p5);
            String v4_2 = v4_1.toString();
            if (v0 < 1500) {
                com.yunke.lib_common.util.LogUtil.i(p6, v4_2);
                return;
            } else {
                com.yunke.lib_common.util.LogUtil.w(p6, v4_2.concat(" | 接近 EXCESSIVE BINDER 杀进程阈值"));
                return;
            }
        } else {
            return;
        }
    }

    public final int proxyCount()
    {
        if (android.os.Build$VERSION.SDK_INT < 29) {
            return -1;
        } else {
            return android.os.Debug.getBinderProxyObjectCount();
        }
    }
}
