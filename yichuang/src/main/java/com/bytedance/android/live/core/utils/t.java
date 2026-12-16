package com.bytedance.android.live.core.utils;

import android.os.Handler;
import android.os.Looper;

/* compiled from: GlobalHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    private static Handler f3683a;

    public static Handler a() {
        if (f3683a == null) {
            synchronized (t.class) {
                if (f3683a == null) {
                    f3683a = new Handler(Looper.getMainLooper());
                }
            }
        }
        return f3683a;
    }
}
