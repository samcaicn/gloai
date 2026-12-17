package com.ss.ugc.live.b.a.a;

import com.ss.ugc.live.b.a.c.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Configuration.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private com.ss.ugc.live.b.a.c.b a;
    private com.ss.ugc.live.b.a.c.c b;

    /* renamed from: e, reason: collision with root package name */
    private f f1222e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1223f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1224g;
    private boolean h;
    private List<com.ss.ugc.live.b.a.c.a> c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private List<com.ss.ugc.live.b.a.c.e> f1221d = new ArrayList();
    private long i = 2000;

    public com.ss.ugc.live.b.a.c.b a() {
        return this.a;
    }

    public a a(com.ss.ugc.live.b.a.c.b bVar) {
        this.a = (com.ss.ugc.live.b.a.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.c.b.class, "com.byted.broadcast.lite");
        return this;
    }

    public com.ss.ugc.live.b.a.c.c b() {
        return this.b;
    }

    public a a(com.ss.ugc.live.b.a.c.c cVar) {
        this.b = (com.ss.ugc.live.b.a.c.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.ss.ugc.live.b.a.c.c.class, "com.byted.broadcast.lite");
        return this;
    }

    public List<com.ss.ugc.live.b.a.c.a> c() {
        return this.c;
    }

    public a a(com.ss.ugc.live.b.a.c.a aVar) {
        com.ss.ugc.live.b.a.c.a aVar2 = (com.ss.ugc.live.b.a.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.ugc.live.b.a.c.a.class, "com.byted.broadcast.lite");
        if (aVar2 == null) {
            return this;
        }
        this.c.add(aVar2);
        return this;
    }

    public List<com.ss.ugc.live.b.a.c.e> d() {
        return this.f1221d;
    }

    public boolean e() {
        return this.f1223f;
    }

    public a a(boolean z) {
        this.f1223f = z;
        return this;
    }

    public boolean f() {
        return this.f1224g;
    }

    public a b(boolean z) {
        this.f1224g = z;
        return this;
    }

    public boolean g() {
        return this.h;
    }

    public a c(boolean z) {
        this.h = z;
        return this;
    }

    public long h() {
        return this.i;
    }

    public f i() {
        return this.f1222e;
    }
}
