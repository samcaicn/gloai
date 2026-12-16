package com.facebook.common.b;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: StatefulRunnable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class h<T> implements Runnable {
    protected final AtomicInteger a = new AtomicInteger(0);

    public void a(Exception exc) {
    }

    public void a(T t) {
    }

    public void b() {
    }

    public void b(T t) {
    }

    public abstract T c() throws Exception;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.compareAndSet(0, 1)) {
            try {
                T c = c();
                this.a.set(3);
                try {
                    a((h<T>) c);
                } finally {
                    b(c);
                }
            } catch (Exception e) {
                this.a.set(4);
                a(e);
            }
        }
    }

    public void a() {
        if (this.a.compareAndSet(0, 2)) {
            b();
        }
    }
}
