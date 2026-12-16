package com.bytedance.android.monitor.webview.c.a;

/* compiled from: AbsWebNativeInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a extends com.bytedance.android.monitor.b.b {
    private boolean b;

    public abstract void b();

    public a(String str) {
        super(str);
        this.b = false;
    }

    public final boolean c() {
        return this.b;
    }

    public void d() {
        this.b = true;
    }

    public void e() {
        this.b = false;
    }
}
