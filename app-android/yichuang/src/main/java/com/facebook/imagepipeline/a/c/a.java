package com.facebook.imagepipeline.a.c;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.a.a.e;
import com.facebook.imagepipeline.a.b.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: AnimatedDrawableBackendImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements com.facebook.imagepipeline.a.a.a {
    private final com.facebook.imagepipeline.a.d.a a;
    private final e b;
    private final com.facebook.imagepipeline.a.a.c c;
    private final Rect d;
    private final int[] e;
    private final int[] f;
    private final int g;
    private final com.facebook.imagepipeline.a.a.b[] h;
    private final Rect i = new Rect();
    private final Rect j = new Rect();
    private int k = 2;

    @Nullable
    private Bitmap l;
    private boolean m;

    public a(com.facebook.imagepipeline.a.d.a aVar, e eVar, Rect rect) {
        this.a = aVar;
        this.b = eVar;
        com.facebook.imagepipeline.a.a.c a = eVar.a();
        this.c = a;
        int[] d = a.d();
        this.e = d;
        aVar.a(d);
        this.g = aVar.b(d);
        this.f = aVar.c(d);
        this.d = a(a, rect);
        this.h = new com.facebook.imagepipeline.a.a.b[a.c()];
        for (int i = 0; i < this.c.c(); i++) {
            this.h[i] = this.c.b(i);
        }
    }

    private static Rect a(com.facebook.imagepipeline.a.a.c cVar, Rect rect) {
        com.facebook.imagepipeline.a.a.c cVar2 = (com.facebook.imagepipeline.a.a.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.a.a.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (rect == null) {
            return new Rect(0, 0, cVar2.a(), cVar2.b());
        }
        return new Rect(0, 0, Math.min(rect.width(), cVar2.a()), Math.min(rect.height(), cVar2.b()));
    }

    @Override // com.facebook.imagepipeline.a.a.a
    public int a() {
        return this.c.c();
    }

    @Override // com.facebook.imagepipeline.a.a.a
    public int b() {
        return this.c.e();
    }

    @Override // com.facebook.imagepipeline.a.a.a
    public int c() {
        return this.c.a();
    }

    @Override // com.facebook.imagepipeline.a.a.a
    public int d() {
        return this.c.b();
    }

    @Override // com.facebook.imagepipeline.a.a.a
    public int e() {
        return this.d.width();
    }

    @Override // com.facebook.imagepipeline.a.a.a
    public int f() {
        return this.d.height();
    }

    @Override // com.facebook.imagepipeline.a.a.a
    public com.facebook.imagepipeline.a.a.b a(int i) {
        return this.h[i];
    }

    @Override // com.facebook.imagepipeline.a.a.a
    public int b(int i) {
        return this.e[i];
    }

    @Override // com.facebook.imagepipeline.a.a.a
    public com.facebook.imagepipeline.a.a.a a(Rect rect) {
        return a(this.c, rect).equals(this.d) ? this : new a(this.a, this.b, rect);
    }

    @Override // com.facebook.imagepipeline.a.a.a
    public void a(int i, Canvas canvas) {
        com.facebook.imagepipeline.a.a.d c = this.c.c(i);
        try {
            if (this.c.f()) {
                a(canvas, c);
            } else {
                b(canvas, c);
            }
        } finally {
            c.a();
        }
    }

    private synchronized void a(int i, int i2) {
        Bitmap bitmap = this.l;
        if (bitmap != null && (bitmap.getWidth() < i || this.l.getHeight() < i2)) {
            g();
        }
        if (this.l == null) {
            f a = com.facebook.imagepipeline.a.b.b.a();
            Bitmap a2 = a != null ? a.a(i, i2, Bitmap.Config.ARGB_8888, this.k) : null;
            if (a2 != null) {
                this.l = a2;
                this.m = true;
            } else {
                this.l = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.m = false;
            }
        }
    }

    private void a(Canvas canvas, com.facebook.imagepipeline.a.a.d dVar) {
        com.facebook.imagepipeline.a.a.d dVar2 = (com.facebook.imagepipeline.a.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.imagepipeline.a.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        double width = this.d.width() / this.c.a();
        double height = this.d.height() / this.c.b();
        int round = (int) Math.round(dVar2.b() * width);
        int round2 = (int) Math.round(dVar2.c() * height);
        int d = (int) (dVar2.d() * width);
        int e = (int) (dVar2.e() * height);
        synchronized (this) {
            int width2 = this.d.width();
            int height2 = this.d.height();
            a(width2, height2);
            synchronized (this.l) {
                this.l.eraseColor(0);
                try {
                    dVar2.a(round, round2, this.l);
                    this.i.set(0, 0, width2, height2);
                    this.j.set(d, e, width2 + d, height2 + e);
                    canvas.drawBitmap(this.l, this.i, this.j, (Paint) null);
                } catch (IllegalStateException e2) {
                    throw new IllegalStateException(e2.getMessage() + a(this.l, round, round2, this.d, this.k));
                }
            }
        }
    }

    private void b(Canvas canvas, com.facebook.imagepipeline.a.a.d dVar) {
        com.facebook.imagepipeline.a.a.d dVar2 = (com.facebook.imagepipeline.a.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.imagepipeline.a.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int b = dVar2.b();
        int c = dVar2.c();
        int d = dVar2.d();
        int e = dVar2.e();
        synchronized (this) {
            a(b, c);
            synchronized (this.l) {
                this.l.eraseColor(0);
                try {
                    dVar2.a(b, c, this.l);
                    this.i.set(0, 0, b, c);
                    this.j.set(0, 0, b, c);
                    canvas.save();
                    canvas.translate(d, e);
                    canvas.drawBitmap(this.l, this.i, this.j, (Paint) null);
                    canvas.restore();
                } catch (IllegalStateException e2) {
                    throw new IllegalStateException(e2.getMessage() + a(this.l, b, c, null, this.k));
                }
            }
        }
    }

    private synchronized void g() {
        Bitmap bitmap = this.l;
        if (bitmap != null) {
            if (!this.m) {
                bitmap.recycle();
            }
            this.l = null;
        }
    }

    public void c(int i) {
        this.k = i;
    }

    private String a(Bitmap bitmap, int i, int i2, Rect rect, int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append(", mTempBitmap:");
        sb.append(bitmap.getWidth());
        sb.append("x");
        sb.append(bitmap.getHeight());
        sb.append(", frame:");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        if (rect != null) {
            sb.append(", renderedBounds:");
            sb.append(rect.width());
            sb.append("x");
            sb.append(rect.height());
        }
        sb.append(", decodeType:");
        sb.append(i3);
        return sb.toString();
    }
}
