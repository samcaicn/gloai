package com.bytedance.android.monitor.util;

import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.b_.d;

/* compiled from: ExceptionUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    public static void a(Throwable th) {
        d exceptionHandler = HybridMonitor.getInstance().getExceptionHandler();
        if (exceptionHandler != null) {
            exceptionHandler.a(th);
        }
    }
}
