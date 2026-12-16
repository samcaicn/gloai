package com.lynx.d;

import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ShareRef.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class b<T> implements Cloneable {
    private static final Collection<c> a = new HashSet();
    private final AtomicInteger b;
    private volatile a<T> c;
    private volatile c d;
    private volatile boolean e;

    public b(T t, a<T> aVar) {
        this.b = new AtomicInteger(1);
        this.c = aVar;
        this.d = new c(t);
        Collection<c> collection = a;
        synchronized (collection) {
            collection.add(this.d);
        }
    }

    private b(AtomicInteger atomicInteger, a<T> aVar, c cVar) {
        this.b = atomicInteger;
        this.c = aVar;
        this.d = cVar;
    }

    public int a() {
        return this.b.get();
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized b<T> clone() {
        if (this.e) {
            throw new IllegalStateException("already released");
        }
        this.b.incrementAndGet();
        return new b<>(this.b, this.c, this.d);
    }

    public synchronized T c() {
        if (this.e) {
            return null;
        }
        return (T) this.d.a();
    }

    public synchronized void d() {
        if (this.e) {
            return;
        }
        this.e = true;
        e();
        this.d = null;
        this.c = null;
    }

    public void finalize() throws Throwable {
        if (!this.e) {
            e();
        }
        super.finalize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void e() {
        if (this.b.decrementAndGet() != 0) {
            return;
        }
        Object a2 = this.d.a();
        Collection<c> collection = a;
        synchronized (collection) {
            collection.remove(this.d);
        }
        if (this.c != null) {
            this.c.a(a2);
        }
    }
}
