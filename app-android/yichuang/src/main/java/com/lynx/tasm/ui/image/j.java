package com.lynx.tasm.ui.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.drawee.d.q;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.f;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.lynx.tasm.ui.image.b_.d;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import javax.xml.transform.Transformer;

/* compiled from: LynxImageManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class j {
    private static ConcurrentHashMap<String, FrescoImageView.b> K = new ConcurrentHashMap<>();
    private static Handler x = new Handler(Looper.getMainLooper());
    private int A;
    private int B;
    private int C;
    private int D;
    private boolean E;
    private String F;
    private String G;
    private int H;
    private boolean I;
    private Bitmap.Config J;
    protected boolean a;
    e b;
    private final Context c;

    /* renamed from: d, reason: collision with root package name */
    private g f112d;

    /* renamed from: e, reason: collision with root package name */
    private final List<com.lynx.tasm.ui.image.b_.c> f113e;

    /* renamed from: f, reason: collision with root package name */
    private com.lynx.tasm.ui.image.b_.c f114f;

    /* renamed from: g, reason: collision with root package name */
    private com.lynx.tasm.ui.image.b_.c f115g;
    private com.lynx.tasm.ui.image.b_.c h;
    private final com.facebook.drawee.b.b i;
    private com.facebook.imagepipeline.j.a j;
    private com.facebook.drawee.b.e k;
    private com.facebook.drawee.b.e l;
    private final Object m;
    private int n;
    private int o;
    private boolean p;
    private ReadableMap q;
    private q.b r;
    private com.lynx.tasm.behavior.ui.utils.b s;
    private boolean t;
    private com.facebook.drawee.view.b<com.facebook.drawee.e.a> u;
    private a v;
    private com.facebook.imagepipeline.k.b w;
    private String y;
    private int z;

    /* compiled from: LynxImageManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void U_();

        void a(Drawable drawable);

        void a(com.facebook.common.g.a<?> aVar);
    }

    public void a(List<com.facebook.imagepipeline.k.d> list) {
    }

    static /* synthetic */ com.facebook.drawee.b.e a(j jVar, com.facebook.drawee.b.e eVar) {
        com.facebook.drawee.b.e eVar2 = (com.facebook.drawee.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.facebook.drawee.b.e.class, "com.byted.broadcast.lite");
        jVar.k = eVar2;
        return eVar2;
    }

    public j(Context context, com.facebook.drawee.b.b bVar, d dVar, Object obj, a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.f112d = g.RESIZE;
        this.n = 0;
        this.o = 0;
        this.s = null;
        this.t = false;
        this.E = false;
        this.F = null;
        this.G = null;
        this.H = 0;
        this.I = false;
        this.J = null;
        this.c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.r = h.a();
        this.i = bVar;
        this.m = obj;
        this.f113e = new LinkedList();
        this.v = aVar2;
    }

    public j(Context context, com.facebook.drawee.b.b bVar, d dVar, Object obj, a aVar, boolean z) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), bVar, (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"), obj, (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
        this.E = z;
    }

    public void a() {
        this.t = true;
        com.facebook.drawee.view.b<com.facebook.drawee.e.a> bVar = this.u;
        if (bVar != null) {
            bVar.b();
        }
    }

    public void b() {
        this.t = false;
        com.facebook.drawee.view.b<com.facebook.drawee.e.a> bVar = this.u;
        if (bVar != null) {
            bVar.d();
        }
    }

    public void a(int i) {
        if (i == 0) {
            this.j = null;
        } else {
            this.j = new com.facebook.imagepipeline.j.a(i);
        }
        this.a = true;
    }

    public void a(com.lynx.tasm.behavior.ui.utils.b bVar) {
        if (this.s == bVar) {
            if (bVar == null || !bVar.b()) {
                this.a = true;
                return;
            }
            return;
        }
        this.s = bVar;
        this.a = true;
    }

    public void a(q.b bVar) {
        this.r = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, "com.byted.broadcast.lite");
        this.a = true;
    }

    public void a(g gVar) {
        this.f112d = gVar;
        this.a = true;
    }

    public void a(String str) {
        this.F = str;
        this.a = true;
    }

    public void b(String str) {
        this.G = str;
        this.a = true;
    }

    public void c(String str) {
        b(str, false);
    }

    public void d(String str) {
        this.y = str;
        this.z = 1;
        b(str, true);
    }

    private void b(String str, boolean z) {
        if (z) {
            str = com.lynx.tasm.behavior.ui.image.a.a(this.c, str);
        }
        if (this.f113e.isEmpty() || !((com.lynx.tasm.ui.image.b_.c) ZeusTransformUtils.preCheckCast(this.f113e.get(0), com.lynx.tasm.ui.image.b_.c.class, "com.byted.broadcast.lite")).a().equals(str)) {
            this.f113e.clear();
            if (str != null && !str.isEmpty()) {
                com.lynx.tasm.ui.image.b_.c cVar = new com.lynx.tasm.ui.image.b_.c(this.c, str);
                this.f113e.add(cVar);
                if (Uri.EMPTY.equals(cVar.b())) {
                    f(str);
                }
            }
            this.a = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, boolean z) {
        if (z) {
            str = com.lynx.tasm.behavior.ui.image.a.a(this.c, str);
        }
        com.lynx.tasm.ui.image.b_.c cVar = this.f115g;
        if (cVar == null || !cVar.a().equals(str)) {
            if (str != null && !str.isEmpty()) {
                com.lynx.tasm.ui.image.b_.c cVar2 = new com.lynx.tasm.ui.image.b_.c(this.c, str);
                this.f115g = cVar2;
                if (Uri.EMPTY.equals(cVar2.b())) {
                    f(str);
                }
            }
            this.a = true;
        }
    }

    public String c() {
        List<com.lynx.tasm.ui.image.b_.c> list = this.f113e;
        if (list == null || list.size() <= 0 || this.f113e.get(0) == null) {
            return null;
        }
        return ((com.lynx.tasm.ui.image.b_.c) ZeusTransformUtils.preCheckCast(this.f113e.get(0), com.lynx.tasm.ui.image.b_.c.class, "com.byted.broadcast.lite")).b().toString();
    }

    public void a(Bitmap.Config config) {
        this.J = config;
        this.a = true;
    }

    public com.facebook.imagepipeline.k.c a(Uri uri) {
        com.facebook.imagepipeline.k.c a2 = com.facebook.imagepipeline.k.c.a(uri);
        com.lynx.tasm.ui.image.b_.b.a(a2, this.J);
        return a2;
    }

    public com.facebook.imagepipeline.k.b a(com.lynx.tasm.ui.image.b_.c cVar, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, q.b bVar) {
        String str;
        com.facebook.imagepipeline.common.d dVar;
        LinkedList linkedList;
        q.b bVar2 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, "com.byted.broadcast.lite");
        com.facebook.imagepipeline.common.d dVar2 = null;
        if (cVar == null) {
            return null;
        }
        TraceEvent.a("LynxImageManager.createImageRequest");
        if (a(cVar)) {
            dVar2 = new com.facebook.imagepipeline.common.d(i, i2);
        }
        LinkedList linkedList2 = new LinkedList();
        if (this.E) {
            linkedList2.add(new com.lynx.tasm.ui.image.a_.a(cVar.b().toString(), true, i, i2, i3, i4, i5, i6, this.J));
            dVar = dVar2;
            linkedList = linkedList2;
            str = "LynxImageManager.createImageRequest";
        } else {
            str = "LynxImageManager.createImageRequest";
            dVar = dVar2;
            linkedList = linkedList2;
            linkedList.add(new b(cVar.b().toString(), i, i2, i3, i4, i5, i6, fArr, bVar2, this.F, this.G, this.J));
        }
        com.facebook.imagepipeline.j.a aVar = this.j;
        if (aVar != null) {
            linkedList.add(aVar);
        }
        a(linkedList);
        com.facebook.imagepipeline.k.d a2 = k.a(linkedList);
        com.facebook.imagepipeline.k.c a3 = a(cVar.b());
        a3.a(a2).a(dVar).a(true).b(this.p);
        com.lynx.tasm.ui.image.a_.d a4 = com.lynx.tasm.ui.image.a_.d.a(a3, this.q);
        TraceEvent.b(str);
        return a4;
    }

    public void a(int i, int i2, int i3, int i4, int i5, int i6) {
        float[] fArr;
        a(i, i2);
        a(i3, i4, i5, i6);
        if (this.a && !h() && i > 0 && i2 > 0) {
            c(i, i2);
            if (this.f114f == null && this.f115g == null) {
                return;
            }
            TraceEvent.a("LynxImageManager.maybeUpdateView");
            b(i, i2);
            final WeakReference weakReference = new WeakReference(this);
            q.b bVar = this.r;
            com.facebook.drawee.view.b<com.facebook.drawee.e.a> bVar2 = ZeusTransformUtils.instanceOf(this.u, l.class) ? null : this.u;
            com.lynx.tasm.behavior.ui.utils.b bVar3 = this.s;
            if (bVar3 != null) {
                bVar3.a(i, i2);
                fArr = this.s.c();
            } else {
                fArr = null;
            }
            final com.facebook.imagepipeline.k.b a2 = a(this.f114f, i, i2, i3, i4, i5, i6, fArr, bVar);
            this.w = a2;
            com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a3 = l.a(a2);
            if (a3 != null && a3.a() != null) {
                com.facebook.drawee.view.b<com.facebook.drawee.e.a> bVar4 = this.u;
                if (bVar4 != null) {
                    bVar4.d();
                }
                l lVar = new l(a3);
                this.u = lVar;
                if (this.E && lVar.g()) {
                    ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(this.u.f(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite")).a(q.b.a);
                }
                if (this.b != null) {
                    com.lynx.tasm.ui.image.b_.c cVar = this.f114f;
                    if (cVar != null && K.containsKey(cVar.b().toString())) {
                        FrescoImageView.b bVar5 = (FrescoImageView.b) ZeusTransformUtils.preCheckCast(K.get(this.f114f.b().toString()), FrescoImageView.b.class, "com.byted.broadcast.lite");
                        this.b.a(bVar5.a(), bVar5.b());
                    } else {
                        com.facebook.imagepipeline.g.c cVar2 = (com.facebook.imagepipeline.g.c) ZeusTransformUtils.preCheckCast(a3.a(), com.facebook.imagepipeline.g.c.class, "com.byted.broadcast.lite");
                        this.b.a(cVar2.a(), cVar2.b());
                    }
                }
                this.v.a(this.u.h());
                this.a = false;
                TraceEvent.b("LynxImageManager.maybeUpdateView");
                return;
            }
            final String str = this.y;
            float[] fArr2 = fArr;
            final com.facebook.imagepipeline.k.b a4 = a(this.h, i, i2, i3, i4, i5, i6, fArr2, bVar);
            final com.facebook.imagepipeline.k.b a5 = a(this.f115g, i, i2, i3, i4, i5, i6, fArr2, bVar);
            final com.facebook.drawee.view.b<com.facebook.drawee.e.a> bVar6 = bVar2;
            glide.a().a(new Runnable() { // from class: com.lynx.tasm.ui.image.j.1
                @Override // java.lang.Runnable
                public void run() {
                    final com.facebook.drawee.view.b bVar7 = bVar6;
                    if (bVar7 == null) {
                        bVar7 = com.facebook.drawee.view.b.a(new com.facebook.drawee.e.b(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(j.this.c, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite")).a(com.facebook.drawee.e.e.b(0.0f)).r(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(j.this.c, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                    }
                    j.this.i.c();
                    com.facebook.imagepipeline.k.b bVar8 = a4;
                    if (bVar8 == null) {
                        bVar8 = a5;
                    }
                    j.this.i.c(true).a(j.this.m).a(new com.facebook.drawee.b.c() { // from class: com.lynx.tasm.ui.image.j.1.1
                        public void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
                            if (weakReference.get() != null) {
                                ((j) ZeusTransformUtils.preCheckCast(weakReference.get(), j.class, "com.byted.broadcast.lite")).v.U_();
                            }
                            if (ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                                com.facebook.fresco.animation.b.a aVar = (com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite");
                                aVar.a(new com.lynx.tasm.ui.image.a_.c(aVar.b(), j.this.e()));
                                com.lynx.tasm.ui.image.b_.b.a(aVar);
                            }
                        }
                    }).b(a2).c(bVar8);
                    j.a(j.this, (com.facebook.drawee.b.e) new com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f>() { // from class: com.lynx.tasm.ui.image.j.1.2
                        public void onSubmit(String str2, Object obj) {
                        }

                        public /* synthetic */ void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                            a(str2, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
                        }

                        public void a(String str2, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
                            int i7;
                            com.facebook.drawee.view.b bVar9;
                            com.facebook.drawee.e.a aVar;
                            com.facebook.imagepipeline.g.f fVar2 = (com.facebook.imagepipeline.g.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite");
                            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
                            int i8 = 0;
                            if (ZeusTransformUtils.instanceOf(fVar2, com.facebook.imagepipeline.g.d.class) && (bVar9 = bVar7) != null && bVar9.g() && (aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(bVar7.f(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite")) != null) {
                                aVar.a(0);
                            }
                            if (j.this.b != null) {
                                if (j.this.f114f != null && j.K.containsKey(j.this.f114f.b().toString())) {
                                    FrescoImageView.b bVar10 = (FrescoImageView.b) ZeusTransformUtils.preCheckCast(j.K.get(j.this.f114f.b().toString()), FrescoImageView.b.class, "com.byted.broadcast.lite");
                                    i8 = bVar10.a();
                                    i7 = bVar10.b();
                                } else if (fVar2 != null) {
                                    i8 = fVar2.a();
                                    i7 = fVar2.b();
                                } else {
                                    i7 = 0;
                                }
                                j.this.b.a(i8, i7);
                            }
                            if (ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                                com.facebook.fresco.animation.b.a aVar2 = (com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite");
                                aVar2.a(new com.lynx.tasm.ui.image.a_.c(aVar2.b(), j.this.e()));
                                com.lynx.tasm.ui.image.b_.b.a(aVar2);
                            }
                        }

                        public void onFailure(String str2, Throwable th) {
                            if (j.this.e(str)) {
                                return;
                            }
                            LLog.e("FrescoImageView", "onFailed src:" + str + "with reason" + th.getMessage());
                            if (j.this.b != null) {
                                String message = th.getMessage();
                                if (TextUtils.isEmpty(message) && (message = Log.getStackTraceString(th)) != null && message.length() > 200) {
                                    message = message.substring(0, MediaPlayer.MEDIA_PLAYER_OPTION_LOADER_TYPE);
                                }
                                j.this.b.a("Android LynxImageManager loading image failed, and the url is " + j.this.c() + ". The Fresco throw error msg is " + message);
                            }
                        }
                    });
                    if (j.this.l == null) {
                        j.this.i.a(j.this.k);
                    } else {
                        com.facebook.drawee.b.g gVar = new com.facebook.drawee.b.g();
                        gVar.a(j.this.k);
                        gVar.a(j.this.l);
                        j.this.i.a(gVar);
                    }
                    bVar7.a(j.this.i.j());
                    j.this.i.c();
                    if (j.this.E && bVar7.g()) {
                        ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(bVar7.f(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite")).a(q.b.a);
                    }
                    final Drawable h = bVar7.h();
                    j.x.post(new Runnable() { // from class: com.lynx.tasm.ui.image.j.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (a2 != j.this.w) {
                                return;
                            }
                            if (j.this.v != null) {
                                j.this.v.a(h);
                            }
                            if (j.this.u != bVar7) {
                                if (j.this.u != null) {
                                    j.this.u.d();
                                }
                                j.this.u = bVar7;
                                if (j.this.t) {
                                    j.this.u.b();
                                }
                            }
                        }
                    });
                }
            });
            this.a = false;
            TraceEvent.b("LynxImageManager.maybeUpdateView");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(String str) {
        if (str != null && str.equals(this.y) && str.startsWith("http")) {
            int i = this.z;
            this.z = i - 1;
            if (i > 0) {
                b(str, false);
                this.a = true;
                a(this.n, this.o, this.A, this.C, this.B, this.D);
                return true;
            }
        }
        return false;
    }

    public com.facebook.imagepipeline.k.b d() {
        return this.w;
    }

    public void a(int i, int i2) {
        if (this.n == i && this.o == i2) {
            return;
        }
        this.n = i;
        this.o = i2;
        this.a = true;
    }

    public void a(int i, int i2, int i3, int i4) {
        this.A = i;
        this.B = i3;
        this.C = i2;
        this.D = i4;
    }

    public void a(boolean z) {
        this.a = z;
    }

    private boolean h() {
        return this.f113e.size() > 1;
    }

    private void c(int i, int i2) {
        this.f114f = null;
        if (this.f113e.isEmpty()) {
            return;
        }
        if (h()) {
            d.a a2 = com.lynx.tasm.ui.image.b_.d.a(i, i2, this.f113e);
            this.f114f = a2.a();
            this.h = a2.b();
            return;
        }
        this.f114f = (com.lynx.tasm.ui.image.b_.c) ZeusTransformUtils.preCheckCast(this.f113e.get(0), com.lynx.tasm.ui.image.b_.c.class, "com.byted.broadcast.lite");
    }

    private boolean a(com.lynx.tasm.ui.image.b_.c cVar) {
        if (cVar == null) {
            return false;
        }
        return this.f112d == g.AUTO ? com.facebook.common.j.f.d(cVar.b()) || com.facebook.common.j.f.c(cVar.b()) : this.f112d == g.RESIZE;
    }

    private void f(String str) {
        LLog.d("Lynx", "Warning: Image source \"" + str + "\" doesn't exist");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i) {
        this.H = i;
    }

    public int e() {
        return this.H;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LynxImageManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b extends com.lynx.tasm.ui.image.a_.b {
        private String a;

        b(String str, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, q.b bVar, String str2, String str3, Bitmap.Config config) {
            super(str, i, i2, i3, i4, i5, i6, fArr, (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, "com.byted.broadcast.lite"), str2, str3, config);
            this.a = str;
        }

        @Override // com.lynx.tasm.ui.image.a_.b
        public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap, com.facebook.imagepipeline.b_.f fVar) {
            if (!j.K.containsKey(this.a)) {
                j.K.put(this.a, new FrescoImageView.b(bitmap.getWidth(), bitmap.getHeight()));
            }
            return super.a(bitmap, fVar);
        }
    }

    public void b(boolean z) {
        this.I = z;
    }

    public void b(int i, int i2) {
        com.lynx.tasm.ui.image.b_.c cVar = this.f114f;
        if (cVar == null || cVar.a() == null || !this.I || this.c == null) {
            return;
        }
        final String a2 = this.f114f.a();
        com.lynx.tasm.behavior.ui.image.a.a(this.c, (String) null, a2, i, i2, (Transformer) null, new glide.a() { // from class: com.lynx.tasm.ui.image.j.2
            public void a(final Object obj, Throwable th) {
                try {
                    if (ZeusTransformUtils.instanceOf(obj, com.facebook.common.g.a.class)) {
                        Object a3 = ((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(obj, com.facebook.common.g.a.class, "com.byted.broadcast.lite")).a();
                        if (ZeusTransformUtils.instanceOf(a3, Bitmap.class) || ZeusTransformUtils.instanceOf(a3, com.facebook.imagepipeline.g.b.class)) {
                            Runnable runnable = new Runnable() { // from class: com.lynx.tasm.ui.image.j.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (j.this.f114f == null || !a2.equals(j.this.f114f.a())) {
                                        return;
                                    }
                                    j.this.v.a(((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(obj, com.facebook.common.g.a.class, "com.byted.broadcast.lite")).b());
                                }
                            };
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                runnable.run();
                            } else {
                                new Handler(Looper.getMainLooper()).post(runnable);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        });
    }
}
