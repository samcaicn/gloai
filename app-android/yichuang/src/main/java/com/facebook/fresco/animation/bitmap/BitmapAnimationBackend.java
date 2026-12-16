package com.facebook.fresco.animation.bitmap;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.fresco.animation.a.c;
import com.facebook.fresco.animation.a.d;
import com.facebook.imagepipeline.b.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import javax.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BitmapAnimationBackend implements com.facebook.fresco.animation.a.a, c.a {
    private static final Class<?> a = BitmapAnimationBackend.class;
    private final f b;
    private final com.facebook.fresco.animation.bitmap.a c;
    private final d d;
    private final b e;

    @Nullable
    private com.facebook.fresco.animation.bitmap.b.a f;

    @Nullable
    private final com.facebook.fresco.animation.bitmap.b.b g;
    private final Paint h;

    @Nullable
    private Rect i;
    private int j;
    private int k;
    private Bitmap.Config l;

    @Nullable
    private a m;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface FrameType {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(BitmapAnimationBackend bitmapAnimationBackend, int i);

        void a(BitmapAnimationBackend bitmapAnimationBackend, int i, int i2);

        void b(BitmapAnimationBackend bitmapAnimationBackend, int i);
    }

    public BitmapAnimationBackend(f fVar, com.facebook.fresco.animation.bitmap.a aVar, d dVar, b bVar, @Nullable com.facebook.fresco.animation.bitmap.b.a aVar2, @Nullable com.facebook.fresco.animation.bitmap.b.b bVar2) {
        com.facebook.fresco.animation.bitmap.a aVar3 = (com.facebook.fresco.animation.bitmap.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.bitmap.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        b bVar3 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.fresco.animation.bitmap.b.a aVar4 = (com.facebook.fresco.animation.bitmap.b.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.facebook.fresco.animation.bitmap.b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.fresco.animation.bitmap.b.b bVar4 = (com.facebook.fresco.animation.bitmap.b.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.facebook.fresco.animation.bitmap.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.l = Bitmap.Config.ARGB_8888;
        this.b = fVar;
        this.c = aVar3;
        this.d = dVar2;
        this.e = bVar3;
        this.f = aVar4;
        this.g = bVar4;
        this.h = new Paint(6);
        g();
    }

    public void a(Bitmap.Config config) {
        this.l = config;
    }

    public void a(com.facebook.fresco.animation.bitmap.b.a aVar) {
        this.f = (com.facebook.fresco.animation.bitmap.b.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.bitmap.b.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.facebook.fresco.animation.a.d
    public int e() {
        return this.d.e();
    }

    @Override // com.facebook.fresco.animation.a.d
    public int c(int i) {
        return this.d.c(i);
    }

    @Override // com.facebook.fresco.animation.a.d
    public int a() {
        return this.d.a();
    }

    @Override // com.facebook.fresco.animation.a.a
    public boolean a(Drawable drawable, Canvas canvas, int i) {
        com.facebook.fresco.animation.bitmap.b.b bVar;
        a aVar;
        a aVar2 = this.m;
        if (aVar2 != null) {
            aVar2.a(this, i);
        }
        boolean a2 = a(canvas, i, 0);
        if (!a2 && (aVar = this.m) != null) {
            aVar.b(this, i);
        }
        com.facebook.fresco.animation.bitmap.b.a aVar3 = this.f;
        if (aVar3 != null && (bVar = this.g) != null) {
            aVar3.a(bVar, this.c, this, i);
        }
        return a2;
    }

    private boolean a(Canvas canvas, int i, int i2) {
        com.facebook.common.g.a<Bitmap> a2;
        boolean a3;
        int i3 = 3;
        boolean z = false;
        try {
            if (i2 == 0) {
                a2 = this.c.a(i);
                a3 = a(i, a2, canvas, 0);
                i3 = 1;
            } else if (i2 == 1) {
                a2 = this.c.a(i, this.j, this.k);
                if (a(i, a2) && a(i, a2, canvas, 1)) {
                    z = true;
                }
                a3 = z;
                i3 = 2;
            } else if (i2 == 2) {
                a2 = this.b.b(this.j, this.k, this.l);
                if (a(i, a2) && a(i, a2, canvas, 2)) {
                    z = true;
                }
                a3 = z;
            } else {
                if (i2 != 3) {
                    return false;
                }
                a2 = this.c.b(i);
                a3 = a(i, a2, canvas, 3);
                i3 = -1;
            }
            com.facebook.common.g.a.c(a2);
            return (a3 || i3 == -1) ? a3 : a(canvas, i, i3);
        } catch (RuntimeException e) {
            com.facebook.common.d.a.a(a, "Failed to create frame bitmap", (Throwable) e);
            return false;
        } finally {
            com.facebook.common.g.a.c(null);
        }
    }

    @Override // com.facebook.fresco.animation.a.a
    public void a(int i) {
        this.h.setAlpha(i);
    }

    @Override // com.facebook.fresco.animation.a.a
    public void a(@Nullable ColorFilter colorFilter) {
        this.h.setColorFilter(colorFilter);
    }

    @Override // com.facebook.fresco.animation.a.a
    public void a(@Nullable Rect rect) {
        this.i = rect;
        this.e.a(rect);
        g();
    }

    @Override // com.facebook.fresco.animation.a.a
    public int b() {
        return this.j;
    }

    @Override // com.facebook.fresco.animation.a.a
    public int c() {
        return this.k;
    }

    @Override // com.facebook.fresco.animation.a.a
    public void d() {
        this.c.a();
    }

    @Override // com.facebook.fresco.animation.a.a
    public boolean b(int i) {
        return this.c.c(i);
    }

    @Override // com.facebook.fresco.animation.a.c.a
    public void f() {
        d();
    }

    private void g() {
        int a2 = this.e.a();
        this.j = a2;
        if (a2 == -1) {
            Rect rect = this.i;
            this.j = rect == null ? -1 : rect.width();
        }
        int b = this.e.b();
        this.k = b;
        if (b == -1) {
            Rect rect2 = this.i;
            this.k = rect2 != null ? rect2.height() : -1;
        }
    }

    private boolean a(int i, @Nullable com.facebook.common.g.a<Bitmap> aVar) {
        if (!com.facebook.common.g.a.a((com.facebook.common.g.a<?>) aVar)) {
            return false;
        }
        boolean a2 = this.e.a(i, (Bitmap) ZeusTransformUtils.preCheckCast(aVar.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (!a2) {
            com.facebook.common.g.a.c(aVar);
        }
        return a2;
    }

    private boolean a(int i, @Nullable com.facebook.common.g.a<Bitmap> aVar, Canvas canvas, int i2) {
        if (!com.facebook.common.g.a.a((com.facebook.common.g.a<?>) aVar)) {
            return false;
        }
        if (this.i == null) {
            canvas.drawBitmap((Bitmap) ZeusTransformUtils.preCheckCast(aVar.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0.0f, 0.0f, this.h);
        } else {
            canvas.drawBitmap((Bitmap) ZeusTransformUtils.preCheckCast(aVar.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Rect) null, this.i, this.h);
        }
        if (i2 != 3) {
            this.c.a(i, aVar, i2);
        }
        a aVar2 = this.m;
        if (aVar2 == null) {
            return true;
        }
        aVar2.a(this, i, i2);
        return true;
    }
}
