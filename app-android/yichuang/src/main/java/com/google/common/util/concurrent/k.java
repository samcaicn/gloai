package com.google.common.util.concurrent;

import WV.AbstractC1385l;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
final class k extends a {
    static final Unsafe a;
    static final long b;
    static final long c;
    static final long d;
    static final long e;
    static final long f;

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.security.PrivilegedExceptionAction] */
    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged((PrivilegedExceptionAction) new Object());
        }
        try {
            c = unsafe.objectFieldOffset(m.class.getDeclaredField("waiters"));
            b = unsafe.objectFieldOffset(m.class.getDeclaredField("listeners"));
            d = unsafe.objectFieldOffset(m.class.getDeclaredField("value"));
            e = unsafe.objectFieldOffset(l.class.getDeclaredField("thread"));
            f = unsafe.objectFieldOffset(l.class.getDeclaredField("next"));
            a = unsafe;
        } catch (NoSuchFieldException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // com.google.common.util.concurrent.a
    public final boolean a(m mVar, e eVar, e eVar2) {
        return AbstractC1385l.a(a, mVar, b, eVar, eVar2);
    }

    @Override // com.google.common.util.concurrent.a
    public final boolean b(m mVar, Object obj, Object obj2) {
        return AbstractC1385l.a(a, mVar, d, obj, obj2);
    }

    @Override // com.google.common.util.concurrent.a
    public final boolean c(m mVar, l lVar, l lVar2) {
        return AbstractC1385l.a(a, mVar, c, lVar, lVar2);
    }

    @Override // com.google.common.util.concurrent.a
    public final e d(m mVar, e eVar) {
        e eVar2;
        do {
            eVar2 = mVar.listeners;
            if (eVar == eVar2) {
                break;
            }
        } while (!a(mVar, eVar2, eVar));
        return eVar2;
    }

    @Override // com.google.common.util.concurrent.a
    public final l e(m mVar, l lVar) {
        l lVar2;
        do {
            lVar2 = mVar.waiters;
            if (lVar == lVar2) {
                break;
            }
        } while (!c(mVar, lVar2, lVar));
        return lVar2;
    }

    @Override // com.google.common.util.concurrent.a
    public final void f(l lVar, l lVar2) {
        a.putObject(lVar, f, lVar2);
    }

    @Override // com.google.common.util.concurrent.a
    public final void g(l lVar, Thread thread) {
        a.putObject(lVar, e, thread);
    }
}
