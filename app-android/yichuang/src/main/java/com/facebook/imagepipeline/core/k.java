package com.facebook.imagepipeline.core;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.facebook.common.k.b;
import com.facebook.imagepipeline.c.p;
import com.facebook.imagepipeline.core.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: ImagePipelineExperiments.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k {
    private final boolean a;
    private final b.a b;
    private final boolean c;
    private final com.facebook.common.k.b d;
    private final boolean e;
    private final boolean f;
    private final int g;
    private final int h;
    private boolean i;
    private final int j;
    private final boolean k;
    private final boolean l;
    private final c m;
    private final com.facebook.common.internal.k<Boolean> n;
    private final boolean o;
    private final boolean p;

    /* compiled from: ImagePipelineExperiments.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface c {
        n a(Context context, com.facebook.common.f.a aVar, com.facebook.imagepipeline.e.c cVar, com.facebook.imagepipeline.e.e eVar, boolean z, boolean z2, boolean z3, e eVar2, com.facebook.common.f.i iVar, p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> pVar, p<com.facebook.cache.a.d, com.facebook.common.f.h> pVar2, com.facebook.imagepipeline.c.e eVar3, com.facebook.imagepipeline.c.e eVar4, HashMap<String, com.facebook.imagepipeline.c.e> hashMap, com.facebook.imagepipeline.c.f fVar, com.facebook.imagepipeline.b_.f fVar2, int i, int i2, boolean z4, int i3);
    }

    private k(a aVar) {
        this.a = aVar.f;
        this.b = aVar.g;
        this.c = aVar.h;
        this.d = aVar.i;
        this.e = aVar.j;
        this.f = aVar.k;
        this.g = aVar.l;
        this.h = aVar.m;
        this.i = aVar.a;
        this.j = aVar.n;
        this.k = aVar.o;
        this.l = aVar.p;
        if (aVar.q == null) {
            this.m = new b();
        } else {
            this.m = aVar.q;
        }
        this.n = aVar.b;
        this.o = aVar.c;
        this.p = aVar.d;
    }

    public boolean a() {
        return this.e;
    }

    public boolean b() {
        return this.a;
    }

    public boolean c() {
        return this.c;
    }

    public b.a d() {
        return this.b;
    }

    public com.facebook.common.k.b e() {
        return this.d;
    }

    public boolean f() {
        return this.f;
    }

    public int g() {
        return this.g;
    }

    public int h() {
        return this.h;
    }

    public boolean i() {
        return this.k;
    }

    public boolean j() {
        return this.l;
    }

    public c k() {
        return this.m;
    }

    public boolean l() {
        return this.i;
    }

    public int m() {
        return this.j;
    }

    public boolean n() {
        return this.o;
    }

    public boolean o() {
        return this.p;
    }

    /* compiled from: ImagePipelineExperiments.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        public com.facebook.common.internal.k<Boolean> b;
        public boolean c;
        public boolean d;
        private final i.a e;
        private b.a g;
        private com.facebook.common.k.b i;
        private c q;
        private boolean f = false;
        private boolean h = false;
        private boolean j = false;
        private boolean k = false;
        private int l = 0;
        private int m = 0;
        public boolean a = false;
        private int n = Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O;
        private boolean o = false;
        private boolean p = false;

        public a(i.a aVar) {
            this.e = aVar;
        }

        public i.a a(boolean z) {
            this.d = z;
            return this.e;
        }

        public k a() {
            return new k(this);
        }
    }

    /* compiled from: ImagePipelineExperiments.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b implements c {
        @Override // com.facebook.imagepipeline.core.k.c
        public n a(Context context, com.facebook.common.f.a aVar, com.facebook.imagepipeline.e.c cVar, com.facebook.imagepipeline.e.e eVar, boolean z, boolean z2, boolean z3, e eVar2, com.facebook.common.f.i iVar, p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> pVar, p<com.facebook.cache.a.d, com.facebook.common.f.h> pVar2, com.facebook.imagepipeline.c.e eVar3, com.facebook.imagepipeline.c.e eVar4, HashMap<String, com.facebook.imagepipeline.c.e> hashMap, com.facebook.imagepipeline.c.f fVar, com.facebook.imagepipeline.b_.f fVar2, int i, int i2, boolean z4, int i3) {
            return new n((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.facebook.common.f.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.common.f.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.facebook.imagepipeline.e.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.e.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.facebook.imagepipeline.e.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.facebook.imagepipeline.e.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z, z2, z3, (e) ZeusTransformUtils.wrapperContextForParams(eVar2, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.facebook.common.f.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.common.f.i_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (p) ZeusTransformUtils.wrapperContextForParams(pVar, p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (p) ZeusTransformUtils.wrapperContextForParams(pVar2, p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), eVar3, eVar4, hashMap, (com.facebook.imagepipeline.c.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), fVar2, i, i2, z4, i3);
        }
    }
}
