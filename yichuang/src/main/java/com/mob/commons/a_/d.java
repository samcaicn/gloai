package com.mob.commons.a_;

import com.mob.commons.s;
import com.mob.commons.y;
import com.mob.commons.z;
import com.mob.tools.utils.ResHelper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d implements Runnable {
    private static volatile d a;
    private final AtomicBoolean b = new AtomicBoolean(false);
    private final CopyOnWriteArrayList<c> c = new CopyOnWriteArrayList<>();

    private d() {
    }

    public static d a() {
        if (a == null) {
            synchronized (y.class) {
                if (a == null) {
                    a = new d();
                }
            }
        }
        return a;
    }

    private long c() {
        return ((Integer) ResHelper.forceCast(com.mob.commons.b_.a(s.a("0034djWji"), 300), 300)).intValue() * 1000;
    }

    public void b() {
        if (this.b.compareAndSet(false, true)) {
            a(new a(), 0);
            a(new b(), 0);
            a(new e(), 0);
            a(new f(), 0);
            a(new k(), 0);
            g gVar = new g();
            gVar.a(true);
            a(gVar, 0);
            a(new h(), 0);
            a(new j(), 0);
            a(new i(), 0);
            a(new m(), 0);
            a(new n(), 0);
            a(new o(), 0);
            z.c.execute(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.c.size() > 0) {
            if (com.mob.commons.b_.d() && com.mob.commons.d.j()) {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    Iterator<c> it = this.c.iterator();
                    while (it.hasNext()) {
                        c next = it.next();
                        if (currentTimeMillis >= next.j()) {
                            next.h();
                        }
                    }
                } catch (Throwable unused) {
                }
                l.a().d(c(), this);
                return;
            }
            l.a().d(60000L, this);
            return;
        }
        l.a().d(c(), this);
    }

    public <T extends c> void a(T t, int i) {
        if (i != 1) {
            if (i != 3) {
                this.c.add(t);
                return;
            } else {
                this.c.add(0, t);
                return;
            }
        }
        Iterator<c> it = this.c.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (t.k() == next.k()) {
                this.c.set(this.c.indexOf(next), t);
            } else {
                this.c.add(t);
            }
        }
    }

    public void a(c cVar, long j, int i) {
        if (j == 0 && (i == 0 || i == 3)) {
            cVar.h();
        } else {
            l.a().a(j, (long) cVar, i);
        }
    }
}
