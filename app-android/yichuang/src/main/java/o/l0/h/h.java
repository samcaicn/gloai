package o.l0.h;

import java.util.LinkedHashSet;
import java.util.Set;
import o.k0;

/* compiled from: RouteDatabase.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class h {
    public final Set<k0> a = new LinkedHashSet();

    public synchronized void a(k0 k0Var) {
        this.a.remove(k0Var);
    }

    public synchronized void b(k0 k0Var) {
        this.a.add(k0Var);
    }

    public synchronized boolean c(k0 k0Var) {
        return this.a.contains(k0Var);
    }
}
