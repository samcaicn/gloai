package com.lynx.tasm.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LynxImageView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class g extends View {
    private e a;
    private e b;
    private c c;

    /* renamed from: d, reason: collision with root package name */
    private com.lynx.d.b<Bitmap> f49d;

    /* renamed from: e, reason: collision with root package name */
    private com.lynx.d.b<Bitmap> f50e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f51f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f52g;
    private final Paint h;
    private final Rect i;
    private final Rect j;
    private String k;

    public g(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        Paint paint = new Paint(1);
        this.h = paint;
        this.i = new Rect();
        this.j = new Rect();
        paint.setFilterBitmap(true);
    }

    public void a(c cVar) {
        this.c = cVar;
    }

    public void a(com.lynx.d.b<Bitmap> bVar, boolean z) {
        e eVar;
        this.f51f = z;
        if (z && (eVar = this.a) != null) {
            eVar.a();
        }
        this.f49d = bVar;
        invalidate();
    }

    public void b(com.lynx.d.b<Bitmap> bVar, boolean z) {
        e eVar;
        this.f52g = z;
        if (z && (eVar = this.b) != null) {
            eVar.a();
        }
        this.f50e = bVar;
        invalidate();
    }

    public void a(String str) {
        this.k = str;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmap;
        com.lynx.d.b<Bitmap> bVar;
        Bitmap bitmap2;
        com.lynx.d.b<Bitmap> bVar2;
        super.onDraw(canvas);
        if (this.f51f && (bVar2 = this.f49d) != null && bVar2.c() != null) {
            if (this.a == null) {
                this.a = com.lynx.tasm.image.b_.c.a();
            }
            this.a.a(canvas, this.f49d, this.c);
            return;
        }
        com.lynx.d.b<Bitmap> bVar3 = this.f49d;
        if (bVar3 != null && (bitmap2 = (Bitmap) ZeusTransformUtils.preCheckCast(bVar3.c(), Bitmap.class, "com.byted.broadcast.lite")) != null) {
            a(bitmap2, getWidth(), getHeight());
            canvas.drawBitmap(bitmap2, this.i, this.j, this.h);
            return;
        }
        if (this.f52g && (bVar = this.f50e) != null && bVar.c() != null) {
            if (this.b == null) {
                this.b = com.lynx.tasm.image.b_.c.b();
            }
            this.b.a(canvas, this.f50e, this.c);
        } else {
            com.lynx.d.b<Bitmap> bVar4 = this.f50e;
            if (bVar4 == null || (bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(bVar4.c(), Bitmap.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            a(bitmap, getWidth(), getHeight());
            canvas.drawBitmap(bitmap, this.i, this.j, this.h);
        }
    }

    private void a(Bitmap bitmap, int i, int i2) {
        this.i.left = 0;
        this.i.top = 0;
        this.i.right = bitmap.getWidth();
        this.i.bottom = bitmap.getHeight();
        this.j.left = 0;
        this.j.top = 0;
        this.j.right = i;
        this.j.bottom = i2;
    }

    public void a() {
        com.lynx.d.b<Bitmap> bVar = this.f50e;
        if (bVar != null) {
            bVar.d();
            this.f50e = null;
        }
        com.lynx.d.b<Bitmap> bVar2 = this.f49d;
        if (bVar2 != null) {
            bVar2.d();
            this.f49d = null;
        }
        e eVar = this.a;
        if (eVar != null) {
            eVar.b();
            this.a = null;
        }
        e eVar2 = this.b;
        if (eVar2 != null) {
            eVar2.b();
            this.b = null;
        }
    }
}
