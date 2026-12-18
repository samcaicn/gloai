package com.facebook.drawee.b;

import android.content.Context;
import android.graphics.drawable.Animatable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.k;
import com.facebook.drawee.b.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nullable;

/* compiled from: AbstractDraweeControllerBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class b<BUILDER extends b<BUILDER, REQUEST, IMAGE, INFO>, REQUEST, IMAGE, INFO> implements com.facebook.drawee.g.d {
    private static final e<Object> a = new c<Object>() { // from class: com.facebook.drawee.b.b.1
        @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
        public void onFinalImageSet(String str, @Nullable Object obj, @Nullable Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (animatable2 != null) {
                animatable2.start();
            }
        }
    };
    private static final NullPointerException b = new NullPointerException("No image request was specified!");
    private static final AtomicLong s = new AtomicLong();
    private final Context c;
    private final Set<e> d;

    @Nullable
    private Object e;

    @Nullable
    private REQUEST f;

    @Nullable
    private REQUEST g;

    @Nullable
    private REQUEST[] h;
    private boolean i;

    @Nullable
    private k<com.facebook.b.c<IMAGE>> j;

    @Nullable
    private e<? super INFO> k;

    @Nullable
    private Set<e> l;

    @Nullable
    private f m;
    private boolean n;
    private boolean o;
    private boolean p;
    private String q;

    @Nullable
    private com.facebook.drawee.g.a r;

    public abstract com.facebook.b.c<IMAGE> a(com.facebook.drawee.g.a aVar, String str, REQUEST request, Object obj, a aVar2);

    public abstract com.facebook.drawee.b.a b();

    public final BUILDER n() {
        return this;
    }

    @Override // com.facebook.drawee.g.d
    public /* synthetic */ com.facebook.drawee.g.d c(@Nullable com.facebook.drawee.g.a aVar) {
        return b((com.facebook.drawee.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public b(Context context, Set<e> set) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Set<e> set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = set2;
        a();
    }

    private void a() {
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = true;
        this.k = null;
        this.m = null;
        this.n = false;
        this.o = false;
        this.r = null;
        this.q = null;
    }

    public BUILDER c() {
        a();
        return n();
    }

    public BUILDER a(Object obj) {
        this.e = obj;
        return n();
    }

    @Nullable
    public Object d() {
        return this.e;
    }

    public BUILDER b(REQUEST request) {
        this.f = request;
        return n();
    }

    @Nullable
    public REQUEST e() {
        return this.f;
    }

    public BUILDER c(REQUEST request) {
        this.g = request;
        return n();
    }

    public BUILDER a(REQUEST[] requestArr) {
        return a((Object[]) requestArr, true);
    }

    public BUILDER a(REQUEST[] requestArr, boolean z) {
        com.facebook.common.internal.h.a(requestArr == null || requestArr.length > 0, "No requests specified!");
        this.h = requestArr;
        this.i = z;
        return n();
    }

    public BUILDER a(boolean z) {
        this.n = z;
        return n();
    }

    public BUILDER b(boolean z) {
        this.p = z;
        return n();
    }

    public boolean f() {
        return this.p;
    }

    public BUILDER c(boolean z) {
        this.o = z;
        return n();
    }

    public BUILDER a(e<? super INFO> eVar) {
        this.k = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return n();
    }

    public void a(Set<e> set) {
        this.l = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Nullable
    public f g() {
        return this.m;
    }

    @Nullable
    public String h() {
        return this.q;
    }

    public BUILDER b(@Nullable com.facebook.drawee.g.a aVar) {
        this.r = (com.facebook.drawee.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return n();
    }

    @Nullable
    public com.facebook.drawee.g.a i() {
        return this.r;
    }

    @Override // com.facebook.drawee.g.d
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public com.facebook.drawee.b.a o() {
        REQUEST request;
        k();
        if (this.f == null && this.h == null && (request = this.g) != null) {
            this.f = request;
            this.g = null;
        }
        return l();
    }

    public void k() {
        boolean z = false;
        com.facebook.common.internal.h.b(this.h == null || this.f == null, "Cannot specify both ImageRequest and FirstAvailableImageRequests!");
        if (this.j == null || (this.h == null && this.f == null && this.g == null)) {
            z = true;
        }
        com.facebook.common.internal.h.b(z, "Cannot specify DataSourceSupplier with other ImageRequests! Use one or the other.");
    }

    public com.facebook.drawee.b.a l() {
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("AbstractDraweeControllerBuilder#buildController");
        }
        com.facebook.drawee.b.a b2 = b();
        b2.b(f());
        b2.a(h());
        b2.a(g());
        b(b2);
        a(b2);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        return b2;
    }

    public static String m() {
        return String.valueOf(s.getAndIncrement());
    }

    public k<com.facebook.b.c<IMAGE>> a(com.facebook.drawee.g.a aVar, String str) {
        com.facebook.drawee.g.a aVar2 = (com.facebook.drawee.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        k<com.facebook.b.c<IMAGE>> kVar = this.j;
        if (kVar != null) {
            return kVar;
        }
        k<com.facebook.b.c<IMAGE>> kVar2 = null;
        REQUEST request = this.f;
        if (request != null) {
            kVar2 = a(aVar2, str, request);
        } else {
            REQUEST[] requestArr = this.h;
            if (requestArr != null) {
                kVar2 = a(aVar2, str, requestArr, this.i);
            }
        }
        if (kVar2 != null && this.g != null) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(kVar2);
            arrayList.add(a(aVar2, str, this.g));
            kVar2 = com.facebook.b.g.a(arrayList, false);
        }
        return kVar2 == null ? com.facebook.b.d.b(b) : kVar2;
    }

    public k<com.facebook.b.c<IMAGE>> a(com.facebook.drawee.g.a aVar, String str, REQUEST[] requestArr, boolean z) {
        com.facebook.drawee.g.a aVar2 = (com.facebook.drawee.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList arrayList = new ArrayList(requestArr.length * 2);
        if (z) {
            for (REQUEST request : requestArr) {
                arrayList.add(a(aVar2, str, (String) request, a.BITMAP_MEMORY_CACHE));
            }
        }
        for (REQUEST request2 : requestArr) {
            arrayList.add(a(aVar2, str, request2));
        }
        return com.facebook.b.f.a(arrayList);
    }

    public k<com.facebook.b.c<IMAGE>> a(com.facebook.drawee.g.a aVar, String str, REQUEST request) {
        return a((com.facebook.drawee.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, (String) request, a.FULL_FETCH);
    }

    public k<com.facebook.b.c<IMAGE>> a(com.facebook.drawee.g.a aVar, String str, REQUEST request, a aVar2) {
        return new b<BUILDER, REQUEST, IMAGE, INFO>.AbstractC0120b<com.facebook.b.c<IMAGE>>(this, request, (com.facebook.drawee.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, d(), aVar2) { // from class: com.facebook.drawee.b.b.2
            final /* synthetic */ Object a;
            final /* synthetic */ com.facebook.drawee.g.a b;
            final /* synthetic */ String c;
            final /* synthetic */ Object d;
            final /* synthetic */ a e;
            final /* synthetic */ b f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
                com.facebook.drawee.g.a aVar3 = (com.facebook.drawee.g.a) ZeusTransformUtils.wrapperContextForParams(r5, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.f = this;
                this.b = aVar3;
                this.c = str;
                this.d = r7;
                this.e = aVar2;
            }

            @Override // com.facebook.drawee.b.b.AbstractC0120b
            public REQUEST a() {
                return (REQUEST) this.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.facebook.common.internal.k
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public com.facebook.b.c<IMAGE> get() {
                return this.f.a(this.b, this.c, this.a, this.d, this.e);
            }

            public String toString() {
                return com.facebook.common.internal.g.a(this).a("request", this.a.toString()).toString();
            }
        };
    }

    /* compiled from: AbstractDraweeControllerBuilder.java */
    /* renamed from: com.facebook.drawee.b.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public abstract class AbstractC0120b<D> implements k<com.facebook.b.c<IMAGE>> {
        public abstract REQUEST a();

        public AbstractC0120b() {
        }
    }

    public void a(com.facebook.drawee.b.a aVar) {
        Set<e> set = this.d;
        if (set != null) {
            Iterator<e> it = set.iterator();
            while (it.hasNext()) {
                aVar.a((e) ZeusTransformUtils.preCheckCast(it.next(), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        e<? super INFO> eVar = this.k;
        if (eVar != null) {
            aVar.a((e) eVar);
        }
        Set<e> set2 = this.l;
        if (set2 != null && set2.size() != 0) {
            Iterator<e> it2 = this.l.iterator();
            while (it2.hasNext()) {
                aVar.a((e) ZeusTransformUtils.preCheckCast(it2.next(), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        e<INFO> j = aVar.j();
        if (j != null && ZeusTransformUtils.instanceOf(j, c.class)) {
            ((c) ZeusTransformUtils.preCheckCast(j, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onControllerStart((com.facebook.imagepipeline.k.b) ZeusTransformUtils.preCheckCast(e(), com.facebook.imagepipeline.k.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), System.currentTimeMillis());
        }
        if (this.o) {
            aVar.a((e) a);
        }
    }

    public void b(com.facebook.drawee.b.a aVar) {
        if (this.n) {
            aVar.h().a(this.n);
            c(aVar);
        }
    }

    public void c(com.facebook.drawee.b.a aVar) {
        if (aVar.i() == null) {
            aVar.a(com.facebook.drawee.f.a_.a(this.c));
        }
    }

    public Context getContext() {
        return this.c;
    }

    /* compiled from: AbstractDraweeControllerBuilder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum a {
        FULL_FETCH,
        DISK_CACHE,
        BITMAP_MEMORY_CACHE;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}
