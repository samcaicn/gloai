package com.lynx.tasm.ui.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.lynx.devtoolwrapper.LynxDevtoolGlobalHelper;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.ui.image.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FrescoBackgroundImageDrawable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends com.lynx.tasm.behavior.ui.a_.c implements Drawable.Callback, j.a {
    private j a;
    private Drawable b;
    private boolean c;

    /* renamed from: d, reason: collision with root package name */
    private int f80d;

    /* renamed from: e, reason: collision with root package name */
    private int f81e;

    /* renamed from: f, reason: collision with root package name */
    private int f82f;

    /* renamed from: g, reason: collision with root package name */
    private int f83g;
    private boolean h;
    private final Context i;

    @Override // com.lynx.tasm.ui.image.j.a
    public void U_() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = null;
        this.c = false;
        this.f80d = 0;
        this.f81e = 0;
        this.f82f = 0;
        this.f83g = 0;
        this.h = false;
        this.i = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        j jVar = new j(context2, com.facebook.drawee.backends.pipeline.c.a(), null, null, this, true);
        this.a = jVar;
        jVar.b(true);
        this.a.a(g.AUTO);
        this.a.b = new e(this, context2, str) { // from class: com.lynx.tasm.ui.image.a_.1
            final /* synthetic */ Context a;
            final /* synthetic */ String b;
            final /* synthetic */ a c;

            {
                Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
                this.c = this;
                this.a = ZeusTransformUtils.wrapperContext(context3, "com.byted.broadcast.lite");
                this.b = str;
            }

            @Override // com.lynx.tasm.ui.image.e
            public void a(int i, int i2) {
                this.c.f80d = i;
                this.c.f81e = i2;
            }

            @Override // com.lynx.tasm.ui.image.e
            public void a(String str2) {
                if (ZeusTransformUtils.instanceOf(this.a, com.lynx.tasm.behavior.j.class)) {
                    ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(this.a, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")).a(this.b, "image", str2);
                }
            }
        };
        this.a.d(str);
    }

    public boolean a() {
        return this.b != null;
    }

    public int b() {
        return this.f80d;
    }

    public int c() {
        return this.f81e;
    }

    private void f() {
        if (this.c) {
            return;
        }
        this.a.a();
        this.c = true;
        this.a.a(true);
        this.a.a(this.f82f, this.f83g, 0, 0, 0, 0);
    }

    public void a(Bitmap.Config config) {
        this.a.a(config);
    }

    public void d() {
        f();
    }

    public void e() {
        this.a.b();
        this.c = false;
    }

    public void a(int i, int i2) {
        this.f82f = i;
        this.f83g = i2;
        this.a.a(i, i2, 0, 0, 0, 0);
        f();
    }

    @Override // com.lynx.tasm.ui.image.j.a
    public void a(Drawable drawable) {
        if (this.h) {
            return;
        }
        this.b = drawable;
        drawable.setBounds(getBounds());
        this.b.setCallback(this);
        invalidateSelf();
    }

    @Override // com.lynx.tasm.ui.image.j.a
    public void a(com.facebook.common.g.a<?> aVar) {
        if (aVar == null || !aVar.d()) {
            return;
        }
        Bitmap bitmap = null;
        Object a = aVar.a();
        if (ZeusTransformUtils.instanceOf(a, com.facebook.imagepipeline.g.b.class)) {
            bitmap = ((com.facebook.imagepipeline.g.b) ZeusTransformUtils.preCheckCast(a, com.facebook.imagepipeline.g.b.class, "com.byted.broadcast.lite")).f();
        } else if (ZeusTransformUtils.instanceOf(a, Bitmap.class)) {
            bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(a, Bitmap.class, "com.byted.broadcast.lite");
        }
        if (bitmap != null) {
            this.h = true;
            BitmapDrawable bitmapDrawable = new BitmapDrawable(ZeusTransformUtils.getResources(this.i, "com.byted.broadcast.lite"), bitmap.copy(bitmap.getConfig(), true));
            this.b = bitmapDrawable;
            bitmapDrawable.setBounds(getBounds());
            this.b.setCallback(this);
            this.f80d = bitmap.getWidth();
            this.f81e = bitmap.getHeight();
            invalidateSelf();
            if (LynxEnv.e().r()) {
                LynxDevtoolGlobalHelper.getInstance().recordResourceWithImage(this.a.c(), bitmap);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        com.lynx.tasm.utils.k.a((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), drawable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        com.lynx.tasm.utils.k.a((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), drawable);
    }

    public void draw(Canvas canvas) {
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Drawable drawable = this.b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }
}
