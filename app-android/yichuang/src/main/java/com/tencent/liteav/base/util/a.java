package com.tencent.liteav.base.util;

import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class a<T> {
    private final InterfaceC0015a<T> b;
    private final ThreadLocal<T> a = new ThreadLocal<>();
    private WeakReference<T> c = new WeakReference<>(null);

    /* renamed from: com.tencent.liteav.base.util.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface InterfaceC0015a<T> {
        T a();
    }

    public a(InterfaceC0015a<T> interfaceC0015a) {
        this.b = interfaceC0015a;
    }

    private T b() {
        T t = this.c.get();
        if (t == null) {
            synchronized (this) {
                t = this.c.get();
                if (t == null) {
                    t = this.b.a();
                    this.c = new WeakReference<>(t);
                }
            }
        }
        return t;
    }

    public final T a() {
        T t = this.a.get();
        if (t != null) {
            return t;
        }
        T b = b();
        this.a.set(b);
        return b;
    }
}
