package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Looper;
import com.umeng.commonsdk.debug.UMRTLog;

/* compiled from: OpenDeviceId.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class aw {
    private static av a;
    private static boolean b;

    public static synchronized String a(Context context) {
        synchronized (aw.class) {
            UMRTLog.i("MobclickRT", "--->>>*** real call OpenDeviceId.getOaid()");
            if (context != null) {
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    b(context);
                    av avVar = a;
                    if (avVar != null) {
                        try {
                            return avVar.a(context);
                        } catch (Exception unused) {
                        }
                    }
                    return null;
                }
                throw new IllegalStateException("Cannot be called from the main thread");
            }
            throw new RuntimeException("Context is null");
        }
    }

    private static void b(Context context) {
        if (a != null || b) {
            return;
        }
        synchronized (aw.class) {
            if (a == null && !b) {
                a = ay.a(context);
                b = true;
            }
        }
    }
}
