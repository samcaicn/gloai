package com.facebook.imagepipeline.producers;

import javax.annotation.Nullable;

/* compiled from: BaseConsumer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class b<T> implements Consumer<T> {
    private boolean a = false;

    public static int a(int i, int i2) {
        return i & (~i2);
    }

    public static int a(boolean z) {
        return z ? 1 : 0;
    }

    public static boolean a(int i) {
        return (i & 1) == 1;
    }

    public static boolean b(int i, int i2) {
        return (i & i2) == i2;
    }

    public static boolean c(int i, int i2) {
        return (i & i2) != 0;
    }

    public abstract void a();

    public void a(float f) {
    }

    public abstract void a(T t, int i);

    public abstract void a(Throwable th);

    public static boolean b(int i) {
        return !a(i);
    }

    @Override // com.facebook.imagepipeline.producers.Consumer
    public synchronized void b(@Nullable T t, int i) {
        if (this.a) {
            return;
        }
        this.a = a(i);
        try {
            a((b<T>) t, i);
        } catch (Exception e) {
            a(e);
        }
    }

    @Override // com.facebook.imagepipeline.producers.Consumer
    public synchronized void b(Throwable th) {
        if (this.a) {
            return;
        }
        this.a = true;
        try {
            a(th);
        } catch (Exception e) {
            a(e);
        }
    }

    @Override // com.facebook.imagepipeline.producers.Consumer
    public synchronized void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        try {
            a();
        } catch (Exception e) {
            a(e);
        }
    }

    @Override // com.facebook.imagepipeline.producers.Consumer
    public synchronized void b(float f) {
        if (this.a) {
            return;
        }
        try {
            a(f);
        } catch (Exception e) {
            a(e);
        }
    }

    public void a(Exception exc) {
        com.facebook.common.d.a.c(getClass(), "unhandled exception", exc);
    }
}
