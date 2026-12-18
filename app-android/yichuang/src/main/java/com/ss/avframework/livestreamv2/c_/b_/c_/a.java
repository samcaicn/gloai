package com.ss.avframework.livestreamv2.c_.b_.c_;

import com.ss.avframework.livestreamv2.c_.b_.c_;
import com.ss.avframework.livestreamv2.c_.b_.f_;
import com.ss.avframework.livestreamv2.c_.b_.i;
import com.ss.avframework.livestreamv2.c_.b_.k;
import com.ss.avframework.livestreamv2.c_.j;
import com.ss.avframework.livestreamv2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MediaEngine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a implements j.c, e.b {
    private j a;
    private com.ss.avframework.livestreamv2.c_.b_.e c;

    /* renamed from: f, reason: collision with root package name */
    private f f564f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f565g;
    private String h;
    private final Object i = new Object();
    private final Object j = new Object();
    private List<j.c> k = new ArrayList();
    private List<e.b> l = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private i f562d = new i(this);

    /* renamed from: e, reason: collision with root package name */
    private c f563e = new c(this);
    private k b = new k(this);

    public a(j jVar, f fVar) {
        this.a = jVar;
        this.f564f = fVar;
        this.c = new com.ss.avframework.livestreamv2.c_.b_.e(this.f564f);
    }

    public f a() {
        return this.f564f;
    }

    public void b() {
        if (this.f565g) {
            return;
        }
        j jVar = this.a;
        if (jVar != null) {
            jVar.a((e.f) this);
            this.a.a((e.b) this);
        }
        this.f565g = true;
    }

    public k c() {
        return this.b;
    }

    public com.ss.avframework.livestreamv2.c_.b_.e d() {
        return this.c;
    }

    public i e() {
        return this.f562d;
    }

    public c f() {
        return this.f563e;
    }

    public void a(e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        synchronized (this.j) {
            if (bVar2 != null) {
                if (!this.l.contains(bVar2)) {
                    this.l.add(bVar2);
                }
            }
        }
    }

    public void b(e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        synchronized (this.j) {
            if (bVar2 != null) {
                this.l.remove(bVar2);
            }
        }
    }

    public void a(j.c cVar) {
        j.c cVar2 = (j.c) ZeusTransformUtils.wrapperContextForParams(cVar, j.c.class, "com.byted.broadcast.lite");
        synchronized (this.i) {
            if (cVar2 != null) {
                if (!this.k.contains(cVar2)) {
                    this.k.add(cVar2);
                }
            }
        }
    }

    public void b(j.c cVar) {
        j.c cVar2 = (j.c) ZeusTransformUtils.wrapperContextForParams(cVar, j.c.class, "com.byted.broadcast.lite");
        synchronized (this.i) {
            if (cVar2 != null) {
                this.k.remove(cVar2);
            }
        }
    }

    public void a(String str) {
        this.h = str;
    }
}
