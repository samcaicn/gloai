package com.ss.android.videoshop.e.a;

import com.ss.android.videoshop.b.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: BaseVideoLateInitLayer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class a extends b implements d {
    private boolean b;
    private boolean c;

    /* renamed from: d, reason: collision with root package name */
    private List<Integer> f396d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private List<k> f397e = new ArrayList();

    public boolean e() {
        return true;
    }

    public a() {
        this.b = true;
        this.c = false;
        boolean e2 = e();
        this.b = e2;
        if (e2) {
            return;
        }
        this.c = true;
    }

    @Override // com.ss.android.videoshop.e.a.d
    public boolean b(k kVar) {
        k kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, "com.byted.broadcast.lite");
        if (this.c || !this.b) {
            return a(kVar2);
        }
        if (kVar2 == null) {
            return false;
        }
        if (c(kVar2)) {
            f();
            j();
            return a(kVar2);
        }
        if (b().contains(Integer.valueOf(kVar2.getType()))) {
            this.f397e.add(kVar2);
        }
        return false;
    }

    private void j() {
        Iterator<k> it = this.f397e.iterator();
        while (it.hasNext()) {
            a((k) ZeusTransformUtils.preCheckCast(it.next(), k.class, "com.byted.broadcast.lite"));
        }
    }

    public final void f() {
        if (this.c || !this.b) {
            return;
        }
        g();
        this.c = true;
    }

    public boolean c(k kVar) {
        return this.f396d.contains(Integer.valueOf(((k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, "com.byted.broadcast.lite")).getType()));
    }
}
