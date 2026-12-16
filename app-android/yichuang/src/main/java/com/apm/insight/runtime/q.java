package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    private static volatile v f867a;

    /* renamed from: b, reason: collision with root package name */
    private static volatile Handler f868b;

    public static HandlerThread a() {
        if (f867a == null) {
            synchronized (q.class) {
                if (f867a == null) {
                    f867a = new v("default_npth_thread");
                    f867a.b();
                }
            }
        }
        return f867a.c();
    }

    public static v b() {
        if (f867a == null) {
            a();
        }
        return f867a;
    }
}
