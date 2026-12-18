package com.lynx.tasm.image;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class LynxFlattenImageUI extends LynxFlattenUI {
    private final d a;
    private e b;
    private final c c;

    /* renamed from: d, reason: collision with root package name */
    private e f13d;

    /* renamed from: e, reason: collision with root package name */
    private com.lynx.d.b<Bitmap> f14e;

    /* renamed from: f, reason: collision with root package name */
    private com.lynx.d.b<Bitmap> f15f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f16g;
    private boolean h;
    private final Paint i;
    private final Rect j;
    private final Rect k;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxFlattenImageUI(com.lynx.tasm.behavior.j r4) {
        /*
            r3 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.lynx.tasm.behavior.j r4 = (com.lynx.tasm.behavior.j) r4
            r3.<init>(r4)
            android.graphics.Paint r0 = new android.graphics.Paint
            r1 = 1
            r0.<init>(r1)
            r3.i = r0
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r3.j = r2
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r3.k = r2
            r0.setFilterBitmap(r1)
            com.lynx.tasm.image.d r0 = new com.lynx.tasm.image.d
            com.lynx.tasm.image.LynxFlattenImageUI$1 r1 = new com.lynx.tasm.image.LynxFlattenImageUI$1
            r1.<init>()
            r0.<init>(r4, r3, r1)
            r3.a = r0
            com.lynx.tasm.image.c r4 = r0.a()
            r3.c = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.image.LynxFlattenImageUI.<init>(com.lynx.tasm.behavior.j):void");
    }

    public void c(Canvas canvas) {
        Bitmap bitmap;
        com.lynx.d.b<Bitmap> bVar;
        Bitmap bitmap2;
        com.lynx.d.b<Bitmap> bVar2;
        super.c(canvas);
        if (this.f16g && (bVar2 = this.f14e) != null && bVar2.c() != null) {
            if (this.b == null) {
                this.b = com.lynx.tasm.image.b_.c.a();
            }
            this.b.a(canvas, this.f14e, this.c);
            return;
        }
        com.lynx.d.b<Bitmap> bVar3 = this.f14e;
        if (bVar3 != null && (bitmap2 = (Bitmap) ZeusTransformUtils.preCheckCast(bVar3.c(), Bitmap.class, "com.byted.broadcast.lite")) != null) {
            a(bitmap2, getWidth(), getHeight());
            canvas.drawBitmap(bitmap2, this.j, this.k, this.i);
            return;
        }
        if (this.h && (bVar = this.f15f) != null && bVar.c() != null) {
            if (this.f13d == null) {
                this.f13d = com.lynx.tasm.image.b_.c.b();
            }
            this.f13d.a(canvas, this.f15f, this.c);
        } else {
            com.lynx.d.b<Bitmap> bVar4 = this.f15f;
            if (bVar4 == null || (bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(bVar4.c(), Bitmap.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            a(bitmap, getWidth(), getHeight());
            canvas.drawBitmap(bitmap, this.j, this.k, this.i);
        }
    }

    private void a(Bitmap bitmap, int i, int i2) {
        this.j.left = 0;
        this.j.top = 0;
        this.j.right = bitmap.getWidth();
        this.j.bottom = bitmap.getHeight();
        this.k.left = 0;
        this.k.top = 0;
        this.k.right = i;
        this.k.bottom = i2;
    }

    public void updateAttributes(q qVar) {
        super.updateAttributes(qVar);
        this.a.a(qVar);
    }

    public void afterPropsUpdated(q qVar) {
        super.afterPropsUpdated(qVar);
        this.a.a(qVar);
    }

    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        this.a.a(getWidth(), getHeight(), this.mPaddingLeft, this.mPaddingTop, this.mPaddingRight, this.mPaddingBottom, this.mBorderLeftWidth, this.mBorderTopWidth, this.mBorderRightWidth, this.mBorderBottomWidth);
    }

    public void setBorderRadius(int i, float f2, float f3) {
        super.setBorderRadius(i, f2, f3);
        this.a.a(i, f2, f3);
    }

    public void setEvents(Map<String, com.lynx.tasm.b_.a> map) {
        Map<String, com.lynx.tasm.b_.a> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        super.setEvents(map2);
        this.a.a(map2);
    }

    public void destroy() {
        com.lynx.d.b<Bitmap> bVar = this.f15f;
        if (bVar != null) {
            bVar.d();
            this.f15f = null;
        }
        com.lynx.d.b<Bitmap> bVar2 = this.f14e;
        if (bVar2 != null) {
            bVar2.d();
            this.f14e = null;
        }
        this.a.c();
        e eVar = this.b;
        if (eVar != null) {
            eVar.b();
            this.b = null;
        }
        e eVar2 = this.f13d;
        if (eVar2 != null) {
            eVar2.b();
            this.f13d = null;
        }
        super.destroy();
    }
}
