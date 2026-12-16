package com.facebook.imagepipeline.core;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.c.p;
import com.facebook.imagepipeline.producers.aa;
import com.facebook.imagepipeline.producers.ab;
import com.facebook.imagepipeline.producers.ac;
import com.facebook.imagepipeline.producers.ae;
import com.facebook.imagepipeline.producers.af;
import com.facebook.imagepipeline.producers.ag;
import com.facebook.imagepipeline.producers.ah;
import com.facebook.imagepipeline.producers.ai;
import com.facebook.imagepipeline.producers.aj;
import com.facebook.imagepipeline.producers.an;
import com.facebook.imagepipeline.producers.ap;
import com.facebook.imagepipeline.producers.aq;
import com.facebook.imagepipeline.producers.ar;
import com.facebook.imagepipeline.producers.as;
import com.facebook.imagepipeline.producers.av;
import com.facebook.imagepipeline.producers.aw;
import com.facebook.imagepipeline.producers.ax;
import com.facebook.imagepipeline.producers.ay;
import com.facebook.imagepipeline.producers.az;
import com.facebook.imagepipeline.producers.ba;
import com.facebook.imagepipeline.producers.bc;
import com.facebook.imagepipeline.producers.q;
import com.facebook.imagepipeline.producers.r;
import com.facebook.imagepipeline.producers.v;
import com.facebook.imagepipeline.producers.w;
import com.facebook.imagepipeline.producers.x;
import com.facebook.imagepipeline.producers.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: ProducerFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class n {
    private ContentResolver a;
    private Resources b;
    private AssetManager c;
    private final com.facebook.common.f.a d;
    private final com.facebook.imagepipeline.e.c e;
    private final com.facebook.imagepipeline.e.e f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final e j;
    private final com.facebook.common.f.i k;
    private final com.facebook.imagepipeline.c.e l;
    private final com.facebook.imagepipeline.c.e m;
    private final HashMap<String, com.facebook.imagepipeline.c.e> n;
    private final p<com.facebook.cache.a.d, com.facebook.common.f.h> o;
    private final p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> p;
    private final com.facebook.imagepipeline.c.f q;
    private final com.facebook.imagepipeline.b.f r;
    private final int s;
    private final int t;
    private boolean u;
    private final int v;

    public n(Context context, com.facebook.common.f.a aVar, com.facebook.imagepipeline.e.c cVar, com.facebook.imagepipeline.e.e eVar, boolean z, boolean z2, boolean z3, e eVar2, com.facebook.common.f.i iVar, p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> pVar, p<com.facebook.cache.a.d, com.facebook.common.f.h> pVar2, com.facebook.imagepipeline.c.e eVar3, com.facebook.imagepipeline.c.e eVar4, HashMap<String, com.facebook.imagepipeline.c.e> hashMap, com.facebook.imagepipeline.c.f fVar, com.facebook.imagepipeline.b.f fVar2, int i, int i2, boolean z4, int i3) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.f.a aVar2 = (com.facebook.common.f.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.common.f.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.e.c cVar2 = (com.facebook.imagepipeline.e.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.e.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.e.e eVar5 = (com.facebook.imagepipeline.e.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.facebook.imagepipeline.e.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        e eVar6 = (e) ZeusTransformUtils.wrapperContextForParams(eVar2, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.f.i iVar2 = (com.facebook.common.f.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.common.f.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> pVar3 = (p) ZeusTransformUtils.wrapperContextForParams(pVar, p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        p<com.facebook.cache.a.d, com.facebook.common.f.h> pVar4 = (p) ZeusTransformUtils.wrapperContextForParams(pVar2, p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.c.f fVar3 = (com.facebook.imagepipeline.c.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContentResolver();
        this.b = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAssets();
        this.d = aVar2;
        this.e = cVar2;
        this.f = eVar5;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = eVar6;
        this.k = iVar2;
        this.p = pVar3;
        this.o = pVar4;
        this.l = eVar3;
        this.m = eVar4;
        this.n = hashMap;
        this.q = fVar3;
        this.r = fVar2;
        this.s = i;
        this.t = i2;
        this.u = z4;
        this.v = i3;
    }

    public static com.facebook.imagepipeline.producers.a a(aj<com.facebook.imagepipeline.g.e> ajVar) {
        return new com.facebook.imagepipeline.producers.a((aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public com.facebook.imagepipeline.producers.f b(aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar) {
        return new com.facebook.imagepipeline.producers.f(this.p, this.q, (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public com.facebook.imagepipeline.producers.g c(aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar) {
        return new com.facebook.imagepipeline.producers.g(this.q, (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public com.facebook.imagepipeline.producers.h d(aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar) {
        return new com.facebook.imagepipeline.producers.h(this.p, this.q, (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static com.facebook.imagepipeline.producers.j a(aj<com.facebook.imagepipeline.g.e> ajVar, aj<com.facebook.imagepipeline.g.e> ajVar2) {
        return new com.facebook.imagepipeline.producers.j((aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (aj) ZeusTransformUtils.wrapperContextForParams(ajVar2, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public com.facebook.imagepipeline.producers.k a() {
        return new com.facebook.imagepipeline.producers.k(this.k);
    }

    public com.facebook.imagepipeline.producers.l e(aj<com.facebook.imagepipeline.g.e> ajVar) {
        return new com.facebook.imagepipeline.producers.l(this.d, this.j.c(), this.e, this.f, this.g, this.h, this.i, (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.v);
    }

    public com.facebook.imagepipeline.producers.n f(aj<com.facebook.imagepipeline.g.e> ajVar) {
        return new com.facebook.imagepipeline.producers.n(this.l, this.m, this.n, this.q, (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public ar g(aj<com.facebook.imagepipeline.g.e> ajVar) {
        return new ar(this.l, this.m, this.n, this.q, (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public com.facebook.imagepipeline.producers.o h(aj<com.facebook.imagepipeline.g.e> ajVar) {
        return new com.facebook.imagepipeline.producers.o(this.l, this.m, this.n, this.q, (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public ag i(aj<com.facebook.imagepipeline.g.e> ajVar) {
        return new ag(this.l, this.q, this.k, this.d, (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public q j(aj<com.facebook.imagepipeline.g.e> ajVar) {
        return new q(this.q, (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public q k(aj<com.facebook.imagepipeline.g.e> ajVar) {
        return new aq(this.q, (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public r l(aj<com.facebook.imagepipeline.g.e> ajVar) {
        return new r(this.o, this.q, (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public v b() {
        return new v(this.j.a(), this.k, this.c);
    }

    public w c() {
        return new w(this.j.a(), this.k, this.a);
    }

    public x d() {
        return new x(this.j.a(), this.k, this.a);
    }

    public y e() {
        return new y(this.j.a(), this.k, this.a);
    }

    public az a(ba<com.facebook.imagepipeline.g.e>[] baVarArr) {
        return new az(baVarArr);
    }

    public aa f() {
        return new aa(this.j.a(), this.k);
    }

    public an g() {
        return new an(this.j.a(), this.k, this.a);
    }

    public ab h() {
        return new ab(this.j.a(), this.k, this.b);
    }

    public ac i() {
        return new ac(this.j.a(), this.a);
    }

    public ae a(af afVar) {
        return new ae(this.k, this.d, (af) ZeusTransformUtils.wrapperContextForParams(afVar, af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public ah m(aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar) {
        return new ah(this.p, this.q, (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public ai n(aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar) {
        return new ai((aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.r, this.j.d());
    }

    public ap a(aj<com.facebook.imagepipeline.g.e> ajVar, boolean z, com.facebook.imagepipeline.transcoder.c cVar) {
        return new ap(this.j.d(), this.k, (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z, (com.facebook.imagepipeline.transcoder.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.transcoder.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public as b(aj<com.facebook.imagepipeline.g.e> ajVar, boolean z, com.facebook.imagepipeline.transcoder.c cVar) {
        return new as(this.j.d(), this.k, (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z, (com.facebook.imagepipeline.transcoder.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.transcoder.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.l, this.m, this.q);
    }

    public static <T> av<T> o(aj<T> ajVar) {
        return new av<>((aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public <T> aw<T> a(aj<T> ajVar, ax axVar) {
        return new aw<>((aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), axVar);
    }

    public <T> ay<T> p(aj<T> ajVar) {
        return new ay<>(5, this.j.e(), (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public bc q(aj<com.facebook.imagepipeline.g.e> ajVar) {
        return new bc(this.j.d(), this.k, (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public com.facebook.imagepipeline.producers.i r(aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar) {
        return new com.facebook.imagepipeline.producers.i((aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.s, this.t, this.u);
    }
}
