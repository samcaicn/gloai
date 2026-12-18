package com.facebook.imagepipeline.core;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.k.b;
import com.facebook.imagepipeline.c.h;
import com.facebook.imagepipeline.c.q;
import com.facebook.imagepipeline.c.t;
import com.facebook.imagepipeline.core.k;
import com.facebook.imagepipeline.memory.ad;
import com.facebook.imagepipeline.memory.ae;
import com.facebook.imagepipeline.producers.af;
import com.facebook.imagepipeline.producers.s;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nullable;

/* compiled from: ImagePipelineConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i {
    private static b b = new b();
    private static i c = null;
    private ImagePipelineConfigLazySet a;

    private i() {
        com.facebook.common.k.b a2;
        ImagePipelineConfigLazySet imagePipelineConfigLazySet = new ImagePipelineConfigLazySet();
        this.a = imagePipelineConfigLazySet;
        com.facebook.common.k.b e = imagePipelineConfigLazySet.y().e();
        if (e != null) {
            a(e, this.a.y(), new com.facebook.imagepipeline.b_.d(s()));
        } else {
            if (this.a.y() == null || !this.a.y().b() || !com.facebook.common.k.c.a || (a2 = com.facebook.common.k.c.a()) == null) {
                return;
            }
            a(a2, this.a.y(), new com.facebook.imagepipeline.b_.d(s()));
        }
    }

    private i(a aVar) {
        com.facebook.imagepipeline.c.f fVar;
        com.facebook.imagepipeline.c.n nVar;
        com.facebook.common.f.d dVar;
        af<? extends s> afVar;
        ae aeVar;
        com.facebook.cache.disk.b bVar;
        HashMap<String, com.facebook.cache.disk.b> hashMap;
        com.facebook.common.k.b a2;
        this.a = new ImagePipelineConfigLazySet();
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("ImagePipelineConfig()");
        }
        this.a.a(aVar.B.a());
        this.a.a(aVar.b == null ? new com.facebook.imagepipeline.c.i((ActivityManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar.e, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService("activity"), ActivityManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) : aVar.b);
        this.a.a(aVar.c == null ? new com.facebook.imagepipeline.c.d() : aVar.c);
        this.a.a(aVar.a == null ? Bitmap.Config.ARGB_8888 : aVar.a);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet = this.a;
        if (aVar.d == null) {
            fVar = com.facebook.imagepipeline.c.j.a();
        } else {
            fVar = aVar.d;
        }
        imagePipelineConfigLazySet.a(fVar);
        this.a.a((Context) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar.e, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a.a(aVar.y == null ? new com.facebook.imagepipeline.core.b(new d()) : aVar.y);
        this.a.a(Boolean.valueOf(aVar.f));
        this.a.b(aVar.g == null ? new com.facebook.imagepipeline.c.k() : aVar.g);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet2 = this.a;
        if (aVar.i == null) {
            nVar = t.h();
        } else {
            nVar = aVar.i;
        }
        imagePipelineConfigLazySet2.a(nVar);
        this.a.a(aVar.j);
        this.a.a(a(aVar));
        this.a.a(aVar.l);
        this.a.c(aVar.m == null ? new com.facebook.common.internal.k<Boolean>() { // from class: com.facebook.imagepipeline.core.i.1
            @Override // com.facebook.common.internal.k
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return true;
            }
        } : aVar.m);
        this.a.a(aVar.n == null ? b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar.e, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) : aVar.n);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet3 = this.a;
        if (aVar.o == null) {
            dVar = com.facebook.common.f.e_.a();
        } else {
            dVar = aVar.o;
        }
        imagePipelineConfigLazySet3.a(dVar);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet4 = this.a;
        imagePipelineConfigLazySet4.b(Integer.valueOf(a(aVar, imagePipelineConfigLazySet4.y())));
        this.a.c(Integer.valueOf(aVar.A < 0 ? 30000 : aVar.A));
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("ImagePipelineConfig->mNetworkFetcher");
        }
        ImagePipelineConfigLazySet imagePipelineConfigLazySet5 = this.a;
        if (aVar.q == null) {
            afVar = new com.facebook.imagepipeline.producers.t(this.a.r().intValue());
        } else {
            afVar = aVar.q;
        }
        imagePipelineConfigLazySet5.a(afVar);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        this.a.a(aVar.r);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet6 = this.a;
        if (aVar.s == null) {
            aeVar = new ae(ad.l().a());
        } else {
            aeVar = aVar.s;
        }
        imagePipelineConfigLazySet6.a(aeVar);
        this.a.a(aVar.t == null ? new com.facebook.imagepipeline.e.g() : aVar.t);
        this.a.a(aVar.u == null ? new HashSet<>() : aVar.u);
        this.a.b(Boolean.valueOf(aVar.v));
        ImagePipelineConfigLazySet imagePipelineConfigLazySet7 = this.a;
        if (aVar.w == null) {
            bVar = this.a.n();
        } else {
            bVar = aVar.w;
        }
        imagePipelineConfigLazySet7.b(bVar);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet8 = this.a;
        if (aVar.x == null) {
            hashMap = A();
        } else {
            hashMap = aVar.x;
        }
        imagePipelineConfigLazySet8.a(hashMap);
        this.a.a(aVar.z);
        this.a.a(aVar.h == null ? new com.facebook.imagepipeline.core.a(this.a.s().d()) : aVar.h);
        this.a.c(Boolean.valueOf(aVar.C));
        com.facebook.common.k.b e = this.a.y().e();
        if (e != null) {
            a(e, this.a.y(), new com.facebook.imagepipeline.b_.d(s()));
        } else if (this.a.y().b() && com.facebook.common.k.c.a && (a2 = com.facebook.common.k.c.a()) != null) {
            a(a2, this.a.y(), new com.facebook.imagepipeline.b_.d(s()));
        }
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
    }

    private static void a(com.facebook.common.k.b bVar, k kVar, com.facebook.common.k.a aVar) {
        com.facebook.common.k.b bVar2 = (com.facebook.common.k.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.common.k.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.k.a aVar2 = (com.facebook.common.k.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.common.k.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.k.c.d = bVar2;
        b.a d = kVar.d();
        if (d != null) {
            bVar2.a(d);
        }
        if (aVar2 != null) {
            bVar2.a(aVar2);
        }
    }

    private static com.facebook.cache.disk.b b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("DiskCacheConfig.getDefaultMainDiskCacheConfig");
            }
            return com.facebook.cache.disk.b.a(context2).a();
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    private static HashMap<String, com.facebook.cache.disk.b> A() {
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("DiskCacheConfig.getDefaultCustomDiskCacheConfigMap");
            }
            return new HashMap<>();
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    public com.facebook.common.internal.k<q> a() {
        return this.a.a();
    }

    public h.a b() {
        return this.a.b();
    }

    public com.facebook.imagepipeline.c.f c() {
        return this.a.c();
    }

    public Context getContext() {
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.d(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static b d() {
        return b;
    }

    public f e() {
        return this.a.f();
    }

    public boolean f() {
        return this.a.e().booleanValue();
    }

    public boolean g() {
        return this.a.z().booleanValue();
    }

    public com.facebook.common.internal.k<q> h() {
        return this.a.g();
    }

    public e i() {
        return this.a.h();
    }

    public com.facebook.imagepipeline.c.n j() {
        return this.a.i();
    }

    @Nullable
    public com.facebook.imagepipeline.e.c k() {
        return this.a.j();
    }

    @Nullable
    public com.facebook.imagepipeline.transcoder.c l() {
        return this.a.k();
    }

    @Nullable
    public Integer m() {
        return this.a.l();
    }

    public com.facebook.common.internal.k<Boolean> n() {
        return this.a.m();
    }

    public com.facebook.cache.disk.b o() {
        return this.a.n();
    }

    public com.facebook.common.f.d p() {
        return this.a.o();
    }

    public int q() {
        return this.a.p().intValue();
    }

    public af r() {
        return this.a.q();
    }

    public ae s() {
        return this.a.s();
    }

    public com.facebook.imagepipeline.e.e t() {
        return this.a.t();
    }

    public Set<com.facebook.imagepipeline.h.c> u() {
        return Collections.unmodifiableSet(this.a.u());
    }

    public boolean v() {
        return this.a.v().booleanValue();
    }

    public com.facebook.cache.disk.b w() {
        return this.a.w();
    }

    public HashMap<String, com.facebook.cache.disk.b> x() {
        return this.a.A();
    }

    @Nullable
    public com.facebook.imagepipeline.e.d y() {
        return this.a.x();
    }

    public k z() {
        return this.a.y();
    }

    public static a a(Context context) {
        return new a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Nullable
    private static com.facebook.imagepipeline.transcoder.c a(a aVar) {
        if (aVar.k != null && aVar.l != null) {
            throw new IllegalStateException("You can't define a custom ImageTranscoderFactory and provide an ImageTranscoderType");
        }
        if (aVar.k != null) {
            return aVar.k;
        }
        return null;
    }

    private static int a(a aVar, k kVar) {
        if (aVar.p != null) {
            return aVar.p.intValue();
        }
        return kVar.i() ? 1 : 0;
    }

    /* compiled from: ImagePipelineConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        private boolean a;

        private b() {
            this.a = false;
        }

        public boolean a() {
            return this.a;
        }
    }

    /* compiled from: ImagePipelineConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private int A;
        private final k.a B;
        private boolean C;
        private Bitmap.Config a;
        private com.facebook.common.internal.k<q> b;
        private h.a c;
        private com.facebook.imagepipeline.c.f d;
        private final Context e;
        private boolean f;
        private com.facebook.common.internal.k<q> g;
        private e h;
        private com.facebook.imagepipeline.c.n i;
        private com.facebook.imagepipeline.e.c j;
        private com.facebook.imagepipeline.transcoder.c k;

        @Nullable
        private Integer l;
        private com.facebook.common.internal.k<Boolean> m;
        private com.facebook.cache.disk.b n;
        private com.facebook.common.f.d o;

        @Nullable
        private Integer p;
        private af q;
        private com.facebook.imagepipeline.b_.f r;
        private ae s;
        private com.facebook.imagepipeline.e.e t;
        private Set<com.facebook.imagepipeline.h.c> u;
        private boolean v;
        private com.facebook.cache.disk.b w;
        private HashMap<String, com.facebook.cache.disk.b> x;
        private f y;
        private com.facebook.imagepipeline.e.d z;

        private a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.f = false;
            this.l = null;
            this.p = null;
            this.v = true;
            this.A = -1;
            this.B = new k.a(this);
            this.C = true;
            this.e = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(context2), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public a a(Bitmap.Config config) {
            this.a = config;
            return this;
        }

        public a a(com.facebook.common.internal.k<q> kVar) {
            this.b = (com.facebook.common.internal.k) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a((com.facebook.common.internal.k) ZeusTransformUtils.wrapperContextForParams(kVar, com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public a a(boolean z) {
            this.f = z;
            return this;
        }

        public a b(com.facebook.common.internal.k<q> kVar) {
            this.g = (com.facebook.common.internal.k) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a((com.facebook.common.internal.k) ZeusTransformUtils.wrapperContextForParams(kVar, com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public a a(com.facebook.cache.disk.b bVar) {
            this.n = bVar;
            return this;
        }

        public a a(com.facebook.common.f.d dVar) {
            this.o = (com.facebook.common.f.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.common.f.d_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public a a(af afVar) {
            this.q = (af) ZeusTransformUtils.wrapperContextForParams(afVar, af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public a a(ae aeVar) {
            this.s = aeVar;
            return this;
        }

        public a a(Set<com.facebook.imagepipeline.h.c> set) {
            this.u = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public a b(com.facebook.cache.disk.b bVar) {
            this.w = bVar;
            return this;
        }

        public a a(com.facebook.imagepipeline.e.d dVar) {
            this.z = dVar;
            return this;
        }

        public k.a a() {
            return this.B;
        }

        public i b() {
            return new i(this);
        }
    }
}
