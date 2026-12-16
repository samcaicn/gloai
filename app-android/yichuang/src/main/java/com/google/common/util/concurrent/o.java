package com.google.common.util.concurrent;

import WV.AbstractC2275yv;
import WV.C0083Df;
import WV.C0102Dy;
import WV.EnumC0295Lj;
import WV.InterfaceFutureC1704pz;
import WV.KW;
import WV.QW;
import WV.RunnableC0678a1;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class o extends n {
    public static final C0102Dy j = new Object();
    public AbstractC2275yv g;
    public final boolean h;
    public C0083Df i;

    public o(AbstractC2275yv abstractC2275yv, boolean z) {
        super(abstractC2275yv.size());
        this.g = abstractC2275yv;
        this.h = z;
    }

    public final void E(AbstractC2275yv abstractC2275yv) {
        if (n.e.b(this) == 0) {
            if (abstractC2275yv != null) {
                QW it = abstractC2275yv.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        try {
                            KW.a(future);
                        } catch (ExecutionException e) {
                            F(e.getCause());
                        } catch (Throwable th) {
                            F(th);
                        }
                    }
                }
            }
            C();
            C0083Df c0083Df = this.i;
            if (c0083Df != null) {
                try {
                    c0083Df.c.execute(c0083Df);
                } catch (RejectedExecutionException e2) {
                    c0083Df.d.v(e2);
                }
            }
            this.g = null;
        }
    }

    public final void F(Throwable th) {
        boolean z = this.h;
        C0102Dy c0102Dy = j;
        if (z && !v(th)) {
            Set D = D();
            for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
                if (D.add(th2)) {
                }
            }
            boolean z2 = th instanceof Error;
            c0102Dy.getClass();
            return;
        }
        if (th instanceof Error) {
            boolean z3 = th instanceof Error;
            c0102Dy.getClass();
        }
    }

    public final void G() {
        Objects.requireNonNull(this.g);
        if (this.g.isEmpty()) {
            C0083Df c0083Df = this.i;
            if (c0083Df != null) {
                try {
                    c0083Df.c.execute(c0083Df);
                    return;
                } catch (RejectedExecutionException e) {
                    c0083Df.d.v(e);
                    return;
                }
            }
            return;
        }
        EnumC0295Lj enumC0295Lj = EnumC0295Lj.a;
        if (this.h) {
            QW it = this.g.iterator();
            int i = 0;
            while (it.hasNext()) {
                InterfaceFutureC1704pz interfaceFutureC1704pz = (InterfaceFutureC1704pz) it.next();
                int i2 = i + 1;
                if (interfaceFutureC1704pz.isDone()) {
                    H(interfaceFutureC1704pz);
                } else {
                    interfaceFutureC1704pz.a(new RunnableC0678a1(this, i, interfaceFutureC1704pz), enumC0295Lj);
                }
                i = i2;
            }
            return;
        }
        AbstractC2275yv abstractC2275yv = this.g;
        RunnableC0678a1 runnableC0678a1 = new RunnableC0678a1(this, null);
        QW it2 = abstractC2275yv.iterator();
        while (it2.hasNext()) {
            InterfaceFutureC1704pz interfaceFutureC1704pz2 = (InterfaceFutureC1704pz) it2.next();
            if (interfaceFutureC1704pz2.isDone()) {
                E(null);
            } else {
                interfaceFutureC1704pz2.a(runnableC0678a1, enumC0295Lj);
            }
        }
    }

    public final void H(InterfaceFutureC1704pz interfaceFutureC1704pz) {
        try {
            if (interfaceFutureC1704pz.isCancelled()) {
                this.g = null;
                cancel(false);
            } else {
                try {
                    KW.a(interfaceFutureC1704pz);
                } catch (ExecutionException e) {
                    F(e.getCause());
                } catch (Throwable th) {
                    F(th);
                }
            }
        } finally {
            E(null);
        }
    }

    @Override // com.google.common.util.concurrent.m
    public final void k() {
        boolean z;
        AbstractC2275yv abstractC2275yv = this.g;
        this.g = null;
        this.i = null;
        boolean isCancelled = isCancelled();
        if (abstractC2275yv != null) {
            z = true;
        } else {
            z = false;
        }
        if (isCancelled & z) {
            boolean x = x();
            QW it = abstractC2275yv.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(x);
            }
        }
    }

    @Override // com.google.common.util.concurrent.m
    public final void q() {
        C0083Df c0083Df = this.i;
        if (c0083Df != null) {
            c0083Df.c();
        }
    }

    @Override // com.google.common.util.concurrent.m
    public final String s() {
        AbstractC2275yv abstractC2275yv = this.g;
        if (abstractC2275yv != null) {
            return "futures=".concat(String.valueOf(abstractC2275yv));
        }
        return super.s();
    }
}
