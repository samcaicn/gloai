package com.bytedance.ugc.glue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UGCLog {
    private static UGCLog instance = new UGCLog();

    public void dImpl(String str, String str2) {
    }

    public void eImpl(String str, String str2) {
    }

    public void eImpl(String str, String str2, Throwable th) {
    }

    public void iImpl(String str, String str2) {
    }

    private static UGCLog getInstance() {
        a.a(0);
        return instance;
    }

    public final void register() {
        instance = this;
    }

    public static void e(String str, String str2) {
        getInstance().eImpl(str, str2);
    }

    public static void e(String str, String str2, Throwable th) {
        getInstance().eImpl(str, str2, th);
    }

    public static void d(String str, String str2) {
        getInstance().dImpl(str, str2);
    }

    public static void i(String str, String str2) {
        getInstance().iImpl(str, str2);
    }
}
