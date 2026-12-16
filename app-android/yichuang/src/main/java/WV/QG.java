package WV;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class QG {
    public final NG a;
    public final AtomicLong b;
    public final AtomicReference c;
    public final AtomicReference d;
    public final ExecutorC1667pO e;
    public final com.google.common.util.concurrent.t f;

    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.common.util.concurrent.t, java.lang.Object, com.google.common.util.concurrent.m] */
    /* JADX WARN: Type inference failed for: r2v5, types: [WV.NG, java.lang.Object, java.lang.Runnable] */
    public QG(InterfaceC0876d4 interfaceC0876d4) {
        EnumC0295Lj enumC0295Lj = EnumC0295Lj.a;
        long j = Integer.MIN_VALUE;
        this.b = new AtomicLong((j & 4294967295L) | (j << 32));
        this.c = new AtomicReference(null);
        this.d = new AtomicReference(null);
        this.e = new ExecutorC1667pO(enumC0295Lj);
        ?? obj = new Object();
        this.f = obj;
        ?? obj2 = new Object();
        obj2.a = interfaceC0876d4;
        obj2.b = enumC0295Lj;
        this.a = obj2;
        obj.a(obj2, enumC0295Lj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.common.util.concurrent.t, java.lang.Object, com.google.common.util.concurrent.m] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object, WV.jW] */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.google.common.util.concurrent.p, java.lang.Object, java.lang.Runnable, WV.e] */
    public final com.google.common.util.concurrent.m a() {
        AtomicLong atomicLong;
        long j;
        final int i;
        InterfaceFutureC1704pz interfaceFutureC1704pz;
        com.google.common.util.concurrent.t tVar = this.f;
        if (tVar.isDone()) {
            return tVar;
        }
        do {
            atomicLong = this.b;
            j = atomicLong.get();
            i = (int) (j >>> 32);
        } while (!atomicLong.compareAndSet(j, (i << 32) | ((((int) j) + 1) & 4294967295L)));
        final ?? obj = new Object();
        InterfaceFutureC1704pz interfaceFutureC1704pz2 = (InterfaceFutureC1704pz) this.d.getAndSet(obj);
        Executor executor = EnumC0295Lj.a;
        if (interfaceFutureC1704pz2 == 0) {
            TV a = VV.a(new InterfaceC0876d4() { // from class: WV.LG
                @Override // WV.InterfaceC0876d4
                public final InterfaceFutureC1704pz call() {
                    return QG.this.b(i);
                }
            });
            ?? obj2 = new Object();
            obj2.e = new C1228iW(obj2, a);
            obj2.run();
            interfaceFutureC1704pz = obj2;
        } else {
            UV b = VV.b(new InterfaceC0940e4() { // from class: WV.MG
                @Override // WV.InterfaceC0940e4
                public final InterfaceFutureC1704pz apply(Object obj3) {
                    return QG.this.b(i);
                }
            });
            Executor executor2 = this.e;
            ?? obj3 = new Object();
            obj3.e = interfaceFutureC1704pz2;
            obj3.f = Throwable.class;
            obj3.g = b;
            if (executor2 != executor) {
                executor2 = new XD(executor2, obj3);
            }
            interfaceFutureC1704pz2.a(obj3, executor2);
            interfaceFutureC1704pz = obj3;
        }
        obj.w(interfaceFutureC1704pz);
        final OG og = new OG(this, i);
        obj.a(new Runnable() { // from class: WV.KG
            @Override // java.lang.Runnable
            public final void run() {
                com.google.common.util.concurrent.t tVar2 = obj;
                OG og2 = og;
                QG qg = QG.this;
                qg.getClass();
                try {
                    tVar2.isDone();
                    Object a2 = KW.a(tVar2);
                    com.google.common.util.concurrent.t tVar3 = qg.f;
                    tVar3.u(a2);
                    og2.w(tVar3);
                } catch (Throwable unused) {
                    og2.w(tVar2);
                }
            }
        }, executor);
        return og;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [WV.pz, java.lang.Object, WV.jW] */
    public final com.google.common.util.concurrent.m b(int i) {
        AtomicLong atomicLong = this.b;
        if (((int) (atomicLong.get() >>> 32)) > i) {
            com.google.common.util.concurrent.r rVar = com.google.common.util.concurrent.r.e;
            if (rVar != null) {
                return rVar;
            }
            return new com.google.common.util.concurrent.r();
        }
        PG pg = new PG(i);
        while (true) {
            AtomicReference atomicReference = this.c;
            PG pg2 = (PG) atomicReference.get();
            if (pg2 != null && pg2.e > i) {
                com.google.common.util.concurrent.r rVar2 = com.google.common.util.concurrent.r.e;
                if (rVar2 != null) {
                    return rVar2;
                }
                return new com.google.common.util.concurrent.r();
            }
            while (!atomicReference.compareAndSet(pg2, pg)) {
                if (atomicReference.get() != pg2) {
                    break;
                }
            }
            if (((int) (atomicLong.get() >>> 32)) > i) {
                pg.cancel(true);
                while (!atomicReference.compareAndSet(pg, null) && atomicReference.get() == pg) {
                }
                return pg;
            }
            NG ng = this.a;
            InterfaceC0876d4 interfaceC0876d4 = ng.a;
            EnumC0295Lj enumC0295Lj = ng.b;
            if (interfaceC0876d4 != null && enumC0295Lj != null) {
                TV a = VV.a(interfaceC0876d4);
                ?? obj = new Object();
                obj.e = new C1228iW(obj, a);
                obj.run();
                pg.w(obj);
                return pg;
            }
            pg.w(this.f);
            return pg;
        }
    }
}
