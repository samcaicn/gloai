package com.bytedance.sdk.component.a.b.a_;

/* compiled from: NamedRunnable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class b implements Runnable {
    protected final String b;

    public abstract void b();

    public b(String str, Object... objArr) {
        this.b = c.a(str, objArr);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("tt_pangle_thread_" + this.b);
        try {
            b();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
