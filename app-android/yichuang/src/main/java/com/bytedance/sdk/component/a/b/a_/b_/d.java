package com.bytedance.sdk.component.a.b.a_.b_;

import com.bytedance.sdk.component.a.b.ac;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: RouteDatabase.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class d {
    private final Set<ac> a = new LinkedHashSet();

    public synchronized void a(ac acVar) {
        this.a.add(acVar);
    }

    public synchronized void b(ac acVar) {
        this.a.remove(acVar);
    }

    public synchronized boolean c(ac acVar) {
        return this.a.contains(acVar);
    }
}
