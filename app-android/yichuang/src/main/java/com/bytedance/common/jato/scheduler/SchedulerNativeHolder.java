package com.bytedance.common.jato.scheduler;

import android.content.Context;
import com.bytedance.common.jato.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class SchedulerNativeHolder {
    private static boolean a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int nativeInit(int i, int i2, Context context);

    SchedulerNativeHolder() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized boolean a() {
        boolean z;
        synchronized (SchedulerNativeHolder.class) {
            if (!a && d.a()) {
                a = true;
            }
            z = a;
        }
        return z;
    }
}
