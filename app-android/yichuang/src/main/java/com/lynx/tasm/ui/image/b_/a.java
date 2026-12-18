package com.lynx.tasm.ui.image.b_;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.facebook.cache.a.i;
import com.facebook.common.f.j_;
import com.facebook.drawee.d.q;
import com.facebook.imagepipeline.core.h;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.ui.image.f;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: BigImageDrawingHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {

    /* renamed from: f, reason: collision with root package name */
    private static int f90f = Math.min(3379, 3379);

    /* renamed from: g, reason: collision with root package name */
    private static int f91g = Math.min(3379, 3379);
    private b a;
    private c b;
    private Handler c;

    /* renamed from: d, reason: collision with root package name */
    private int f92d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f93e;

    /* compiled from: BigImageDrawingHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface b {
        void a(c cVar);

        void a(String str);
    }

    static /* synthetic */ c a(a aVar, Context context, C0002a c0002a) {
        return aVar.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), c0002a);
    }

    static /* synthetic */ void a(a aVar, Context context, com.facebook.imagepipeline.k.b bVar, C0002a c0002a) {
        aVar.c((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), bVar, c0002a);
    }

    static /* synthetic */ void a(Closeable closeable) {
        b((Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: BigImageDrawingHelper.java */
    /* renamed from: com.lynx.tasm.ui.image.b_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class C0002a {
        public int a;
        public float b;
        public float c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f96d;

        /* renamed from: e, reason: collision with root package name */
        public q.b f97e;

        /* renamed from: f, reason: collision with root package name */
        String f98f;

        /* renamed from: g, reason: collision with root package name */
        Point f99g;
        private String h;
        private String i;

        public C0002a(int i, float f2, float f3, boolean z, q.b bVar, String str, Point point, String str2, String str3) {
            q.b bVar2 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, "com.byted.broadcast.lite");
            this.a = i;
            this.b = f2;
            this.c = f3;
            this.f96d = z;
            this.f97e = bVar2;
            this.f98f = str;
            this.f99g = new Point(point.x, point.y);
            this.h = str2;
            this.i = str3;
        }

        public static C0002a a(C0002a c0002a) {
            if (c0002a == null) {
                return null;
            }
            return new C0002a(c0002a.a, c0002a.b, c0002a.c, c0002a.f96d, c0002a.f97e, TextUtils.isEmpty(c0002a.f98f) ? null : String.copyValueOf(c0002a.f98f.toCharArray()), c0002a.f99g, c0002a.h, c0002a.i);
        }
    }

    /* compiled from: BigImageDrawingHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class c {

        /* renamed from: f, reason: collision with root package name */
        public C0002a f102f;
        public int a = 1;
        public Rect b = null;
        public Rect c = null;

        /* renamed from: d, reason: collision with root package name */
        public Bitmap f100d = null;

        /* renamed from: e, reason: collision with root package name */
        public boolean f101e = true;

        /* renamed from: g, reason: collision with root package name */
        public com.facebook.common.g.a<com.facebook.imagepipeline.g.c> f103g = null;

        public c(C0002a c0002a) {
            this.f102f = c0002a;
        }

        public void a() {
            Bitmap bitmap = this.f100d;
            if (bitmap != null && !bitmap.isRecycled() && !this.f101e) {
                this.f100d.recycle();
                this.f100d = null;
            }
            com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar = this.f103g;
            if (aVar != null) {
                aVar.close();
            }
        }
    }

    public a(b bVar, int i) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        this.f93e = false;
        this.a = bVar2;
        this.c = new Handler(Looper.getMainLooper());
        this.f92d = i;
    }

    public static Point a(Canvas canvas) {
        return new Point(Math.min(canvas.getMaximumBitmapWidth(), f90f), Math.min(canvas.getMaximumBitmapHeight(), f91g));
    }

    public void a(int i) {
        this.f92d = i;
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final c cVar) {
        this.c.post(new Runnable() { // from class: com.lynx.tasm.ui.image.b_.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.b(cVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(c cVar) {
        if (cVar == null || cVar.f100d == null || cVar.f100d.isRecycled()) {
            return;
        }
        if (cVar.f102f.a != this.f92d) {
            cVar.a();
            return;
        }
        c cVar2 = this.b;
        if (cVar2 == null || cVar2.f100d == null || (this.b.f100d.getWidth() < cVar.f100d.getWidth() && this.b.f100d.getHeight() < cVar.f100d.getHeight())) {
            a();
            this.b = cVar;
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(cVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c a(C0002a c0002a, float f2, float f3) {
        if (f2 == 0.0f || f3 == 0.0f || c0002a.b == 0.0f || c0002a.c == 0.0f) {
            return null;
        }
        c cVar = new c(c0002a);
        if (c0002a.f97e == q.b.e) {
            cVar.b = new Rect();
            cVar.c = new Rect();
            if (f2 <= c0002a.b) {
                cVar.b.left = 0;
                cVar.b.right = (int) f2;
                cVar.c.left = (int) ((c0002a.b - f2) / 2.0f);
                cVar.c.right = (int) ((c0002a.b + f2) / 2.0f);
            } else {
                float f4 = (f2 - c0002a.b) / 2.0f;
                cVar.b.left = (int) f4;
                cVar.b.right = (int) (f2 - f4);
                cVar.c.left = 0;
                cVar.c.right = (int) c0002a.b;
            }
            if (f3 <= c0002a.c) {
                cVar.b.top = 0;
                cVar.b.bottom = (int) f3;
                cVar.c.top = (int) ((c0002a.c - f3) / 2.0f);
                cVar.c.bottom = (int) ((c0002a.c + f3) / 2.0f);
            } else {
                float f5 = (f3 - c0002a.c) / 2.0f;
                cVar.b.top = (int) f5;
                cVar.b.bottom = (int) (f3 - f5);
                cVar.c.top = 0;
                cVar.c.bottom = (int) c0002a.c;
            }
            float f6 = cVar.b.right - cVar.b.left;
            float f7 = cVar.b.bottom - cVar.b.top;
            cVar.a = a(c0002a.f99g, f6, f7, f6, f7);
        } else if (c0002a.f97e == q.b.c) {
            float f8 = c0002a.b / f2;
            float f9 = c0002a.c / f3;
            cVar.b = new Rect();
            cVar.b.top = 0;
            cVar.b.bottom = (int) f3;
            cVar.b.left = 0;
            cVar.b.right = (int) f2;
            cVar.c = new Rect();
            if (f8 <= f9) {
                float f10 = f8 * f3;
                cVar.c.left = 0;
                cVar.c.right = (int) c0002a.b;
                cVar.c.top = (int) ((c0002a.c - f10) / 2.0f);
                cVar.c.bottom = (int) ((c0002a.c + f10) / 2.0f);
            } else {
                float f11 = f9 * f2;
                cVar.c.top = 0;
                cVar.c.bottom = (int) c0002a.c;
                cVar.c.left = (int) ((c0002a.b - f11) / 2.0f);
                cVar.c.right = (int) ((c0002a.b + f11) / 2.0f);
            }
            cVar.a = a(c0002a.f99g, cVar.c.right - cVar.c.left, cVar.c.bottom - cVar.c.top, f2, f3);
        } else if (c0002a.f97e == q.b.g) {
            float f12 = c0002a.b / f2;
            float f13 = c0002a.c / f3;
            cVar.c = new Rect();
            cVar.c.top = 0;
            cVar.c.bottom = (int) c0002a.c;
            cVar.c.left = 0;
            cVar.c.right = (int) c0002a.b;
            cVar.b = new Rect();
            if (f12 >= f13) {
                float f14 = c0002a.c / f12;
                cVar.b.left = 0;
                cVar.b.right = (int) f2;
                cVar.b.top = (int) ((f3 - f14) / 2.0f);
                cVar.b.bottom = (int) ((f3 + f14) / 2.0f);
            } else {
                float f15 = c0002a.b / f13;
                cVar.b.left = (int) ((f2 - f15) / 2.0f);
                cVar.b.right = (int) ((f2 + f15) / 2.0f);
                cVar.b.top = 0;
                cVar.b.bottom = (int) f3;
            }
            cVar.a = a(c0002a.f99g, c0002a.b, c0002a.c, cVar.b.right - cVar.b.left, cVar.b.bottom - cVar.b.top);
        } else {
            cVar.b = new Rect(0, 0, (int) f2, (int) f3);
            cVar.c = new Rect(0, 0, (int) c0002a.b, (int) c0002a.c);
            cVar.a = a(c0002a.f99g, c0002a.b, c0002a.c, f2, f3);
        }
        if (this.f93e) {
            cVar.a = 1;
        }
        return cVar;
    }

    private int a(Point point, float f2, float f3, float f4, float f5) {
        int round;
        if (f5 != 0.0f && f4 != 0.0f) {
            float min = Math.min(Math.min(f2 / f4, f3 / f5), Math.min(point.x / f4, point.y / f5));
            int i = (int) (f4 * min);
            int i2 = (int) (min * f5);
            if (i != 0 && i2 != 0) {
                float f6 = i2;
                int i3 = 1;
                if (f5 > f6 || f4 > i) {
                    round = Math.round(f5 / f6);
                    int round2 = Math.round(f4 / i);
                    if (round >= round2) {
                        round = round2;
                    }
                } else {
                    round = 1;
                }
                while (true) {
                    int i4 = i3 * 2;
                    if (i4 > round) {
                        return i3;
                    }
                    i3 = i4;
                }
            }
        }
        return 32;
    }

    private void a(Context context, com.facebook.imagepipeline.k.b bVar, C0002a c0002a) {
        b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), bVar, c0002a);
        a(bVar, c0002a);
    }

    private void a(com.facebook.imagepipeline.k.b bVar, C0002a c0002a) {
        com.facebook.common.g.a<com.facebook.imagepipeline.g.c> b2;
        if (bVar == null) {
            return;
        }
        try {
            com.facebook.cache.a.d a = com.facebook.drawee.backends.pipeline.c.c().b().a(bVar, (Object) null);
            if (com.facebook.drawee.backends.pipeline.c.c().a().a(a) == null || (b2 = com.facebook.drawee.backends.pipeline.c.c().a().a(a).b()) == null || b2.a() == null || !ZeusTransformUtils.instanceOf(b2.a(), com.facebook.imagepipeline.g.d.class)) {
                return;
            }
            Bitmap f2 = ((com.facebook.imagepipeline.g.d) ZeusTransformUtils.preCheckCast(b2.a(), com.facebook.imagepipeline.g.d.class, "com.byted.broadcast.lite")).f();
            c a2 = a(c0002a, f2.getWidth(), f2.getHeight());
            if (a2 != null) {
                a2.f103g = b2;
                a2.f100d = f2;
                b(a2);
            }
        } catch (Throwable th) {
            LLog.e("BigImageDrawingHelper", "loadBitmapFromMemory failed: " + th.toString());
        }
    }

    private void b(Context context, com.facebook.imagepipeline.k.b bVar, C0002a c0002a) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (c0002a == null || TextUtils.isEmpty(c0002a.f98f)) {
            return;
        }
        glide.a().b(new Runnable(this, C0002a.a(c0002a), context2, bVar, c0002a) { // from class: com.lynx.tasm.ui.image.b_.a.2
            final /* synthetic */ C0002a a;
            final /* synthetic */ Context b;
            final /* synthetic */ com.facebook.imagepipeline.k.b c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ C0002a f94d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ a f95e;

            {
                Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
                this.f95e = this;
                this.b = ZeusTransformUtils.wrapperContext(context3, "com.byted.broadcast.lite");
                this.c = bVar;
                this.f94d = c0002a;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (this.a.f98f == null || !this.a.f98f.startsWith("asset")) {
                        c b2 = this.f95e.b(this.c, this.a);
                        if (b2 != null) {
                            this.f95e.a(b2);
                            return;
                        } else {
                            a.a(this.f95e, this.b, this.c, this.f94d);
                            return;
                        }
                    }
                    c a = a.a(this.f95e, this.b, this.a);
                    if (a != null) {
                        this.f95e.a(a);
                    }
                } catch (Throwable th) {
                    LLog.e("BigImageDrawingHelper", "loadOriginBitmap failed: " + th.toString());
                }
            }
        });
    }

    private c a(Context context, C0002a c0002a) {
        try {
            InputStream open = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getAssets().open(c0002a.f98f.substring(9));
            BitmapRegionDecoder newInstance = BitmapRegionDecoder.newInstance(open, false);
            BitmapFactory.Options options = new BitmapFactory.Options();
            c a = a(c0002a, newInstance.getWidth(), newInstance.getHeight());
            if (a != null) {
                options.inSampleSize = a.a;
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                a.f100d = newInstance.decodeRegion(a.b, options);
                a.f101e = false;
            }
            newInstance.recycle();
            open.close();
            return a;
        } catch (Throwable th) {
            LLog.e("LynxImageHelper", "loadBitmapFromAssetSync error: " + th.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c b(com.facebook.imagepipeline.k.b bVar, C0002a c0002a) {
        String substring;
        if (c0002a != null && !TextUtils.isEmpty(c0002a.f98f)) {
            com.facebook.a.b bVar2 = (com.facebook.a.b) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.b().i().a(new i(c0002a.f98f)), com.facebook.a.b.class, "com.byted.broadcast.lite");
            if (bVar2 != null && bVar2.c() != null) {
                substring = null;
            } else if (this.f93e) {
                int indexOf = c0002a.f98f.indexOf("://");
                substring = c0002a.f98f.substring(indexOf > 0 ? indexOf + 3 : 0);
            }
            if (substring == null) {
                try {
                    substring = bVar2.c().getPath();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            BitmapRegionDecoder newInstance = BitmapRegionDecoder.newInstance(substring, false);
            BitmapFactory.Options options = new BitmapFactory.Options();
            c a = a(c0002a, newInstance.getWidth(), newInstance.getHeight());
            if (a != null) {
                options.inSampleSize = a.a;
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                a.f100d = newInstance.decodeRegion(a.b, options);
                a.f101e = false;
            }
            newInstance.recycle();
            return a;
        }
        return null;
    }

    private void c(Context context, com.facebook.imagepipeline.k.b bVar, final C0002a c0002a) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (c0002a == null || TextUtils.isEmpty(c0002a.f98f)) {
            return;
        }
        LLog.b("LynxImageHelper", "loadBitmapFromRemote");
        Uri parse = Uri.parse(c0002a.f98f);
        h c2 = com.facebook.drawee.backends.pipeline.c.c();
        com.facebook.imagepipeline.k.c a = com.facebook.imagepipeline.k.c.a(parse);
        com.lynx.tasm.ui.image.b_.b.a(a);
        c2.b(a.s(), context2).a(new com.facebook.b.b<com.facebook.common.g.a<com.facebook.common.f.h>>() { // from class: com.lynx.tasm.ui.image.b_.a.3
            public void onNewResultImpl(com.facebook.b.c<com.facebook.common.g.a<com.facebook.common.f.h>> cVar) {
                com.facebook.common.g.a aVar;
                String th;
                com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, "com.byted.broadcast.lite");
                if (cVar2.b() && (aVar = (com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(cVar2.d(), com.facebook.common.g.a.class, "com.byted.broadcast.lite")) != null) {
                    com.facebook.common.g.a b2 = aVar.b();
                    j jVar = null;
                    try {
                        j jVar2 = new j((com.facebook.common.f.h) ZeusTransformUtils.preCheckCast(b2.a(), com.facebook.common.f.h_.class, "com.byted.broadcast.lite"));
                        try {
                            BitmapRegionDecoder newInstance = BitmapRegionDecoder.newInstance((InputStream) jVar2, false);
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            c a2 = a.this.a(c0002a, newInstance.getWidth(), newInstance.getHeight());
                            if (a2 != null) {
                                options.inSampleSize = a2.a;
                                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                a2.f100d = newInstance.decodeRegion(a2.b, options);
                                a2.f101e = false;
                                a.this.a(a2);
                            }
                            newInstance.recycle();
                            a.a((Closeable) jVar2);
                        } catch (Throwable th2) {
                            th = th2;
                            jVar = jVar2;
                            try {
                                th.printStackTrace();
                                if (a.this.a != null) {
                                    if (a.this.b != null && a.this.b.f102f != null && a.this.b.f102f.f98f != null) {
                                        th = "Android BigImageDrawingHelper loading image from remote onNewResultImpl failed, and the url is " + a.this.b.f102f.f98f + ". The Fresco throw error msg is " + th.toString();
                                    } else {
                                        th = th.toString();
                                    }
                                    a.this.a.a(th);
                                }
                                a.a((Closeable) jVar);
                                aVar.close();
                                b2.close();
                            } catch (Throwable th3) {
                                a.a((Closeable) jVar);
                                aVar.close();
                                b2.close();
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    aVar.close();
                    b2.close();
                }
            }

            public void onFailureImpl(com.facebook.b.c cVar) {
                String th;
                Throwable f2 = ((com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, "com.byted.broadcast.lite")).f();
                if (f2 != null) {
                    LLog.e("LynxImageHelper", "loadBitmapFromRemote failed: " + f2.toString());
                }
                if (a.this.a != null) {
                    if (a.this.b != null && a.this.b.f102f != null && a.this.b.f102f.f98f != null) {
                        th = "Android BigImageDrawingHelper loading image from remote failed, and the url is " + a.this.b.f102f.f98f + ". The Fresco throw error msg is " + f2.toString();
                    } else {
                        th = f2 != null ? f2.toString() : "";
                    }
                    a.this.a.a(th);
                }
            }
        }, PThreadExecutorsUtils.newSingleThreadExecutor(new DefaultThreadFactory("BigImageDrawingHelper")));
    }

    public boolean a(Context context, Canvas canvas, com.facebook.imagepipeline.k.b bVar, C0002a c0002a) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (DisplayMetricsHolder.b() == null || c0002a == null || (c0002a.b <= DisplayMetricsHolder.b().widthPixels * 3 && c0002a.c <= DisplayMetricsHolder.b().heightPixels && !c0002a.f96d)) {
            return false;
        }
        this.f93e = false;
        LLog.b("LynxImageHelper", "drawBigImage: w:" + c0002a.b + ", h:" + c0002a.c);
        c cVar = this.b;
        if (cVar == null || cVar.f100d == null || this.b.f102f.a != c0002a.a) {
            a();
            a(context2, bVar, c0002a);
            a(canvas, this.b);
            return true;
        }
        a(canvas, this.b);
        return true;
    }

    public boolean b(Context context, Canvas canvas, com.facebook.imagepipeline.k.b bVar, C0002a c0002a) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f93e = true;
        c cVar = this.b;
        if (cVar == null || cVar.f100d == null || this.b.f102f.a != c0002a.a) {
            a();
            a(context2, bVar, c0002a);
            a(canvas, this.b);
        } else {
            a(canvas, this.b);
        }
        return true;
    }

    public boolean c(Context context, Canvas canvas, com.facebook.imagepipeline.k.b bVar, C0002a c0002a) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f93e = true;
        c cVar = this.b;
        if (cVar == null || cVar.f100d == null || this.b.f102f.a != c0002a.a) {
            a();
            a(context2, bVar, c0002a);
        }
        c cVar2 = this.b;
        if (cVar2 == null || cVar2.f100d == null) {
            return false;
        }
        com.lynx.tasm.ui.image.a_.b.a((int) c0002a.b, (int) c0002a.c, this.b.f100d.getWidth(), this.b.f100d.getHeight(), c0002a.f97e, c0002a.h, c0002a.i, canvas, this.b.f100d);
        return true;
    }

    private void a(Canvas canvas, c cVar) {
        if (cVar == null || cVar.f100d == null || cVar.f100d.isRecycled()) {
            return;
        }
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        if (cVar.f102f.f97e == q.b.c && cVar.f102f.f96d) {
            BitmapShader bitmapShader = new BitmapShader(this.b.f100d, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);
            Matrix matrix = new Matrix();
            float min = Math.min((canvas.getWidth() * 1.0f) / this.b.f100d.getWidth(), (canvas.getHeight() * 1.0f) / this.b.f100d.getHeight());
            matrix.postScale(min, min);
            bitmapShader.setLocalMatrix(matrix);
            paint.setShader(bitmapShader);
            canvas.drawRect(new Rect(0, 0, canvas.getWidth(), canvas.getHeight()), paint);
            return;
        }
        Matrix matrix2 = new Matrix();
        matrix2.preTranslate(this.b.c.left, this.b.c.top);
        if (this.b.f101e) {
            matrix2.postScale(((this.b.c.right - this.b.c.left) * 1.0f) / (this.b.b.right - this.b.b.left), ((this.b.c.bottom - this.b.c.top) * 1.0f) / (this.b.b.bottom - this.b.b.top));
            canvas.drawBitmap(this.b.f100d, matrix2, paint);
        } else {
            matrix2.postScale(((this.b.c.right - this.b.c.left) * 1.0f) / this.b.f100d.getWidth(), ((this.b.c.bottom - this.b.c.top) * 1.0f) / this.b.f100d.getHeight());
            canvas.drawBitmap(this.b.f100d, matrix2, paint);
        }
    }

    private static void b(Closeable closeable) {
        Closeable closeable2 = (Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, "com.byted.broadcast.lite");
        if (closeable2 != null) {
            try {
                closeable2.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a() {
        c cVar = this.b;
        if (cVar != null) {
            cVar.a();
        }
        this.b = null;
    }
}
