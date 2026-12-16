package com.google.common.util.concurrent;

import WV.AbstractC0743b1;
import WV.C0102Dy;
import WV.C0807c1;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class n extends i {
    public static final AbstractC0743b1 e;
    public static final C0102Dy f = new Object();
    private volatile int remaining;
    private volatile Set seenExceptions = null;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [WV.Dy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [WV.b1] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    static {
        Object obj;
        ?? r0;
        try {
            obj = null;
            r0 = new C0807c1(AtomicReferenceFieldUpdater.newUpdater(n.class, Set.class, "seenExceptions"), AtomicIntegerFieldUpdater.newUpdater(n.class, "remaining"));
        } catch (Throwable th) {
            obj = th;
            r0 = new Object();
        }
        e = r0;
        if (obj != null) {
            f.getClass();
        }
    }

    public n(int i) {
        this.remaining = i;
    }

    public final void C() {
        this.seenExceptions = null;
    }

    public final Set D() {
        Set set = this.seenExceptions;
        if (set == null) {
            Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
            o oVar = (o) this;
            if (!oVar.isCancelled()) {
                Throwable b = oVar.b();
                Objects.requireNonNull(b);
                while (b != null && newSetFromMap.add(b)) {
                    b = b.getCause();
                }
            }
            e.a(oVar, newSetFromMap);
            Set set2 = this.seenExceptions;
            Objects.requireNonNull(set2);
            return set2;
        }
        return set;
    }
}
