package com.lynx.tasm.a_;

/* compiled from: SingleThreadAsserter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private Thread a = null;

    public void a() {
        Thread currentThread = Thread.currentThread();
        if (this.a == null) {
            this.a = currentThread;
        }
        com.lynx.tasm.base.b.a(this.a == currentThread);
    }
}
