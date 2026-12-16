package com.facebook.imagepipeline.core;

import android.content.ContentResolver;
import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.k.b;
import com.facebook.imagepipeline.producers.af;
import com.facebook.imagepipeline.producers.aj;
import com.facebook.imagepipeline.producers.ao;
import com.facebook.imagepipeline.producers.ax;
import com.facebook.imagepipeline.producers.ba;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ProducerSequenceFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class o {
    private final boolean A;
    private final boolean B;
    private final com.facebook.imagepipeline.transcoder.c C;
    private aj<com.facebook.imagepipeline.g.e> D;
    aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> a;
    aj<com.facebook.imagepipeline.g.e> b;
    aj<com.facebook.imagepipeline.g.e> c;
    aj<com.facebook.common.g.a<com.facebook.common.f.h>> d;
    aj<com.facebook.common.g.a<com.facebook.common.f.h>> e;
    aj<Void> f;
    aj<Void> g;
    aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> h;
    aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> i;
    aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> j;
    aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> k;
    aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> l;
    aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> m;
    aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> n;
    aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> o;
    Map<aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>>, aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>>> p;
    Map<aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>>, aj<Void>> q;
    Map<aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>>, aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>>> r;
    private final ContentResolver s;
    private final n t;
    private final af u;
    private final boolean v;
    private final boolean w;
    private final boolean x;
    private final ax y;
    private final boolean z;

    public o(ContentResolver contentResolver, n nVar, af afVar, boolean z, boolean z2, ax axVar, boolean z3, boolean z4, boolean z5, boolean z6, com.facebook.imagepipeline.transcoder.c cVar) {
        af afVar2 = (af) ZeusTransformUtils.wrapperContextForParams(afVar, af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.transcoder.c cVar2 = (com.facebook.imagepipeline.transcoder.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.transcoder.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.s = contentResolver;
        this.t = nVar;
        this.u = afVar2;
        this.v = z;
        this.w = z2;
        this.p = new HashMap();
        this.q = new HashMap();
        this.r = new HashMap();
        this.y = axVar;
        this.z = z3;
        this.A = z4;
        this.x = z5;
        this.B = z6;
        this.C = cVar2;
    }

    public aj<com.facebook.common.g.a<com.facebook.common.f.h>> a(com.facebook.imagepipeline.k.b bVar) {
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getEncodedImageProducerSequence");
            }
            e(bVar);
            Uri b = bVar.b();
            int d = bVar.d();
            if (d == 0) {
                aj<com.facebook.common.g.a<com.facebook.common.f.h>> a = a();
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                }
                return a;
            }
            if (d != 2 && d != 3) {
                throw new IllegalArgumentException("Unsupported uri scheme for encoded image fetch! Uri is: " + a(b));
            }
            return b();
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    public aj<com.facebook.common.g.a<com.facebook.common.f.h>> a() {
        synchronized (this) {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getNetworkFetchEncodedImageProducerSequence");
            }
            if (this.e == null) {
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getNetworkFetchEncodedImageProducerSequence:init");
                }
                this.e = new ao(d());
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                }
            }
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
        return this.e;
    }

    public aj<com.facebook.common.g.a<com.facebook.common.f.h>> b() {
        synchronized (this) {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getLocalFileFetchEncodedImageProducerSequence");
            }
            if (this.d == null) {
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getLocalFileFetchEncodedImageProducerSequence:init");
                }
                this.d = new ao(h());
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                }
            }
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
        return this.d;
    }

    public aj<Void> b(com.facebook.imagepipeline.k.b bVar) {
        e(bVar);
        int d = bVar.d();
        if (d == 0) {
            return e();
        }
        if (d == 2 || d == 3) {
            return g();
        }
        throw new IllegalArgumentException("Unsupported uri scheme for encoded image fetch! Uri is: " + a(bVar.b()));
    }

    private static void e(com.facebook.imagepipeline.k.b bVar) {
        com.facebook.common.internal.h.a(bVar);
        com.facebook.common.internal.h.a(bVar.n().a() <= b.EnumC0128b.ENCODED_MEMORY_CACHE.a());
    }

    public aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> c(com.facebook.imagepipeline.k.b bVar) {
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getDecodedImageProducerSequence");
        }
        aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> f = f(bVar);
        if (bVar.u() != null) {
            f = g(f);
        }
        if (this.A) {
            f = i(f);
        }
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        return f;
    }

    public aj<Void> d(com.facebook.imagepipeline.k.b bVar) {
        aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> f = f(bVar);
        if (this.A) {
            f = i(f);
        }
        return h(f);
    }

    private aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> f(com.facebook.imagepipeline.k.b bVar) {
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getBasicDecodedImageSequence");
            }
            com.facebook.common.internal.h.a(bVar);
            Uri b = bVar.b();
            com.facebook.common.internal.h.a(b, "Uri is null.");
            int d = bVar.d();
            if (d == 0) {
                aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> c = c();
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                }
                return c;
            }
            switch (d) {
                case 2:
                    aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> k = k();
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                    }
                    return k;
                case 3:
                    if (bVar.s()) {
                        aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> j = j();
                        if (com.facebook.imagepipeline.l.b.b()) {
                            com.facebook.imagepipeline.l.b.a();
                        }
                        return j;
                    }
                    aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> i = i();
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                    }
                    return i;
                case 4:
                    if (com.facebook.common.e.a.a(ZeusProviderTransform.getType(this.s, b, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                        aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> k2 = k();
                        if (com.facebook.imagepipeline.l.b.b()) {
                            com.facebook.imagepipeline.l.b.a();
                        }
                        return k2;
                    }
                    aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> l = l();
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                    }
                    return l;
                case 5:
                    aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> o = o();
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                    }
                    return o;
                case 6:
                    aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> n = n();
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                    }
                    return n;
                case 7:
                    aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> p = p();
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                    }
                    return p;
                case 8:
                    return m();
                default:
                    throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + a(b));
            }
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    private synchronized aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> c() {
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getNetworkFetchSequence");
        }
        if (this.a == null) {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getNetworkFetchSequence:init");
            }
            this.a = c(f());
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        return this.a;
    }

    private synchronized aj<com.facebook.imagepipeline.g.e> d() {
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getBackgroundNetworkFetchToEncodedMemorySequence");
        }
        if (this.c == null) {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getBackgroundNetworkFetchToEncodedMemorySequence:init");
            }
            this.c = this.t.a(f(), this.y);
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        return this.c;
    }

    private synchronized aj<Void> e() {
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getNetworkFetchToEncodedMemoryPrefetchSequence");
        }
        if (this.g == null) {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getNetworkFetchToEncodedMemoryPrefetchSequence:init");
            }
            this.g = n.o(d());
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        return this.g;
    }

    private synchronized aj<com.facebook.imagepipeline.g.e> f() {
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getCommonNetworkFetchToEncodedMemorySequence");
        }
        if (this.D == null) {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getCommonNetworkFetchToEncodedMemorySequence:init");
            }
            com.facebook.imagepipeline.producers.a a = n.a(d(this.t.a(this.u)));
            this.D = a;
            this.D = this.t.a(a, this.v && !this.z, this.C);
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        return this.D;
    }

    private synchronized aj<Void> g() {
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getLocalFileFetchToEncodedMemoryPrefetchSequence");
        }
        if (this.f == null) {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getLocalFileFetchToEncodedMemoryPrefetchSequence:init");
            }
            this.f = n.o(h());
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        return this.f;
    }

    private synchronized aj<com.facebook.imagepipeline.g.e> h() {
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getBackgroundLocalFileFetchToEncodeMemorySequence");
        }
        if (this.b == null) {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#getBackgroundLocalFileFetchToEncodeMemorySequence:init");
            }
            this.b = this.t.a(d(this.t.f()), this.y);
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        return this.b;
    }

    private synchronized aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> i() {
        if (this.h == null) {
            this.h = a(this.t.f());
        }
        return this.h;
    }

    private synchronized aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> j() {
        if (this.i == null) {
            this.i = b(this.t.f());
        }
        return this.i;
    }

    private synchronized aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> k() {
        if (this.j == null) {
            this.j = f(this.t.i());
        }
        return this.j;
    }

    private synchronized aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> l() {
        if (this.k == null) {
            this.k = a(this.t.c(), new ba[]{this.t.d(), this.t.e()});
        }
        return this.k;
    }

    private synchronized aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> m() {
        if (this.o == null) {
            this.o = a(this.t.g());
        }
        return this.o;
    }

    private synchronized aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> n() {
        if (this.l == null) {
            this.l = a(this.t.h());
        }
        return this.l;
    }

    private synchronized aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> o() {
        if (this.m == null) {
            this.m = a(this.t.b());
        }
        return this.m;
    }

    private synchronized aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> p() {
        if (this.n == null) {
            aj<com.facebook.imagepipeline.g.e> a = this.t.a();
            if (com.facebook.common.k.c.a && (!this.w || com.facebook.common.k.c.d == null)) {
                a = this.t.q(a);
            }
            this.n = c(this.t.a(n.a(a), true, this.C));
        }
        return this.n;
    }

    private aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> a(aj<com.facebook.imagepipeline.g.e> ajVar) {
        return a((aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new ba[]{this.t.e()});
    }

    private aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> b(aj<com.facebook.imagepipeline.g.e> ajVar) {
        return b((aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new ba[]{this.t.e()});
    }

    private aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> a(aj<com.facebook.imagepipeline.g.e> ajVar, ba<com.facebook.imagepipeline.g.e>[] baVarArr) {
        return c(c(d((aj<com.facebook.imagepipeline.g.e>) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), baVarArr));
    }

    private aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> b(aj<com.facebook.imagepipeline.g.e> ajVar, ba<com.facebook.imagepipeline.g.e>[] baVarArr) {
        return c(d(d((aj<com.facebook.imagepipeline.g.e>) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), baVarArr));
    }

    private aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> c(aj<com.facebook.imagepipeline.g.e> ajVar) {
        aj<com.facebook.imagepipeline.g.e> ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#newBitmapCacheGetToDecodeSequence");
        }
        aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> f = f(this.t.e(ajVar2));
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        return f;
    }

    private aj<com.facebook.imagepipeline.g.e> d(aj<com.facebook.imagepipeline.g.e> ajVar) {
        aj<com.facebook.imagepipeline.g.e> ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.facebook.common.k.c.a && (!this.w || com.facebook.common.k.c.d == null)) {
            ajVar2 = this.t.q(ajVar2);
        }
        if (this.B) {
            ajVar2 = e(ajVar2);
        }
        return this.t.j(this.t.l(ajVar2));
    }

    private aj<com.facebook.imagepipeline.g.e> e(aj<com.facebook.imagepipeline.g.e> ajVar) {
        com.facebook.imagepipeline.producers.o h;
        aj<com.facebook.imagepipeline.g.e> ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("ProducerSequenceFactory#newDiskCacheSequence");
        }
        if (this.x) {
            h = this.t.h(this.t.i(ajVar2));
        } else {
            h = this.t.h(ajVar2);
        }
        com.facebook.imagepipeline.producers.n f = this.t.f(h);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        return f;
    }

    private aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> f(aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar) {
        return this.t.b(this.t.a(this.t.c(this.t.d((aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))), this.y));
    }

    private aj<com.facebook.imagepipeline.g.e> c(aj<com.facebook.imagepipeline.g.e> ajVar, ba<com.facebook.imagepipeline.g.e>[] baVarArr) {
        return n.a(a(baVarArr), this.t.p(this.t.a(n.a((aj<com.facebook.imagepipeline.g.e>) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), true, this.C)));
    }

    private aj<com.facebook.imagepipeline.g.e> d(aj<com.facebook.imagepipeline.g.e> ajVar, ba<com.facebook.imagepipeline.g.e>[] baVarArr) {
        return this.t.k(this.t.g(n.a(b(baVarArr), this.t.p(this.t.b(n.a((aj<com.facebook.imagepipeline.g.e>) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), true, this.C)))));
    }

    private aj<com.facebook.imagepipeline.g.e> a(ba<com.facebook.imagepipeline.g.e>[] baVarArr) {
        return this.t.a(this.t.a(baVarArr), true, this.C);
    }

    private aj<com.facebook.imagepipeline.g.e> b(ba<com.facebook.imagepipeline.g.e>[] baVarArr) {
        return this.t.b(this.t.a(baVarArr), true, this.C);
    }

    private synchronized aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> g(aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar) {
        aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar2;
        ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!this.p.containsKey(ajVar2)) {
            this.p.put(ajVar2, this.t.m(this.t.n(ajVar2)));
        }
        return (aj) ZeusTransformUtils.preCheckCast(this.p.get(ajVar2), aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private synchronized aj<Void> h(aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar) {
        aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar2;
        ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!this.q.containsKey(ajVar2)) {
            this.q.put(ajVar2, n.o(ajVar2));
        }
        return (aj) ZeusTransformUtils.preCheckCast(this.q.get(ajVar2), aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private synchronized aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> i(aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar) {
        aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar2;
        aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar3 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ajVar2 = (aj) ZeusTransformUtils.preCheckCast(this.r.get(ajVar3), aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ajVar2 == null) {
            ajVar2 = this.t.r(ajVar3);
            this.r.put(ajVar3, ajVar2);
        }
        return ajVar2;
    }

    private static String a(Uri uri) {
        String valueOf = String.valueOf(uri);
        if (valueOf.length() <= 30) {
            return valueOf;
        }
        return valueOf.substring(0, 30) + "...";
    }
}
