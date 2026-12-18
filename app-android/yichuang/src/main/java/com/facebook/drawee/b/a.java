package com.facebook.drawee.b;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.facebook.b.f;
import com.facebook.common.internal.k;
import com.facebook.drawee.a.a;
import com.facebook.drawee.f.a_;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import com.facebook.drawee.a.b;
import com.facebook.drawee.b.b;

/* compiled from: AbstractDraweeController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a<T, INFO> implements a.InterfaceC0118a, a.InterfaceC0121a, com.facebook.drawee.g.a {
    private static final Class<?> a = a.class;
    private final com.facebook.drawee.a.b b;
    private final com.facebook.drawee.a.a c;
    private final Executor d;

    @Nullable
    private com.facebook.drawee.a.c e;

    @Nullable
    private com.facebook.drawee.f.a f;

    @Nullable
    private e<INFO> g;

    @Nullable
    private f h;

    @Nullable
    private com.facebook.drawee.g.c i;

    @Nullable
    private Drawable j;
    private String k;
    private Object l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;

    @Nullable
    private String r;

    @Nullable
    private com.facebook.b.c<T> s;

    @Nullable
    private T t;

    @Nullable
    private Drawable u;
    private boolean v;
    private com.facebook.imagepipeline.k.b w;
    private com.facebook.imagepipeline.a x;

    public abstract void a(@Nullable Drawable drawable);

    public abstract void a(@Nullable T t);

    public void a(String str, T t) {
    }

    public abstract com.facebook.b.c<T> c();

    @Nullable
    public abstract INFO c(T t);

    public abstract Drawable d(T t);

    public T e() {
        return null;
    }

    static /* synthetic */ void a(a aVar, String str, com.facebook.b.c cVar, float f, boolean z) {
        aVar.a(str, (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), f, z);
    }

    static /* synthetic */ void a(a aVar, String str, com.facebook.b.c cVar, Object obj, float f, boolean z, boolean z2, boolean z3) {
        aVar.a(str, (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), obj, f, z, z2, z3);
    }

    static /* synthetic */ void a(a aVar, String str, com.facebook.b.c cVar, Throwable th, boolean z) {
        aVar.a(str, (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), th, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractDraweeController.java */
    /* renamed from: com.facebook.drawee.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0119a<INFO> extends g<INFO> {
        private C0119a() {
        }

        public static <INFO> C0119a<INFO> a(e<? super INFO> eVar, e<? super INFO> eVar2) {
            e<? super INFO> eVar3 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            e<? super INFO> eVar4 = (e) ZeusTransformUtils.wrapperContextForParams(eVar2, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("AbstractDraweeController#createInternal");
            }
            C0119a<INFO> c0119a = new C0119a<>();
            c0119a.a(eVar3);
            c0119a.a(eVar4);
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
            return c0119a;
        }
    }

    public a(com.facebook.drawee.a.a aVar, Executor executor, String str, Object obj) {
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = com.facebook.drawee.a.b.a();
        this.v = true;
        this.c = aVar;
        this.d = executor2;
        b(str, obj);
    }

    public void a(String str, Object obj, com.facebook.imagepipeline.k.b bVar) {
        this.w = bVar;
        b(str, obj);
        this.v = false;
    }

    private synchronized void b(String str, Object obj) {
        com.facebook.drawee.a.a aVar;
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("AbstractDraweeController#init");
        }
        this.b.a(b.a.ON_INIT_CONTROLLER);
        if (!this.v && (aVar = this.c) != null) {
            aVar.b(this);
        }
        this.m = false;
        this.o = false;
        a();
        this.q = false;
        com.facebook.drawee.a.c cVar = this.e;
        if (cVar != null) {
            cVar.a();
        }
        com.facebook.drawee.f.a aVar2 = this.f;
        if (aVar2 != null) {
            aVar2.a();
            this.f.a(this);
        }
        if (ZeusTransformUtils.instanceOf(this.g, C0119a.class)) {
            ((C0119a) ZeusTransformUtils.preCheckCast(this.g, C0119a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        } else {
            this.g = null;
        }
        this.h = null;
        com.facebook.drawee.g.c cVar2 = this.i;
        if (cVar2 != null) {
            cVar2.b();
            this.i.a((Drawable) null);
            this.i = null;
        }
        this.j = null;
        if (com.facebook.common.d.a_.a(2)) {
            com.facebook.common.d.a_.a(a, "controller %x %s -> %s: initialize", Integer.valueOf(System.identityHashCode(this)), this.k, str);
        }
        this.k = str;
        this.l = obj;
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
    }

    @Override // com.facebook.drawee.a.a.InterfaceC0118a
    public void f() {
        this.b.a(b.a.ON_RELEASE_CONTROLLER);
        com.facebook.drawee.a.c cVar = this.e;
        if (cVar != null) {
            cVar.b();
        }
        com.facebook.drawee.f.a aVar = this.f;
        if (aVar != null) {
            aVar.b();
        }
        com.facebook.drawee.g.c cVar2 = this.i;
        if (cVar2 != null) {
            cVar2.b();
        }
        a();
    }

    private void a() {
        boolean z = this.n;
        this.n = false;
        this.p = false;
        com.facebook.b.c<T> cVar = this.s;
        if (cVar != null) {
            cVar.h();
            this.s = null;
        }
        Drawable drawable = this.u;
        if (drawable != null) {
            a(drawable);
        }
        if (this.r != null) {
            this.r = null;
        }
        this.u = null;
        T t = this.t;
        if (t != null) {
            c("release", t);
            a((a<T, INFO>) this.t);
            this.t = null;
        }
        if (z) {
            j().onRelease(this.k);
        }
    }

    public String g() {
        return this.k;
    }

    public com.facebook.drawee.a.c h() {
        if (this.e == null) {
            this.e = new com.facebook.drawee.a.c();
        }
        return this.e;
    }

    @Nullable
    public com.facebook.drawee.f.a i() {
        return this.f;
    }

    public void a(@Nullable com.facebook.drawee.f.a aVar) {
        this.f = aVar;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public void b(boolean z) {
        this.q = z;
    }

    public void a(@Nullable String str) {
        this.r = str;
    }

    public void a(e<? super INFO> eVar) {
        e<INFO> eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(eVar2);
        if (ZeusTransformUtils.instanceOf(this.g, C0119a.class)) {
            ((C0119a) ZeusTransformUtils.preCheckCast(this.g, C0119a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(eVar2);
            return;
        }
        e<INFO> eVar3 = this.g;
        if (eVar3 != null) {
            this.g = C0119a.a(eVar3, eVar2);
        } else {
            this.g = eVar2;
        }
    }

    public void b(e<? super INFO> eVar) {
        e<INFO> eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(eVar2);
        if (ZeusTransformUtils.instanceOf(this.g, C0119a.class)) {
            ((C0119a) ZeusTransformUtils.preCheckCast(this.g, C0119a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(eVar2);
        } else if (this.g == eVar2) {
            this.g = null;
        }
    }

    public e<INFO> j() {
        e<INFO> eVar = this.g;
        return eVar == null ? c.getNoOpListener() : eVar;
    }

    public void a(@Nullable f fVar) {
        this.h = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.facebook.drawee.g.a
    @Nullable
    public com.facebook.drawee.g.b k() {
        return this.i;
    }

    @Override // com.facebook.drawee.g.a
    public void a(@Nullable com.facebook.drawee.g.b bVar) {
        com.facebook.drawee.g.b bVar2 = (com.facebook.drawee.g.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.drawee.g.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.facebook.common.d.a_.a(2)) {
            com.facebook.common.d.a_.a(a, "controller %x %s: setHierarchy: %s", Integer.valueOf(System.identityHashCode(this)), this.k, bVar2);
        }
        this.b.a(bVar2 != null ? b.a.ON_SET_HIERARCHY : b.a.ON_CLEAR_HIERARCHY);
        if (this.n) {
            this.c.b(this);
            f();
        }
        com.facebook.drawee.g.c cVar = this.i;
        if (cVar != null) {
            cVar.a((Drawable) null);
            this.i = null;
        }
        if (bVar2 != null) {
            com.facebook.common.internal.h.a(ZeusTransformUtils.instanceOf(bVar2, com.facebook.drawee.g.c.class));
            com.facebook.drawee.g.c cVar2 = (com.facebook.drawee.g.c) ZeusTransformUtils.preCheckCast(bVar2, com.facebook.drawee.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.i = cVar2;
            cVar2.a(this.j);
        }
    }

    public void b(@Nullable Drawable drawable) {
        this.j = drawable;
        com.facebook.drawee.g.c cVar = this.i;
        if (cVar != null) {
            cVar.a(drawable);
        }
    }

    @Nullable
    public Drawable l() {
        return this.j;
    }

    @Override // com.facebook.drawee.g.a
    public void m() {
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("AbstractDraweeController#onAttach");
        }
        if (com.facebook.common.d.a_.a(2)) {
            com.facebook.common.d.a_.a(a, "controller %x %s: onAttach: %s", Integer.valueOf(System.identityHashCode(this)), this.k, this.n ? "request already submitted" : "request needs submit");
        }
        this.b.a(b.a.ON_ATTACH_CONTROLLER);
        com.facebook.common.internal.h.a(this.i);
        this.c.b(this);
        this.m = true;
        if (!this.n) {
            q();
        }
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
    }

    @Override // com.facebook.drawee.g.a
    public void n() {
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("AbstractDraweeController#onDetach");
        }
        if (com.facebook.common.d.a_.a(2)) {
            com.facebook.common.d.a_.a(a, "controller %x %s: onDetach", Integer.valueOf(System.identityHashCode(this)), this.k);
        }
        this.b.a(b.a.ON_DETACH_CONTROLLER);
        this.m = false;
        this.c.a(this);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
    }

    @Override // com.facebook.drawee.g.a
    public boolean a(MotionEvent motionEvent) {
        if (com.facebook.common.d.a_.a(2)) {
            com.facebook.common.d.a_.a(a, "controller %x %s: onTouchEvent %s", Integer.valueOf(System.identityHashCode(this)), this.k, motionEvent);
        }
        com.facebook.drawee.f.a aVar = this.f;
        if (aVar == null) {
            return false;
        }
        if (!aVar.c() && !o()) {
            return false;
        }
        this.f.a(motionEvent);
        return true;
    }

    public boolean o() {
        return b();
    }

    private boolean b() {
        com.facebook.drawee.a.c cVar;
        return this.p && (cVar = this.e) != null && cVar.c();
    }

    @Override // com.facebook.drawee.f.a_.InterfaceC0121a
    public boolean p() {
        if (com.facebook.common.d.a_.a(2)) {
            com.facebook.common.d.a_.a(a, "controller %x %s: onClick", Integer.valueOf(System.identityHashCode(this)), this.k);
        }
        if (!b()) {
            return false;
        }
        this.e.d();
        this.i.b();
        q();
        return true;
    }

    public void q() {
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("AbstractDraweeController#submitRequest");
        }
        T e = e();
        if (e != null) {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("AbstractDraweeController#submitRequest->cache");
            }
            this.s = null;
            this.n = true;
            this.p = false;
            this.b.a(b.a.ON_SUBMIT_CACHE_HIT);
            j().onSubmit(this.k, this.l);
            a(this.k, (String) e);
            a(this.k, this.s, e, 1.0f, true, true, true);
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
                return;
            }
            return;
        }
        this.b.a(b.a.ON_DATASOURCE_SUBMIT);
        j().onSubmit(this.k, this.l);
        this.i.a(0.0f, true);
        this.n = true;
        this.p = false;
        this.s = c();
        if (com.facebook.common.d.a_.a(2)) {
            com.facebook.common.d.a_.a(a, "controller %x %s: submitRequest: dataSource: %x", Integer.valueOf(System.identityHashCode(this)), this.k, Integer.valueOf(System.identityHashCode(this.s)));
        }
        final String str = this.k;
        final boolean c = this.s.c();
        this.s.a(new com.facebook.b.b<T>() { // from class: com.facebook.drawee.b.a.1
            @Override // com.facebook.b.b
            public void onNewResultImpl(com.facebook.b.c<T> cVar) {
                com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                boolean b = cVar2.b();
                boolean j = cVar2.j();
                float g = cVar2.g();
                Object d = cVar2.d();
                if (d != null) {
                    a.a(a.this, str, cVar2, d, g, b, c, j);
                } else if (b) {
                    a.a(a.this, str, cVar2, (Throwable) new NullPointerException(), true);
                }
            }

            @Override // com.facebook.b.b
            public void onFailureImpl(com.facebook.b.c<T> cVar) {
                com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                a.a(a.this, str, cVar2, cVar2.f(), true);
            }

            @Override // com.facebook.b.b, com.facebook.b.e
            public void onProgressUpdate(com.facebook.b.c<T> cVar) {
                com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                boolean b = cVar2.b();
                a.a(a.this, str, cVar2, cVar2.g(), b);
            }
        }, this.d);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
    }

    private void a(String str, com.facebook.b.c<T> cVar, @Nullable T t, float f, boolean z, boolean z2, boolean z3) {
        com.facebook.b.c<T> cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("AbstractDraweeController#onNewResultInternal");
            }
            if (!a(str, (com.facebook.b.c) cVar2)) {
                c("ignore_old_datasource @ onNewResult", t);
                a((a<T, INFO>) t);
                cVar2.h();
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                    return;
                }
                return;
            }
            this.b.a(z ? b.a.ON_DATASOURCE_RESULT : b.a.ON_DATASOURCE_RESULT_INT);
            try {
                Drawable d = d(t);
                T t2 = this.t;
                Drawable drawable = this.u;
                this.t = t;
                this.u = d;
                if (ZeusTransformUtils.instanceOf(cVar2, glide.a_.class)) {
                    k<com.facebook.b.c<T>> k = ((glide.a) ZeusTransformUtils.preCheckCast(cVar2, glide.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).k();
                    if (ZeusTransformUtils.instanceOf(k, b.AbstractC0120b.class)) {
                        Object a2 = ((b.AbstractC0120b) ZeusTransformUtils.preCheckCast(k, b.AbstractC0120b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
                        if (this.w == null && a2 != null) {
                            com.facebook.imagepipeline.k.b bVar = (com.facebook.imagepipeline.k.b) ZeusTransformUtils.preCheckCast(a2, com.facebook.imagepipeline.k.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            this.w = bVar;
                            bVar.a(this.x);
                        }
                    }
                }
                HashMap hashMap = new HashMap();
                hashMap.put("drawableWidth", Integer.valueOf(d.getIntrinsicWidth()));
                hashMap.put("drawableHeight", Integer.valueOf(d.getIntrinsicHeight()));
                hashMap.put("scene_tag", this.l);
                try {
                    if (z) {
                        c("set_final_result @ onNewResult", t);
                        this.s = null;
                        this.i.a(d, 1.0f, z2);
                        e<INFO> j = j();
                        if (ZeusTransformUtils.instanceOf(j, c.class)) {
                            ((c) ZeusTransformUtils.preCheckCast(j, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onFinalImageSet(str, c(t), r(), s(), hashMap);
                        }
                        j().onFinalImageSet(str, c(t), r());
                    } else if (z3) {
                        c("set_temporary_result @ onNewResult", t);
                        this.i.a(d, 1.0f, z2);
                        j().onFinalImageSet(str, c(t), r());
                    } else {
                        c("set_intermediate_result @ onNewResult", t);
                        this.i.a(d, f, z2);
                        j().onIntermediateImageSet(str, c(t));
                    }
                    if (drawable != null && drawable != d) {
                        a(drawable);
                    }
                    if (t2 != null && t2 != t) {
                        c("release_previous_result @ onNewResult", t2);
                        a((a<T, INFO>) t2);
                    }
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                    }
                } catch (Throwable th) {
                    if (drawable != null && drawable != d) {
                        a(drawable);
                    }
                    if (t2 != null && t2 != t) {
                        c("release_previous_result @ onNewResult", t2);
                        a((a<T, INFO>) t2);
                    }
                    throw th;
                }
            } catch (Exception e) {
                c("drawable_failed @ onNewResult", t);
                a((a<T, INFO>) t);
                a(str, cVar2, e, z);
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                }
            }
        } catch (Throwable th2) {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
            throw th2;
        }
    }

    private void a(String str, com.facebook.b.c<T> cVar, Throwable th, boolean z) {
        Drawable drawable;
        com.facebook.b.c<T> cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("AbstractDraweeController#onFailureInternal");
        }
        if (!a(str, (com.facebook.b.c) cVar2)) {
            a("ignore_old_datasource @ onFailure", th);
            cVar2.h();
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
                return;
            }
            return;
        }
        this.b.a(z ? b.a.ON_DATASOURCE_FAILURE : b.a.ON_DATASOURCE_FAILURE_INT);
        if (z) {
            a("final_failed @ onFailure", th);
            this.s = null;
            this.p = true;
            if (this.q && (drawable = this.u) != null) {
                this.i.a(drawable, 1.0f, true);
            } else if (b()) {
                this.i.b(th);
            } else {
                this.i.a(th);
            }
            j().onFailure(this.k, th);
        } else {
            a("intermediate_failed @ onFailure", th);
            j().onIntermediateImageFailed(this.k, th);
        }
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
    }

    private void a(String str, com.facebook.b.c<T> cVar, float f, boolean z) {
        com.facebook.b.c<T> cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!a(str, (com.facebook.b.c) cVar2)) {
            a("ignore_old_datasource @ onProgress", (Throwable) null);
            cVar2.h();
        } else {
            if (z) {
                return;
            }
            this.i.a(f, false);
        }
    }

    private boolean a(String str, com.facebook.b.c<T> cVar) {
        com.facebook.b.c<T> cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cVar2 == null && this.s == null) {
            return true;
        }
        return str.equals(this.k) && cVar2 == this.s && this.n;
    }

    private void c(String str, T t) {
        if (com.facebook.common.d.a_.a(2)) {
            com.facebook.common.d.a_.a(a, "controller %x %s: %s: image: %s %x", Integer.valueOf(System.identityHashCode(this)), this.k, str, e(t), Integer.valueOf(b((a<T, INFO>) t)));
        }
    }

    private void a(String str, Throwable th) {
        if (com.facebook.common.d.a_.a(2)) {
            com.facebook.common.d.a_.a(a, "controller %x %s: %s: failure: %s", Integer.valueOf(System.identityHashCode(this)), this.k, str, th);
        }
    }

    @Override // com.facebook.drawee.g.a
    @Nullable
    public Animatable r() {
        if (ZeusTransformUtils.instanceOf(this.u, Animatable.class)) {
            return (Animatable) ZeusTransformUtils.preCheckCast(this.u, Animatable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public String e(@Nullable T t) {
        return t != null ? t.getClass().getSimpleName() : "<null>";
    }

    public int b(@Nullable T t) {
        return System.identityHashCode(t);
    }

    public String toString() {
        return com.facebook.common.internal.g.a(this).a("isAttached", this.m).a("isRequestSubmitted", this.n).a("hasFetchFailed", this.p).a("fetchedImage", b((a<T, INFO>) this.t)).a(EventForwardLoader.KEY_EVENT_FORWARD_EVENTS, this.b.toString()).toString();
    }

    public com.facebook.imagepipeline.k.b s() {
        return this.w;
    }

    public void a(com.facebook.imagepipeline.a aVar) {
        this.x = aVar;
    }
}
