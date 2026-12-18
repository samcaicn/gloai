package com.bytedance.android.live.core.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.setting.CoreSettingKeys;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.facebook.drawee.d.q;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: ImageLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    private static final Handler f3690a = new Handler(Looper.getMainLooper());

    static /* synthetic */ void a(Runnable runnable) {
        b((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    public static void a(HSImageView hSImageView, ImageModel imageModel) {
        com.facebook.imagepipeline.k.b[] a2;
        if (hSImageView == null || imageModel == null || imageModel.getUrls() == null || imageModel.getUrls().size() == 0 || (a2 = a(imageModel, (com.facebook.imagepipeline.common.d) null, (com.facebook.imagepipeline.k.d) null)) == null || a2.length == 0) {
            return;
        }
        hSImageView.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().b(hSImageView.getController()), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).a(a2), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
    }

    public static void a(HSImageView hSImageView, int i) {
        if (hSImageView == null) {
            return;
        }
        hSImageView.setImageURI(com.facebook.imagepipeline.k.c.a(i).s().b());
    }

    @Deprecated
    public static void a(HSImageView hSImageView, ImageModel imageModel, z.a aVar) {
        a(hSImageView, imageModel, null, -1, -1, null, (z.a) ZeusTransformUtils.wrapperContextForParams(aVar, z.a.class, "com.byted.broadcast.lite"), false);
    }

    @Deprecated
    public static void a(HSImageView hSImageView, ImageModel imageModel, z.a aVar, boolean z) {
        a(hSImageView, imageModel, null, 0, 0, null, (z.a) ZeusTransformUtils.wrapperContextForParams(aVar, z.a.class, "com.byted.broadcast.lite"), false);
    }

    public static void a(HSImageView hSImageView, ImageModel imageModel, int i, int i2) {
        a(hSImageView, imageModel, null, i, i2, null, null, false);
    }

    @Deprecated
    public static void a(HSImageView hSImageView, String str) {
        if (hSImageView == null || TextUtils.isEmpty(str)) {
            return;
        }
        hSImageView.setImageURI(com.facebook.imagepipeline.k.c.a(Uri.parse(str)).s().b());
    }

    @Deprecated
    public static void a(SimpleDraweeView simpleDraweeView, String str) {
        if (simpleDraweeView == null || TextUtils.isEmpty(str)) {
            return;
        }
        simpleDraweeView.setImageURI(com.facebook.imagepipeline.k.c.a(Uri.parse(str)).s().b());
    }

    @Deprecated
    public static void a(HSImageView hSImageView, String str, com.facebook.imagepipeline.k.d dVar) {
        com.facebook.imagepipeline.k.d dVar2 = (com.facebook.imagepipeline.k.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite");
        if (hSImageView == null || TextUtils.isEmpty(str) || dVar2 == null) {
            return;
        }
        com.facebook.imagepipeline.k.b s = com.facebook.imagepipeline.k.c.a(Uri.parse(str)).a(dVar2).s();
        com.facebook.drawee.backends.pipeline.e eVar = (com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().b(hSImageView.getController()), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).a(new com.facebook.imagepipeline.k.b[]{s}), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite");
        hSImageView.setImageURI(s.b());
        hSImageView.setController(eVar.j());
    }

    @Deprecated
    public static void a(HSImageView hSImageView, ImageModel imageModel, int i, int i2, z.a aVar) {
        a(hSImageView, imageModel, null, i, i2, null, (z.a) ZeusTransformUtils.wrapperContextForParams(aVar, z.a.class, "com.byted.broadcast.lite"), false);
    }

    @Deprecated
    public static void a(HSImageView hSImageView, ImageModel imageModel, int i, int i2, int i3, z.a aVar) {
        a(hSImageView, imageModel, a(i), i2, i3, null, (z.a) ZeusTransformUtils.wrapperContextForParams(aVar, z.a.class, "com.byted.broadcast.lite"), false);
    }

    @Deprecated
    public static void a(HSImageView hSImageView, ImageModel imageModel, com.facebook.imagepipeline.k.d dVar) {
        a(hSImageView, imageModel, null, -1, -1, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"), null, false);
    }

    @Deprecated
    public static void b(HSImageView hSImageView, ImageModel imageModel) {
        a(hSImageView, imageModel, null, -1, -1, null, null, false);
    }

    @Deprecated
    public static void a(SimpleDraweeView simpleDraweeView, ImageModel imageModel) {
        a(simpleDraweeView, imageModel, null, -1, -1, null, null, false);
    }

    @Deprecated
    public static void a(HSImageView hSImageView, ImageModel imageModel, int i) {
        a(hSImageView, imageModel, a(i), -1, -1, null, null, false);
    }

    @Deprecated
    public static void b(HSImageView hSImageView, ImageModel imageModel, int i, int i2) {
        a(hSImageView, imageModel, null, i, i2, null, null, false);
    }

    @Deprecated
    public static void a(SimpleDraweeView simpleDraweeView, ImageModel imageModel, Drawable drawable, int i, int i2, com.facebook.imagepipeline.k.d dVar, z.a aVar, boolean z) {
        a(simpleDraweeView, imageModel, drawable, 300, i, i2, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"), (z.a) ZeusTransformUtils.wrapperContextForParams(aVar, z.a.class, "com.byted.broadcast.lite"), z, false);
    }

    @Deprecated
    public static void a(SimpleDraweeView simpleDraweeView, ImageModel imageModel, Drawable drawable, int i, int i2, int i3, com.facebook.imagepipeline.k.d dVar, z.a aVar, boolean z, boolean z2) {
        com.facebook.imagepipeline.k.d dVar2 = (com.facebook.imagepipeline.k.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite");
        z.a aVar2 = (z.a) ZeusTransformUtils.wrapperContextForParams(aVar, z.a.class, "com.byted.broadcast.lite");
        if (simpleDraweeView == null || imageModel == null || imageModel.getUrls() == null || imageModel.getUrls().size() == 0) {
            return;
        }
        com.facebook.imagepipeline.common.d dVar3 = null;
        if (i2 < 0 || i3 < 0) {
            i2 = simpleDraweeView.getMeasuredWidth();
            i3 = simpleDraweeView.getMeasuredHeight();
        }
        if (i2 > 0 && i3 > 0) {
            dVar3 = new com.facebook.imagepipeline.common.d(i2, i3);
        }
        com.facebook.imagepipeline.k.b[] a2 = a(imageModel, dVar3, dVar2, z2);
        if (a2 == null || a2.length == 0) {
            return;
        }
        com.facebook.drawee.backends.pipeline.e eVar = (com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().b(simpleDraweeView.getController()), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).a(a2), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite");
        if (z) {
            eVar.c(true);
        }
        if (drawable != null) {
            if (simpleDraweeView.getHierarchy() == null) {
                simpleDraweeView.setHierarchy(new com.facebook.drawee.e.b(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(simpleDraweeView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite")).a(i).a(drawable).a(q.b.g).r());
            } else {
                com.facebook.drawee.e.a aVar3 = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(simpleDraweeView.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
                aVar3.a(i);
                aVar3.b(drawable);
                simpleDraweeView.setHierarchy(aVar3);
            }
        }
        eVar.a(new b(imageModel, aVar2));
        simpleDraweeView.setController(eVar.j());
    }

    public static com.facebook.imagepipeline.k.b[] a(ImageModel imageModel, com.facebook.imagepipeline.common.d dVar, com.facebook.imagepipeline.k.d dVar2) {
        return a(imageModel, dVar, (com.facebook.imagepipeline.k.d) ZeusTransformUtils.wrapperContextForParams(dVar2, com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite"), false);
    }

    private static com.facebook.imagepipeline.k.b[] a(ImageModel imageModel, com.facebook.imagepipeline.common.d dVar, com.facebook.imagepipeline.k.d dVar2, boolean z) {
        com.facebook.imagepipeline.k.d dVar3 = (com.facebook.imagepipeline.k.d) ZeusTransformUtils.wrapperContextForParams(dVar2, com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite");
        if (imageModel == null || imageModel.getUrls() == null || imageModel.getUrls().size() == 0) {
            return new com.facebook.imagepipeline.k.b[0];
        }
        ArrayList arrayList = new ArrayList();
        com.bytedance.android.live.core.utils.fresco.c cVar = new com.bytedance.android.live.core.utils.fresco.c();
        Iterator<String> it = imageModel.getUrls().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            if (!StringUtils.isEmpty(str)) {
                com.facebook.imagepipeline.k.c a2 = com.facebook.imagepipeline.k.c.a(Uri.parse(str));
                if (dVar3 != null) {
                    a2.a(dVar3);
                }
                if (dVar != null) {
                    a2.a(dVar);
                }
                cVar.a(a2);
                arrayList.add(a2.s());
            }
        }
        return arrayList.size() == 0 ? new com.facebook.imagepipeline.k.b[0] : (com.facebook.imagepipeline.k.b[]) arrayList.toArray(new com.facebook.imagepipeline.k.b[arrayList.size()]);
    }

    private static com.facebook.imagepipeline.k.b a(Uri uri, com.facebook.imagepipeline.common.d dVar) {
        if (uri == null) {
            return null;
        }
        com.facebook.imagepipeline.k.c a2 = com.facebook.imagepipeline.k.c.a(uri);
        if (dVar != null) {
            a2.a(dVar);
        }
        return a2.s();
    }

    public static void a(String str, com.facebook.imagepipeline.d.b bVar) {
        if (str == null) {
            return;
        }
        a(Uri.parse(str), bVar);
    }

    public static void a(Uri uri, com.facebook.imagepipeline.d.b bVar) {
        if (uri == null) {
            return;
        }
        com.facebook.b.c a2 = com.facebook.drawee.backends.pipeline.c.c().a(com.facebook.imagepipeline.k.c.a(uri).b(true).s(), (Object) null);
        if (bVar != null) {
            a2.a(bVar, com.facebook.common.b.a.a());
        }
    }

    public static InputStream a(Uri uri) {
        final PipedOutputStream pipedOutputStream = new PipedOutputStream();
        try {
            PipedInputStream pipedInputStream = new PipedInputStream(pipedOutputStream);
            com.facebook.drawee.backends.pipeline.c.c().b(com.facebook.imagepipeline.k.c.a(uri).s(), (Object) null).a(new com.facebook.b.e<com.facebook.common.g.a<com.facebook.common.f.h>>() { // from class: com.bytedance.android.live.core.utils.x.1
                public void onProgressUpdate(com.facebook.b.c<com.facebook.common.g.a<com.facebook.common.f.h>> cVar) {
                }

                public void onNewResult(com.facebook.b.c<com.facebook.common.g.a<com.facebook.common.f.h>> cVar) {
                    com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, "com.byted.broadcast.lite");
                    com.facebook.common.g.a aVar = (com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(cVar2.d(), com.facebook.common.g.a.class, "com.byted.broadcast.lite");
                    if (aVar != null) {
                        com.facebook.common.f.h hVar = (com.facebook.common.f.h) ZeusTransformUtils.preCheckCast(aVar.a(), com.facebook.common.f.h_.class, "com.byted.broadcast.lite");
                        byte[] bArr = new byte[hVar.a()];
                        hVar.a(0, bArr, 0, hVar.a());
                        try {
                            pipedOutputStream.write(bArr);
                            pipedOutputStream.close();
                        } catch (IOException unused) {
                        } catch (Throwable th) {
                            cVar2.h();
                            throw th;
                        }
                        cVar2.h();
                    }
                }

                public void onFailure(com.facebook.b.c<com.facebook.common.g.a<com.facebook.common.f.h>> cVar) {
                    com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, "com.byted.broadcast.lite");
                    try {
                        pipedOutputStream.close();
                    } catch (IOException unused) {
                    } catch (Throwable th) {
                        cVar2.h();
                        throw th;
                    }
                    cVar2.h();
                }

                public void onCancellation(com.facebook.b.c<com.facebook.common.g.a<com.facebook.common.f.h>> cVar) {
                    com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, "com.byted.broadcast.lite");
                    try {
                        pipedOutputStream.close();
                    } catch (IOException unused) {
                    } catch (Throwable th) {
                        cVar2.h();
                        throw th;
                    }
                    cVar2.h();
                }
            }, AsyncTask.THREAD_POOL_EXECUTOR);
            return pipedInputStream;
        } catch (IOException unused) {
            return null;
        }
    }

    private static Drawable a(int i) {
        if (i <= 0) {
            return null;
        }
        return ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDrawable(i);
    }

    public static void a(String str, int i, int i2, z.b bVar) {
        z.b bVar2 = (z.b) ZeusTransformUtils.wrapperContextForParams(bVar, z.b.class, "com.byted.broadcast.lite");
        com.facebook.imagepipeline.common.d dVar = (i <= 0 || i2 <= 0) ? null : new com.facebook.imagepipeline.common.d(i, i2);
        ArrayList arrayList = new ArrayList();
        com.facebook.imagepipeline.k.b a2 = a(Uri.parse(str), dVar);
        if (a2 != null) {
            arrayList.add(a2);
        }
        a((com.facebook.imagepipeline.k.b[]) arrayList.toArray(new com.facebook.imagepipeline.k.b[arrayList.size()]), bVar2);
    }

    public static void a(ImageModel imageModel, int i, int i2, boolean z, z.b bVar) {
        a(a(imageModel, (i <= 0 || i2 <= 0) ? null : new com.facebook.imagepipeline.common.d(i, i2), (com.facebook.imagepipeline.k.d) null, z), (z.b) ZeusTransformUtils.wrapperContextForParams(bVar, z.b.class, "com.byted.broadcast.lite"));
    }

    private static void a(com.facebook.imagepipeline.k.b[] bVarArr, z.b bVar) {
        z.b bVar2 = (z.b) ZeusTransformUtils.wrapperContextForParams(bVar, z.b.class, "com.byted.broadcast.lite");
        if (bVarArr == null || bVarArr.length == 0) {
            return;
        }
        com.facebook.b.c a2 = com.facebook.imagepipeline.core.l.a().j().a(bVarArr[0], (Object) null);
        a2.a(new AnonymousClass2(a2, bVar2), com.facebook.common.b.a.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageLoader.java */
    /* renamed from: com.bytedance.android.live.core.utils.x$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class AnonymousClass2 extends com.facebook.imagepipeline.d.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.facebook.b.c f3692a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ z.b f3693b;

        AnonymousClass2(com.facebook.b.c cVar, z.b bVar) {
            com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, "com.byted.broadcast.lite");
            z.b bVar2 = (z.b) ZeusTransformUtils.wrapperContextForParams(bVar, z.b.class, "com.byted.broadcast.lite");
            this.f3692a = cVar2;
            this.f3693b = bVar2;
        }

        public void onNewResultImpl(Bitmap bitmap) {
            if (this.f3692a.b() && bitmap != null) {
                final Bitmap createBitmap = Bitmap.createBitmap(bitmap);
                final z.b bVar = this.f3693b;
                x.a(new Runnable() { // from class: com.bytedance.android.live.core.utils.-$$Lambda$x$2$CGMn-GShumZHAB33LmAzAywrLks
                    @Override // java.lang.Runnable
                    public final void run() {
                        x.AnonymousClass2.a(z.b.this, createBitmap);
                    }
                });
            } else {
                final z.b bVar2 = this.f3693b;
                if (bVar2 != null) {
                    x.a(new Runnable() { // from class: com.bytedance.android.live.core.utils.-$$Lambda$x$2$rAG0Bgf7sbNzmECNCFdRuTcHU3M
                        @Override // java.lang.Runnable
                        public final void run() {
                            x.AnonymousClass2.b(z.b.this);
                        }
                    });
                }
            }
            this.f3692a.h();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(z.b bVar, Bitmap bitmap) {
            ((z.b) ZeusTransformUtils.wrapperContextForParams(bVar, z.b.class, "com.byted.broadcast.lite")).a(bitmap);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(z.b bVar) {
            ((z.b) ZeusTransformUtils.wrapperContextForParams(bVar, z.b.class, "com.byted.broadcast.lite")).a((Bitmap) null);
        }

        public void onFailureImpl(com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> cVar) {
            com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, "com.byted.broadcast.lite");
            if (cVar2 != null) {
                cVar2.h();
            }
            final z.b bVar = this.f3693b;
            if (bVar != null) {
                x.a(new Runnable() { // from class: com.bytedance.android.live.core.utils.-$$Lambda$x$2$qdzVcGaaLMDlPwIn_7i4gGGjfYQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        x.AnonymousClass2.a(z.b.this);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(z.b bVar) {
            ((z.b) ZeusTransformUtils.wrapperContextForParams(bVar, z.b.class, "com.byted.broadcast.lite")).a((Exception) null);
        }
    }

    public static void a(Context context, ImageModel imageModel) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || imageModel == null || Lists.isEmpty(imageModel.getUrls())) {
            return;
        }
        com.facebook.drawee.backends.pipeline.c.c().c(com.facebook.imagepipeline.k.b.a((String) ZeusTransformUtils.preCheckCast(imageModel.getUrls().get(0), String.class, "com.byted.broadcast.lite")), context2);
    }

    public static void b(HSImageView hSImageView, int i) {
        hSImageView.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(com.facebook.common.j.f.a(i)).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).b(hSImageView.getController()), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
    }

    /* compiled from: ImageLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class b implements com.facebook.drawee.b.e<com.facebook.imagepipeline.g.f> {

        /* renamed from: a, reason: collision with root package name */
        private ImageModel f3697a;

        /* renamed from: b, reason: collision with root package name */
        private z.a f3698b;

        public void a(String str, com.facebook.imagepipeline.g.f fVar) {
        }

        public void onIntermediateImageFailed(String str, Throwable th) {
        }

        public void onRelease(String str) {
        }

        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
        }

        public /* synthetic */ void onIntermediateImageSet(String str, Object obj) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"));
        }

        public b(ImageModel imageModel, z.a aVar) {
            z.a aVar2 = (z.a) ZeusTransformUtils.wrapperContextForParams(aVar, z.a.class, "com.byted.broadcast.lite");
            this.f3697a = imageModel;
            this.f3698b = aVar2;
        }

        public void onSubmit(String str, Object obj) {
            z.a aVar = this.f3698b;
            if (aVar != null) {
                aVar.a(this.f3697a);
            }
        }

        public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
            com.facebook.imagepipeline.g.f fVar2 = (com.facebook.imagepipeline.g.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite");
            boolean a2 = y.a().a(this.f3697a);
            int a3 = fVar2 != null ? fVar2.a() : -1;
            int b2 = fVar2 != null ? fVar2.b() : -1;
            if (this.f3697a != null) {
                y.a().b(this.f3697a);
                this.f3697a.setLoaded(true);
            }
            z.a aVar = this.f3698b;
            if (aVar != null) {
                aVar.a(this.f3697a, a3, b2, a2);
            }
        }

        public void onFailure(String str, Throwable th) {
            z.a aVar = this.f3698b;
            if (aVar != null) {
                aVar.a(this.f3697a, new RuntimeException(th));
            }
        }
    }

    private static void b(Runnable runnable) {
        f3690a.post((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    public static a a(String str) {
        return a(ImageModel.genBy(str));
    }

    public static a a(ImageModel imageModel) {
        return new a(imageModel);
    }

    /* compiled from: ImageLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final ImageModel f3694a;

        /* renamed from: b, reason: collision with root package name */
        Drawable f3695b = null;

        /* renamed from: c, reason: collision with root package name */
        int f3696c = 300;
        int d = -1;
        int e = -1;
        com.facebook.imagepipeline.k.d f = null;
        z.a g = null;
        boolean h = false;
        boolean i = ((Boolean) ZeusTransformUtils.preCheckCast(CoreSettingKeys.ENABLE_IMAGE_DEFAULT_565.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();

        a(ImageModel imageModel) {
            this.f3694a = imageModel;
        }

        public a a(int i) {
            this.f3696c = i;
            return this;
        }

        public a a(int i, int i2) {
            this.d = i;
            this.e = i2;
            return this;
        }

        public a a(com.facebook.imagepipeline.k.d dVar) {
            this.f = (com.facebook.imagepipeline.k.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.imagepipeline.k.d.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(z.a aVar) {
            this.g = (z.a) ZeusTransformUtils.wrapperContextForParams(aVar, z.a.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(boolean z) {
            this.h = z;
            return this;
        }

        public a b(boolean z) {
            this.i = z;
            return this;
        }

        public void a(HSImageView hSImageView) {
            x.a(hSImageView, this.f3694a, this.f3695b, 300, this.d, this.e, this.f, this.g, this.h, this.i);
        }
    }
}
