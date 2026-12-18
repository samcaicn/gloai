package com.facebook.imagepipeline.memory;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PoolConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ad {
    private final af a;
    private final ag b;
    private final af c;
    private final com.facebook.common.f.d d;
    private final af e;
    private final ag f;
    private final af g;
    private final ag h;
    private final String i;
    private final int j;
    private final int k;

    private ad(a aVar) {
        af afVar;
        ag agVar;
        af afVar2;
        com.facebook.common.f.d dVar;
        af afVar3;
        ag agVar2;
        af afVar4;
        ag agVar3;
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("PoolConfig()");
        }
        if (aVar.a == null) {
            afVar = k.a();
        } else {
            afVar = aVar.a;
        }
        this.a = afVar;
        if (aVar.b == null) {
            agVar = aa.a();
        } else {
            agVar = aVar.b;
        }
        this.b = agVar;
        if (aVar.c == null) {
            afVar2 = m.a();
        } else {
            afVar2 = aVar.c;
        }
        this.c = afVar2;
        if (aVar.d == null) {
            dVar = com.facebook.common.f.e_.a();
        } else {
            dVar = aVar.d;
        }
        this.d = dVar;
        if (aVar.e == null) {
            afVar3 = n.a();
        } else {
            afVar3 = aVar.e;
        }
        this.e = afVar3;
        if (aVar.f == null) {
            agVar2 = aa.a();
        } else {
            agVar2 = aVar.f;
        }
        this.f = agVar2;
        if (aVar.g == null) {
            afVar4 = l.a();
        } else {
            afVar4 = aVar.g;
        }
        this.g = afVar4;
        if (aVar.h == null) {
            agVar3 = aa.a();
        } else {
            agVar3 = aVar.h;
        }
        this.h = agVar3;
        this.i = aVar.i == null ? "legacy" : aVar.i;
        this.j = aVar.j;
        this.k = aVar.k > 0 ? aVar.k : 4194304;
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
    }

    public af a() {
        return this.a;
    }

    public ag b() {
        return this.b;
    }

    public com.facebook.common.f.d c() {
        return this.d;
    }

    public af d() {
        return this.e;
    }

    public ag e() {
        return this.f;
    }

    public af f() {
        return this.c;
    }

    public af g() {
        return this.g;
    }

    public ag h() {
        return this.h;
    }

    public String i() {
        return this.i;
    }

    public int j() {
        return this.j;
    }

    public int k() {
        return this.k;
    }

    public static a l() {
        return new a();
    }

    /* compiled from: PoolConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private af a;
        private ag b;
        private af c;
        private com.facebook.common.f.d d;
        private af e;
        private ag f;
        private af g;
        private ag h;
        private String i;
        private int j;
        private int k;

        private a() {
        }

        public a a(com.facebook.common.f.d dVar) {
            this.d = (com.facebook.common.f.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.common.f.d_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public ad a() {
            return new ad(this);
        }
    }
}
