package com.facebook.imagepipeline.memory;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PoolFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ae {
    private final ad a;
    private d b;
    private j c;
    private p d;
    private z e;
    private com.facebook.common.f.i f;
    private com.facebook.common.f.l g;
    private com.facebook.common.f.a h;

    public ae(ad adVar) {
        this.a = (ad) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(adVar), ad.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public d a() {
        if (this.b == null) {
            String i = this.a.i();
            char c = 65535;
            switch (i.hashCode()) {
                case -1868884870:
                    if (i.equals(BitmapPoolType.LEGACY_DEFAULT_PARAMS)) {
                        c = 2;
                        break;
                    }
                    break;
                case -1106578487:
                    if (i.equals("legacy")) {
                        c = 3;
                        break;
                    }
                    break;
                case -404562712:
                    if (i.equals(BitmapPoolType.EXPERIMENTAL)) {
                        c = 1;
                        break;
                    }
                    break;
                case 95945896:
                    if (i.equals(BitmapPoolType.DUMMY)) {
                        c = 0;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                this.b = new o();
            } else if (c == 1) {
                this.b = new r(this.a.j(), this.a.k(), aa.a());
            } else if (c == 2) {
                this.b = new h(this.a.c(), k.a(), this.a.b());
            } else {
                this.b = new h(this.a.c(), this.a.a(), this.a.b());
            }
        }
        return this.b;
    }

    public j b() {
        if (this.c == null) {
            this.c = new j(this.a.c(), this.a.d(), this.a.e());
        }
        return this.c;
    }

    public p c() {
        if (this.d == null) {
            this.d = new p(this.a.c(), this.a.f());
        }
        return this.d;
    }

    public int d() {
        return this.a.f().g;
    }

    public z e() {
        if (this.e == null) {
            this.e = new z(this.a.c(), this.a.d(), this.a.e());
        }
        return this.e;
    }

    public com.facebook.common.f.i f() {
        return a(0);
    }

    public com.facebook.common.f.i a(int i) {
        if (this.f == null) {
            this.f = new x(b(i), g());
        }
        return this.f;
    }

    public com.facebook.common.f.l g() {
        if (this.g == null) {
            this.g = new com.facebook.common.f.l(h());
        }
        return this.g;
    }

    public com.facebook.common.f.a h() {
        if (this.h == null) {
            this.h = new q(this.a.c(), this.a.g(), this.a.h());
        }
        return this.h;
    }

    private u b(int i) {
        if (i == 0) {
            return e();
        }
        if (i == 1) {
            return b();
        }
        throw new IllegalArgumentException("Invalid MemoryChunkType");
    }
}
