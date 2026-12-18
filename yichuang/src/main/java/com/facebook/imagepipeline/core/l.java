package com.facebook.imagepipeline.core;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.util.Pools;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.memory.ae;
import com.facebook.imagepipeline.producers.ax;
import com.fackbook.imagepipeline.DefaultImagepipelineConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: ImagePipelineFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l {
    private static final Class<?> a = l.class;
    private static l b = DefaultImagepipelineConfig.b.a();
    private static com.facebook.imagepipeline.e.c x;
    private ax c;
    private i d;
    private g e;
    private com.facebook.imagepipeline.c.h<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> f;
    private com.facebook.imagepipeline.c.o<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> g;
    private com.facebook.imagepipeline.c.h<com.facebook.cache.a.d, com.facebook.common.f.h> h;
    private com.facebook.imagepipeline.c.o<com.facebook.cache.a.d, com.facebook.common.f.h> i;
    private com.facebook.imagepipeline.c.e j;
    private com.facebook.cache.disk.h k;
    private com.facebook.imagepipeline.e.c l;
    private h m;
    private com.facebook.imagepipeline.transcoder.c n;
    private n o;
    private o p;
    private com.facebook.imagepipeline.c.e q;
    private HashMap<String, com.facebook.imagepipeline.c.e> r;
    private com.facebook.cache.disk.h s;
    private HashMap<String, com.facebook.cache.disk.h> t;
    private com.facebook.imagepipeline.b_.f u;
    private com.facebook.imagepipeline.i.g v;
    private com.facebook.imagepipeline.a_.b.a w;

    public static l a() {
        return (l) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(b, "ImagePipelineFactory was not initialized!"), l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static synchronized void a(Context context) {
        synchronized (l.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("ImagePipelineFactory#initialize");
            }
            a(i.a(context2).b());
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    public static synchronized void a(i iVar) {
        synchronized (l.class) {
            if (b != null) {
                com.facebook.common.d.a_.b(a, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
            }
            b = new l(iVar);
        }
    }

    public l(i iVar) {
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("ImagePipelineConfig()");
        }
        this.d = (i) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(iVar), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = new ax(iVar.i().e());
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
    }

    public i b() {
        t();
        return this.d;
    }

    private void t() {
        if (this.d != null) {
            return;
        }
        synchronized (this) {
            if (this.d != null) {
                return;
            }
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("ImagePipelineConfig()");
            }
            i iVar = (i) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(this.e.a()), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.c = new ax(iVar.i().e());
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
            this.d = iVar;
        }
    }

    public com.facebook.imagepipeline.a_.b.a c() {
        if (this.w == null) {
            t();
            this.w = com.facebook.imagepipeline.a_.b.b.a(k(), this.d.i(), d());
        }
        return this.w;
    }

    public com.facebook.imagepipeline.f.a b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.a_.b.a c = c();
        if (c == null) {
            return null;
        }
        return c.a(context2);
    }

    public com.facebook.imagepipeline.c.h<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> d() {
        if (this.f == null) {
            t();
            this.f = com.facebook.imagepipeline.c.a.a(this.d.a(), this.d.p(), this.d.b());
        }
        return this.f;
    }

    public com.facebook.imagepipeline.c.o<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> e() {
        if (this.g == null) {
            t();
            this.g = com.facebook.imagepipeline.c.b.a(d(), this.d.j());
        }
        return this.g;
    }

    public com.facebook.imagepipeline.c.h<com.facebook.cache.a.d, com.facebook.common.f.h> f() {
        if (this.h == null) {
            t();
            this.h = com.facebook.imagepipeline.c.l.a(this.d.h(), this.d.p());
        }
        return this.h;
    }

    public com.facebook.imagepipeline.c.o<com.facebook.cache.a.d, com.facebook.common.f.h> g() {
        if (this.i == null) {
            t();
            this.i = com.facebook.imagepipeline.c.m.a(f(), this.d.j());
        }
        return this.i;
    }

    private com.facebook.imagepipeline.e.c u() {
        com.facebook.imagepipeline.e.c cVar;
        com.facebook.imagepipeline.e.c cVar2;
        com.facebook.imagepipeline.e.c cVar3;
        if (this.l == null) {
            t();
            if (this.d.k() != null) {
                this.l = this.d.k();
            } else {
                com.facebook.imagepipeline.a_.b.a c = c();
                com.facebook.imagepipeline.e.c s = s();
                if (c != null) {
                    com.facebook.imagepipeline.e.c a2 = c.a(Bitmap.Config.RGB_565);
                    com.facebook.imagepipeline.e.c b2 = c.b(Bitmap.Config.RGB_565);
                    cVar3 = c.c(Bitmap.Config.ARGB_8888);
                    cVar2 = b2;
                    cVar = a2;
                } else {
                    cVar = null;
                    cVar2 = null;
                    cVar3 = null;
                }
                if (this.d.y() == null) {
                    this.l = new com.facebook.imagepipeline.e.b(cVar, cVar2, cVar3, s, l());
                } else {
                    this.l = new com.facebook.imagepipeline.e.b(cVar, cVar2, cVar3, s, l(), this.d.y().a());
                    com.facebook.d.d.a().a(this.d.y().b());
                }
            }
        }
        return this.l;
    }

    public com.facebook.imagepipeline.c.e h() {
        if (this.j == null) {
            t();
            this.j = new com.facebook.imagepipeline.c.e(i(), this.d.s().a(this.d.q()), this.d.s().g(), this.d.i().a(), this.d.i().b(), this.d.j());
        }
        return this.j;
    }

    public com.facebook.cache.disk.h i() {
        if (this.k == null) {
            t();
            this.k = this.d.e().a(this.d.o());
        }
        return this.k;
    }

    public h j() {
        if (this.m == null) {
            t();
            this.m = new h(this, com.facebook.common.internal.l.a(false));
        }
        return this.m;
    }

    public static com.facebook.imagepipeline.b_.f a(ae aeVar, com.facebook.imagepipeline.i.g gVar) {
        com.facebook.imagepipeline.i.g gVar2 = (com.facebook.imagepipeline.i.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.facebook.imagepipeline.i.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT >= 21) {
            return new com.facebook.imagepipeline.b_.a(aeVar.a());
        }
        if (Build.VERSION.SDK_INT >= 11) {
            return new com.facebook.imagepipeline.b_.e(new com.facebook.imagepipeline.b_.b(aeVar.f()), gVar2);
        }
        return new com.facebook.imagepipeline.b_.c();
    }

    public com.facebook.imagepipeline.b_.f k() {
        if (this.u == null) {
            t();
            this.u = a(this.d.s(), l());
        }
        return this.u;
    }

    public static com.facebook.imagepipeline.i.g a(ae aeVar, boolean z, boolean z2) {
        if (Build.VERSION.SDK_INT == 28 && z2) {
            int d = aeVar.d();
            return new com.facebook.imagepipeline.i.f(aeVar.a(), d, new Pools.SynchronizedPool(d));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            int d2 = aeVar.d();
            return new com.facebook.imagepipeline.i.e(aeVar.a(), d2, new Pools.SynchronizedPool(d2));
        }
        if (Build.VERSION.SDK_INT >= 21) {
            int d3 = aeVar.d();
            return new com.facebook.imagepipeline.i.a(aeVar.a(), d3, new Pools.SynchronizedPool(d3));
        }
        if (z && Build.VERSION.SDK_INT < 19) {
            return new com.facebook.imagepipeline.i.c();
        }
        return new com.facebook.imagepipeline.i.d(aeVar.c());
    }

    public com.facebook.imagepipeline.i.g l() {
        if (this.v == null) {
            t();
            this.v = a(this.d.s(), this.d.z().n(), this.d.z().o());
        }
        return this.v;
    }

    private n v() {
        if (this.o == null) {
            t();
            this.o = this.d.z().k().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.d.s().h(), u(), this.d.t(), this.d.f(), this.d.v(), this.d.z().c(), this.d.i(), this.d.s().a(this.d.q()), e(), g(), h(), p(), q(), this.d.c(), k(), this.d.z().g(), this.d.z().h(), this.d.z().l(), this.d.z().m());
        }
        return this.o;
    }

    public o m() {
        t();
        boolean z = Build.VERSION.SDK_INT >= 24 && this.d.z().f();
        if (this.p == null) {
            this.p = new o(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContentResolver(), v(), this.d.r(), this.d.v(), this.d.z().b(), this.c, this.d.f(), z, this.d.z().j(), this.d.g(), r());
        }
        return this.p;
    }

    public com.facebook.cache.disk.h n() {
        if (this.s == null) {
            t();
            this.s = this.d.e().a(this.d.w());
        }
        return this.s;
    }

    public HashMap<String, com.facebook.cache.disk.h> o() {
        if (this.t == null) {
            this.t = new HashMap<>();
            HashMap<String, com.facebook.cache.disk.b> x2 = this.d.x();
            if (x2 != null) {
                Iterator<String> it = x2.keySet().iterator();
                while (it.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.t.put(str, this.d.e().a((com.facebook.cache.disk.b) ZeusTransformUtils.preCheckCast(x2.get(str), com.facebook.cache.disk.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                }
            }
        }
        return this.t;
    }

    public com.facebook.imagepipeline.c.e p() {
        if (this.q == null) {
            t();
            this.q = new com.facebook.imagepipeline.c.e(n(), this.d.s().a(this.d.q()), this.d.s().g(), this.d.i().a(), this.d.i().b(), this.d.j());
        }
        return this.q;
    }

    public HashMap<String, com.facebook.imagepipeline.c.e> q() {
        if (this.r == null) {
            this.r = new HashMap<>();
            HashMap<String, com.facebook.cache.disk.h> o = o();
            Iterator<String> it = o.keySet().iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.r.put(str, new com.facebook.imagepipeline.c.e((com.facebook.cache.disk.h) ZeusTransformUtils.preCheckCast(o.get(str), com.facebook.cache.disk.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.d.s().a(this.d.q()), this.d.s().g(), this.d.i().a(), this.d.i().b(), this.d.j()));
            }
        }
        return this.r;
    }

    public com.facebook.imagepipeline.transcoder.c r() {
        if (this.n == null) {
            t();
            if (this.d.l() == null && this.d.m() == null && this.d.z().i()) {
                this.n = new com.facebook.imagepipeline.transcoder.g(this.d.z().m());
            } else {
                this.n = new com.facebook.imagepipeline.transcoder.e(this.d.z().m(), this.d.z().a(), this.d.l(), this.d.m());
            }
        }
        return this.n;
    }

    public com.facebook.imagepipeline.e.c s() {
        if (x == null) {
            try {
                x = (com.facebook.imagepipeline.e.c) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.bytedance.fresco.heif.HeifDecoder$HeifFormatDecoder", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getConstructor(com.facebook.common.f.i_.class).newInstance(this.d.s().f()), com.facebook.imagepipeline.e.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Throwable unused) {
                return null;
            }
        }
        return x;
    }
}
