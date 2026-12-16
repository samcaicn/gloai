package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
final class b extends a {
    private static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(l.class, Thread.class, "thread");
    private static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(l.class, l.class, "next");
    private static final AtomicReferenceFieldUpdater c;
    private static final AtomicReferenceFieldUpdater d;
    private static final AtomicReferenceFieldUpdater e;

    static {
        boolean z = m.a;
        c = AtomicReferenceFieldUpdater.newUpdater(m.class, l.class, "waiters");
        d = AtomicReferenceFieldUpdater.newUpdater(m.class, e.class, "listeners");
        e = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "value");
    }

    @Override // com.google.common.util.concurrent.a
    public final boolean a(m mVar, e eVar, e eVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
        while (!atomicReferenceFieldUpdater.compareAndSet(mVar, eVar, eVar2)) {
            if (atomicReferenceFieldUpdater.get(mVar) != eVar) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.common.util.concurrent.a
    public final boolean b(m mVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        while (!atomicReferenceFieldUpdater.compareAndSet(mVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(mVar) != obj) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.common.util.concurrent.a
    public final boolean c(m mVar, l lVar, l lVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        while (!atomicReferenceFieldUpdater.compareAndSet(mVar, lVar, lVar2)) {
            if (atomicReferenceFieldUpdater.get(mVar) != lVar) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.common.util.concurrent.a
    public final e d(m mVar, e eVar) {
        return (e) d.getAndSet(mVar, eVar);
    }

    @Override // com.google.common.util.concurrent.a
    public final l e(m mVar, l lVar) {
        return (l) c.getAndSet(mVar, lVar);
    }

    @Override // com.google.common.util.concurrent.a
    public final void f(l lVar, l lVar2) {
        b.lazySet(lVar, lVar2);
    }

    @Override // com.google.common.util.concurrent.a
    public final void g(l lVar, Thread thread) {
        a.lazySet(lVar, thread);
    }
}
