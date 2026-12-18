package com.lynx.fresco;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.drawee.backends.pipeline.e;
import com.facebook.imagepipeline.common.d;
import com.facebook.imagepipeline.core.l;
import com.facebook.imagepipeline.k.c;
import com.lynx.b.f;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.image.i;
import com.lynx.tasm.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FrescoImageLoader extends f {
    private com.facebook.fresco.animation.b.a mAnimatedDrawable2;
    private volatile e mBuilder;
    private a mCallback;
    private com.facebook.drawee.view.b<com.facebook.drawee.e.a> mDraweeHolder;
    private final List<com.lynx.d.b<Bitmap>> mPendingFrame = new LinkedList();
    private final i mPendingRequest = new i(com.lynx.fresco.a.a());

    @Override // com.lynx.b.f
    public void onLoad(j jVar, final Uri uri, final com.lynx.b.b bVar, final com.lynx.b.e eVar) {
        k.b(new Runnable() { // from class: com.lynx.fresco.FrescoImageLoader.1
            @Override // java.lang.Runnable
            public void run() {
                if (FrescoImageLoader.this.isDestroyed()) {
                    return;
                }
                FrescoImageLoader.this.releasePre();
                if (FrescoImageLoader.this.mDraweeHolder == null) {
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxEnv.e().v(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    TraceEvent.a("image.DraweeHolder.create");
                    FrescoImageLoader.this.mDraweeHolder = com.facebook.drawee.view.b.a(new com.facebook.drawee.e.b(ZeusTransformUtils.getResources(context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).r(), context);
                    TraceEvent.b("image.DraweeHolder.create");
                }
                FrescoImageLoader.this.mPendingRequest.a(new Runnable() { // from class: com.lynx.fresco.FrescoImageLoader.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (FrescoImageLoader.this.isDestroyed()) {
                            return;
                        }
                        FrescoImageLoader.this.load(uri, bVar, eVar);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void load(final Uri uri, final com.lynx.b.b bVar, final com.lynx.b.e eVar) {
        int i;
        final Bitmap.Config config = bVar == null ? Bitmap.Config.ARGB_8888 : bVar.e;
        int i2 = 1;
        c a2 = c.a(uri).a(true).a(com.facebook.imagepipeline.common.b.b().a(config).l());
        if (bVar != null && !bVar.c && (bVar.a != -1 || bVar.b != -1)) {
            if (bVar.a == -1) {
                i = bVar.b;
            } else {
                i2 = bVar.a;
                i = 1;
            }
            a2.a(new d(i2, i));
        }
        ((e) ZeusTransformUtils.preCheckCast(getBuilder().b((e) a2.s()), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((com.facebook.drawee.b.e) new com.facebook.drawee.b.c() { // from class: com.lynx.fresco.FrescoImageLoader.2
            @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
            public void onFinalImageSet(String str, Object obj, Animatable animatable) {
                Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                super.onFinalImageSet(str, obj, animatable2);
                FrescoImageLoader.this.releasePre();
                if (FrescoImageLoader.this.isDestroyed() || eVar == null) {
                    return;
                }
                if (ZeusTransformUtils.instanceOf(obj, com.facebook.imagepipeline.g.d.class)) {
                    final com.facebook.common.g.a<Bitmap> g = ((com.facebook.imagepipeline.g.d) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g();
                    if (g == null) {
                        return;
                    }
                    eVar.a(uri, new com.lynx.d.b<>((Bitmap) ZeusTransformUtils.preCheckCast(g.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new com.lynx.d.a<Bitmap>() { // from class: com.lynx.fresco.FrescoImageLoader.2.1
                        @Override // com.lynx.d.a
                        public /* synthetic */ void a(Bitmap bitmap) {
                            a2((Bitmap) ZeusTransformUtils.preCheckCast(bitmap, Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }

                        /* renamed from: a, reason: avoid collision after fix types in other method */
                        public void a2(Bitmap bitmap) {
                            g.close();
                        }
                    }));
                    return;
                }
                if (ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                    FrescoImageLoader frescoImageLoader = FrescoImageLoader.this;
                    frescoImageLoader.mCallback = new a(uri, eVar, config);
                    FrescoImageLoader.this.mAnimatedDrawable2 = (com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    FrescoImageLoader.this.mAnimatedDrawable2.setBounds(0, 0, FrescoImageLoader.this.mAnimatedDrawable2.getIntrinsicWidth(), FrescoImageLoader.this.mAnimatedDrawable2.getIntrinsicHeight());
                    com.facebook.fresco.animation.b.a aVar = FrescoImageLoader.this.mAnimatedDrawable2;
                    com.facebook.fresco.animation.a.a b = FrescoImageLoader.this.mAnimatedDrawable2.b();
                    com.lynx.b.b bVar2 = bVar;
                    aVar.a(new b(b, bVar2 != null ? bVar2.d : 0));
                    FrescoImageLoader.this.mAnimatedDrawable2.setCallback(FrescoImageLoader.this.mCallback);
                    com.lynx.tasm.ui.image.b_.b.a(FrescoImageLoader.this.mAnimatedDrawable2);
                    FrescoImageLoader.this.mAnimatedDrawable2.start();
                }
            }

            @Override // com.facebook.drawee.b.c, com.facebook.drawee.b.e
            public void onFailure(String str, Throwable th) {
                com.lynx.b.e eVar2;
                super.onFailure(str, th);
                FrescoImageLoader.this.releasePre();
                if (FrescoImageLoader.this.isDestroyed() || (eVar2 = eVar) == null) {
                    return;
                }
                eVar2.a(uri, th);
            }
        });
        k.b(new Runnable() { // from class: com.lynx.fresco.FrescoImageLoader.3
            @Override // java.lang.Runnable
            public void run() {
                if (FrescoImageLoader.this.isDestroyed()) {
                    return;
                }
                TraceEvent.a("image.DraweeHolder.onAttach");
                FrescoImageLoader.this.mDraweeHolder.a(((e) ZeusTransformUtils.preCheckCast(FrescoImageLoader.this.getBuilder().b(FrescoImageLoader.this.mDraweeHolder.e()), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).o());
                FrescoImageLoader.this.mDraweeHolder.b();
                TraceEvent.b("image.DraweeHolder.onAttach");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e getBuilder() {
        if (this.mBuilder == null) {
            synchronized (this) {
                if (this.mBuilder == null) {
                    this.mBuilder = com.facebook.drawee.backends.pipeline.c.a();
                }
            }
        }
        return this.mBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releasePre() {
        Iterator<com.lynx.d.b<Bitmap>> it = this.mPendingFrame.iterator();
        while (it.hasNext()) {
            ((com.lynx.d.b) ZeusTransformUtils.preCheckCast(it.next(), com.lynx.d.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
        }
        this.mPendingFrame.clear();
        com.facebook.fresco.animation.b.a aVar = this.mAnimatedDrawable2;
        if (aVar != null) {
            aVar.stop();
            this.mAnimatedDrawable2.setCallback(null);
            this.mAnimatedDrawable2 = null;
        }
        this.mCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a implements Drawable.Callback {
        private final Uri c;
        private final com.lynx.b.e d;
        private final Bitmap.Config f;
        private final Handler b = new Handler(Looper.getMainLooper());
        private boolean e = true;

        public a(Uri uri, com.lynx.b.e eVar, Bitmap.Config config) {
            this.c = uri;
            this.d = eVar;
            this.f = config;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            if (FrescoImageLoader.this.isDestroyed()) {
                return;
            }
            try {
                drawable.draw(new Canvas() { // from class: com.lynx.fresco.FrescoImageLoader.a.1
                    @Override // android.graphics.Canvas
                    public void drawBitmap(Bitmap bitmap, Rect rect, Rect rect2, Paint paint) {
                        FrescoImageLoader frescoImageLoader = FrescoImageLoader.this;
                        a aVar = a.this;
                        frescoImageLoader.updateBitmap(aVar, bitmap, aVar.c, a.this.d, a.this.f);
                    }

                    @Override // android.graphics.Canvas
                    public void drawBitmap(Bitmap bitmap, float f, float f2, Paint paint) {
                        FrescoImageLoader frescoImageLoader = FrescoImageLoader.this;
                        a aVar = a.this;
                        frescoImageLoader.updateBitmap(aVar, bitmap, aVar.c, a.this.d, a.this.f);
                    }
                });
            } catch (Throwable th) {
                LLog.e("LynxImage", Log.getStackTraceString(th));
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (FrescoImageLoader.this.isDestroyed()) {
                return;
            }
            this.b.postAtTime(runnable2, drawable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            this.b.removeCallbacks((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBitmap(a aVar, Bitmap bitmap, Uri uri, com.lynx.b.e eVar, Bitmap.Config config) {
        if (isDestroyed() || getPendingFrameCount() > 1) {
            return;
        }
        try {
            final com.facebook.common.g.a<Bitmap> copyBitmap = copyBitmap(bitmap, config);
            Bitmap bitmap2 = (Bitmap) ZeusTransformUtils.preCheckCast(copyBitmap.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (eVar == null) {
                return;
            }
            com.lynx.d.b<Bitmap> bVar = new com.lynx.d.b<>(bitmap2, new com.lynx.d.a<Bitmap>() { // from class: com.lynx.fresco.FrescoImageLoader.4
                @Override // com.lynx.d.a
                public /* synthetic */ void a(Bitmap bitmap3) {
                    a2((Bitmap) ZeusTransformUtils.preCheckCast(bitmap3, Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }

                /* renamed from: a, reason: avoid collision after fix types in other method */
                public void a2(Bitmap bitmap3) {
                    copyBitmap.close();
                }
            });
            this.mPendingFrame.add(bVar);
            com.lynx.d.b<Bitmap> clone = bVar.clone();
            if (aVar.e) {
                aVar.e = false;
                eVar.a(uri, clone);
            } else {
                eVar.update(uri, clone);
            }
        } catch (Throwable th) {
            if (eVar != null) {
                if (aVar.e) {
                    aVar.e = false;
                    eVar.a(uri, th);
                } else {
                    eVar.b(uri, th);
                }
            }
        }
    }

    private static com.facebook.common.g.a<Bitmap> copyBitmap(Bitmap bitmap, Bitmap.Config config) {
        com.facebook.common.g.a<Bitmap> b = l.a().k().b(bitmap.getWidth(), bitmap.getHeight(), config);
        Bitmap bitmap2 = (Bitmap) ZeusTransformUtils.preCheckCast(b.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        new Canvas(bitmap2).drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight()), paint);
        return b;
    }

    private int getPendingFrameCount() {
        Iterator<com.lynx.d.b<Bitmap>> it = this.mPendingFrame.iterator();
        while (it.hasNext()) {
            com.lynx.d.b bVar = (com.lynx.d.b) ZeusTransformUtils.preCheckCast(it.next(), com.lynx.d.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar.a() == 1) {
                it.remove();
                bVar.d();
            }
        }
        return this.mPendingFrame.size();
    }

    @Override // com.lynx.b.f
    public void onRelease() {
        k.b(new Runnable() { // from class: com.lynx.fresco.FrescoImageLoader.5
            @Override // java.lang.Runnable
            public void run() {
                FrescoImageLoader.this.releasePre();
            }
        });
    }

    @Override // com.lynx.b.f
    public void onDestroy() {
        k.b(new Runnable() { // from class: com.lynx.fresco.FrescoImageLoader.6
            @Override // java.lang.Runnable
            public void run() {
                FrescoImageLoader.this.releasePre();
                if (FrescoImageLoader.this.mDraweeHolder == null || !FrescoImageLoader.this.mDraweeHolder.c()) {
                    return;
                }
                FrescoImageLoader.this.mDraweeHolder.d();
                FrescoImageLoader.this.mDraweeHolder = null;
            }
        });
    }

    @Override // com.lynx.b.f
    public void onPause() {
        k.b(new Runnable() { // from class: com.lynx.fresco.FrescoImageLoader.7
            @Override // java.lang.Runnable
            public void run() {
                if (FrescoImageLoader.this.mAnimatedDrawable2 == null) {
                    return;
                }
                FrescoImageLoader.this.mAnimatedDrawable2.stop();
            }
        });
    }

    @Override // com.lynx.b.f
    public void onResume() {
        k.b(new Runnable() { // from class: com.lynx.fresco.FrescoImageLoader.8
            @Override // java.lang.Runnable
            public void run() {
                if (FrescoImageLoader.this.mAnimatedDrawable2 == null) {
                    return;
                }
                FrescoImageLoader.this.mAnimatedDrawable2.start();
            }
        });
    }
}
