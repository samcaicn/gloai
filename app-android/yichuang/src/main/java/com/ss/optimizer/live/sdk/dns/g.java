package com.ss.optimizer.live.sdk.dns;

import android.util.Log;

/* compiled from: LogUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g {
    static boolean a = false;

    public static void a(boolean z) {
        a = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, String str2) {
        if (a) {
            Log.d("DnsOptimizer", Thread.currentThread().getName() + " " + str + " " + str2);
        }
    }
}
