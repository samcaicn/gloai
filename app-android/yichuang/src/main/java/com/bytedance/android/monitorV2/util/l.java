package com.bytedance.android.monitorV2.util;

import android.view.MotionEvent;

/* compiled from: TouchUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l {
    private static long a;

    public static void a(MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getAction() != 0) {
            return;
        }
        a = System.currentTimeMillis();
    }

    public static long a() {
        if (a == 0) {
            a = System.currentTimeMillis();
        }
        return a;
    }
}
