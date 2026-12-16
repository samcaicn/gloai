package com.facebook.common.j;

/* compiled from: ExceptionWithNoStacktrace.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends Exception {
    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        return this;
    }

    public a(String str) {
        super(str);
    }
}
