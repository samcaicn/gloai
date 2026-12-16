package com.bytedance.services.apm.api;

/* compiled from: EnsureManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static IEnsure a;

    public static void a(String str) {
        IEnsure iEnsure = a;
        if (iEnsure == null) {
            return;
        }
        iEnsure.ensureNotReachHere(str);
    }
}
