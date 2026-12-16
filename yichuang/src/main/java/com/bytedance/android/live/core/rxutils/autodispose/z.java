package com.bytedance.android.live.core.rxutils.autodispose;

/* compiled from: OutsideScopeException.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class z extends RuntimeException {
    public z(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        if (!l.a()) {
            return this;
        }
        return super.fillInStackTrace();
    }
}
