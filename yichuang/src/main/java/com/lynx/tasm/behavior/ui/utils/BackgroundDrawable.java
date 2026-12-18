package com.lynx.tasm.behavior.ui.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.utils.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BackgroundDrawable extends Drawable {
    private float A;
    private UIShadowProxy.a B;
    private final g a;
    private final g b;
    private g c;
    private g d;
    private c[] e;
    private PathEffect f;
    private a g;
    private a h;
    private Map<a.EnumC0161a, a> i;
    private Path j;
    private Path k;
    private PointF l;
    private PointF m;
    private PointF n;
    private PointF o;
    private final Rect p;
    private final Rect q;
    private boolean r;
    private boolean s;
    private final Paint t;
    private int u;
    private int v;
    private com.lynx.tasm.behavior.ui.a_.d w;
    private b x;
    private final com.lynx.tasm.behavior.j y;
    private int z;

    private static int a(float f, float f2) {
        return ((((int) f) << 24) & (-16777216)) | (((int) f2) & 16777215);
    }

    private static int a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = (i4 > 0 ? i8 : -1) & (i > 0 ? i5 : -1) & (i2 > 0 ? i6 : -1) & (i3 > 0 ? i7 : -1);
        if (i <= 0) {
            i5 = 0;
        }
        if (i2 <= 0) {
            i6 = 0;
        }
        int i10 = i5 | i6;
        if (i3 <= 0) {
            i7 = 0;
        }
        int i11 = i10 | i7;
        if (i4 <= 0) {
            i8 = 0;
        }
        if (i9 == (i11 | i8)) {
            return i9;
        }
        return 0;
    }

    private static int b(int i) {
        return (i & (-16777216)) | ((16711422 & i) >> 1);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        public RectF a;
        public float[] b;
        public Path c;
        public boolean d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.lynx.tasm.behavior.ui.utils.BackgroundDrawable$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public enum EnumC0161a {
            CENTER,
            INNER2,
            OUTER2,
            INNER3,
            OUTER3;

            public static EnumC0161a valueOf(String str) {
                return (EnumC0161a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0161a.class, str), EnumC0161a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            public float a() {
                int i = AnonymousClass1.a[ordinal()];
                if (i == 1) {
                    return 0.5f;
                }
                if (i == 2) {
                    return 0.75f;
                }
                if (i == 3) {
                    return 0.25f;
                }
                if (i != 4) {
                    return i != 5 ? 0.0f : 0.16666667f;
                }
                return 0.8333333f;
            }
        }

        public void a(Rect rect, float[] fArr, RectF rectF, float f) {
            if (this.a == null) {
                this.a = new RectF();
            }
            this.a.left = rect.left + (rectF.left * f);
            this.a.top = rect.top + (rectF.top * f);
            this.a.right = rect.right - (rectF.right * f);
            this.a.bottom = rect.bottom - (rectF.bottom * f);
            float[] a = a(fArr, rectF, f);
            this.b = a;
            this.d = a(a);
            Path path = this.c;
            if (path == null) {
                this.c = new Path();
            } else {
                path.reset();
            }
            this.c.addRoundRect(this.a, this.b, Path.Direction.CW);
        }

        public static float[] a(float[] fArr, RectF rectF, float f) {
            return new float[]{Math.max(fArr[0] - (rectF.left * f), 0.0f), Math.max(fArr[1] - (rectF.top * f), 0.0f), Math.max(fArr[2] - (rectF.right * f), 0.0f), Math.max(fArr[3] - (rectF.top * f), 0.0f), Math.max(fArr[4] - (rectF.right * f), 0.0f), Math.max(fArr[5] - (rectF.bottom * f), 0.0f), Math.max(fArr[6] - (rectF.left * f), 0.0f), Math.max(fArr[7] - (rectF.bottom * f), 0.0f)};
        }

        public static boolean a(float[] fArr) {
            int i;
            while (i <= 6) {
                float f = fArr[i] - fArr[0];
                if (f <= 1.0E-4f && f >= -1.0E-4f) {
                    float f2 = fArr[i + 1] - fArr[1];
                    i = (f2 <= 1.0E-4f && f2 >= -1.0E-4f) ? i + 2 : 2;
                }
                return false;
            }
            return true;
        }

        public void a(Canvas canvas, Paint paint) {
            if (this.d) {
                RectF rectF = this.a;
                float[] fArr = this.b;
                canvas.drawRoundRect(rectF, fArr[0], fArr[1], paint);
                return;
            }
            canvas.drawPath(this.c, paint);
        }
    }

    private a a(a.EnumC0161a enumC0161a) {
        Map<a.EnumC0161a, a> map;
        if (enumC0161a == null || (map = this.i) == null) {
            return null;
        }
        return (a) ZeusTransformUtils.preCheckCast(map.get(enumC0161a), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private a a(a.EnumC0161a enumC0161a, Rect rect, float[] fArr, RectF rectF) {
        a aVar = null;
        if (enumC0161a == null) {
            return null;
        }
        try {
            Map<a.EnumC0161a, a> map = this.i;
            if (map != null) {
                aVar = (a) ZeusTransformUtils.preCheckCast(map.get(enumC0161a), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } else {
                this.i = new HashMap();
            }
            if (aVar == null) {
                a aVar2 = new a();
                try {
                    this.i.put(enumC0161a, aVar2);
                    aVar = aVar2;
                } catch (Exception e) {
                    e = e;
                    aVar = aVar2;
                    LLog.e("BackgroundDrawable", "updateCachePath exception:" + e.toString());
                    return aVar;
                }
            }
            aVar.a(rect, fArr, rectF, enumC0161a.a());
        } catch (Exception e2) {
            e = e2;
        }
        return aVar;
    }

    public BackgroundDrawable(com.lynx.tasm.behavior.j jVar, float f) {
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.p = new Rect();
        this.q = new Rect();
        this.r = false;
        this.s = true;
        this.t = new Paint(1);
        this.u = 0;
        this.v = 255;
        this.w = null;
        this.y = jVar2;
        this.A = f;
        this.w = new com.lynx.tasm.behavior.ui.a_.d(jVar2, this, f);
        this.b = new g();
        if (jVar2.s().c()) {
            this.a = new g(d.MEIDIUM.a());
        } else {
            this.a = new g();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        a(canvas);
        b bVar = this.x;
        if (bVar == null || !bVar.d()) {
            c(canvas);
        } else {
            b(canvas);
        }
        UIShadowProxy.a aVar = this.B;
        if (aVar != null) {
            aVar.a(canvas);
        }
    }

    public void a(Canvas canvas) {
        a aVar;
        a aVar2;
        int a2 = e.a(this.u, this.v);
        if (Color.alpha(a2) != 0) {
            this.t.setColor(a2);
            this.t.setStyle(Paint.Style.FILL);
            b bVar = this.x;
            if (bVar == null || !bVar.d()) {
                canvas.drawRect(getBounds(), this.t);
            } else if (j()) {
                if (this.w.b() == 1) {
                    if (o() && (aVar2 = this.h) != null) {
                        aVar2.a(canvas, this.t);
                    } else {
                        a aVar3 = this.g;
                        if (aVar3 != null) {
                            aVar3.a(canvas, this.t);
                        }
                    }
                } else if (this.w.b() == 0 && (aVar = this.g) != null) {
                    aVar.a(canvas, this.t);
                } else {
                    canvas.drawRect(this.q, this.t);
                }
            }
        }
        if (this.w.a()) {
            canvas.save();
            RectF rectF = new RectF(getBounds());
            RectF rectF2 = new RectF(this.p);
            RectF rectF3 = new RectF(this.q);
            if (this.x != null) {
                j();
            }
            a aVar4 = this.h;
            Path path = aVar4 != null ? aVar4.c : null;
            if (this.a != null) {
                if (path != null) {
                    canvas.clipPath(path);
                } else {
                    canvas.clipRect(rectF);
                }
            }
            this.w.a(canvas, rectF, rectF2, rectF3, rectF, this.a != null ? null : path);
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.s = true;
        this.w.a(rect);
        h();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.v) {
            this.v = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.v;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return e.a(e.a(this.u, this.v));
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Path path;
        if (Build.VERSION.SDK_INT < 21) {
            super.getOutline(outline);
        } else if (this.x != null && j() && (path = this.j) != null) {
            outline.setConvexPath(path);
        } else {
            outline.setRect(getBounds());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Bitmap.Config config) {
        com.lynx.tasm.behavior.ui.a_.d dVar = this.w;
        if (dVar == null) {
            return;
        }
        dVar.a(config);
        invalidateSelf();
    }

    public void a(ReadableArray readableArray) {
        this.w.a((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        invalidateSelf();
    }

    public void a(ReadableArray readableArray, float[] fArr, float[] fArr2, int[] iArr, int[] iArr2, int[] iArr3) {
        this.w.a((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), fArr, fArr2, iArr, iArr2, iArr3);
        invalidateSelf();
    }

    public void b(ReadableArray readableArray) {
        this.w.b((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        invalidateSelf();
    }

    public void c(ReadableArray readableArray) {
        this.w.f((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        invalidateSelf();
    }

    public void d(ReadableArray readableArray) {
        this.w.c((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        invalidateSelf();
    }

    public void e(ReadableArray readableArray) {
        this.w.d((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        invalidateSelf();
    }

    public void f(ReadableArray readableArray) {
        this.w.e((ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        invalidateSelf();
    }

    public void a(int i, float f) {
        if (com.lynx.tasm.utils.d.a(this.a.b(i), f)) {
            return;
        }
        this.a.a(i, f);
        this.s = true;
        h();
        invalidateSelf();
    }

    public void b(int i, float f) {
        if (com.lynx.tasm.utils.d.a(this.b.b(i), f)) {
            return;
        }
        this.b.a(i, f);
        this.s = true;
        this.r = true;
        h();
        invalidateSelf();
    }

    private void h() {
        Rect bounds = getBounds();
        this.p.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        RectF c = c();
        this.p.left = (int) (r1.left + c.left);
        this.p.top = (int) (r1.top + c.top);
        this.p.right = (int) (r1.right - c.right);
        this.p.bottom = (int) (r1.bottom - c.bottom);
        this.q.set(this.p.left, this.p.top, this.p.right, this.p.bottom);
        if (this.b != null) {
            this.q.left = (int) (r0.left + this.b.a(0));
            this.q.top = (int) (r0.top + this.b.a(1));
            this.q.right = (int) (r0.right - this.b.a(2));
            this.q.bottom = (int) (r0.bottom - this.b.a(3));
        }
    }

    public void a(int i, float f, float f2) {
        c(i, f);
        d(i, f2);
    }

    private void c(int i, float f) {
        if (this.c == null) {
            this.c = new g(0.0f);
        }
        if (com.lynx.tasm.utils.d.a(this.c.b(i), f)) {
            return;
        }
        this.c.a(i, f);
        invalidateSelf();
    }

    private void d(int i, float f) {
        if (this.d == null) {
            this.d = new g(255.0f);
        }
        if (com.lynx.tasm.utils.d.a(this.d.b(i), f)) {
            return;
        }
        this.d.a(i, f);
        invalidateSelf();
    }

    public c a(int i) {
        c[] cVarArr;
        if (i > 8 || i < 0 || (cVarArr = this.e) == null) {
            return null;
        }
        if (cVarArr[i] != null) {
            return cVarArr[i];
        }
        return cVarArr[8];
    }

    public void a(int i, int i2) {
        if (i > 8 || i < 0) {
            return;
        }
        if (this.e == null) {
            this.e = new c[9];
        }
        try {
            c a2 = c.a(i2);
            c[] cVarArr = this.e;
            if (cVarArr[i] != a2) {
                cVarArr[i] = a2;
                invalidateSelf();
            }
        } catch (Throwable unused) {
        }
    }

    public b a() {
        return this.x;
    }

    public void a(int i, b.a aVar) {
        if (i <= 0 || i > 8) {
            return;
        }
        b bVar = this.x;
        if (bVar == null) {
            this.x = new b();
            i();
        } else {
            bVar.a();
        }
        if (this.x.a(i - 1, aVar)) {
            this.s = true;
            invalidateSelf();
        }
    }

    private void i() {
        if (this.x != null) {
            Rect bounds = getBounds();
            this.x.a(b() == 1 ? 0 | b.a : 0);
            this.x.a(bounds.width(), bounds.height());
        }
    }

    public void setColor(int i) {
        this.u = i;
        invalidateSelf();
    }

    public int b() {
        return this.z;
    }

    private void b(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        float f6;
        boolean z2;
        float f7;
        boolean z3;
        float f8;
        boolean z4;
        if (j()) {
            canvas.save();
            RectF c = c();
            int a2 = a(c.left);
            int a3 = a(c.top);
            int a4 = a(c.right);
            int a5 = a(c.bottom);
            if (a3 > 0 || a5 > 0 || a2 > 0 || a4 > 0) {
                int d = d(8);
                int d2 = d(0);
                boolean z5 = d2 == d(2) && d2 == d(1) && d2 == d(3);
                int i = z5 ? d2 : d;
                boolean z6 = a3 == a2 && a5 == a2 && a4 == a2;
                if (z6 && z5 && l() && a2 > 0) {
                    float f9 = a2;
                    a(canvas, 1, i, f9, f9);
                } else {
                    int d3 = d(0);
                    int d4 = d(1);
                    int d5 = d(2);
                    int d6 = d(3);
                    RectF rectF = this.h.a;
                    float f10 = rectF.left;
                    float f11 = rectF.right;
                    float f12 = rectF.top;
                    float f13 = rectF.bottom;
                    if (a3 <= 0 || Color.alpha(d4) == 0) {
                        f = f13;
                        f2 = f12;
                        f3 = f11;
                        f4 = f10;
                    } else {
                        float f14 = this.l.x;
                        float f15 = this.l.y;
                        float f16 = this.m.x;
                        float f17 = this.m.y;
                        float f18 = c.top;
                        if (z6) {
                            f8 = f18;
                            z4 = false;
                        } else {
                            float max = Math.max(f18, Math.max(c.left, c.right));
                            f8 = max;
                            z4 = max - Math.min(c.left, c.right) >= 2.0f;
                        }
                        canvas.save();
                        f = f13;
                        f2 = f12;
                        f3 = f11;
                        f4 = f10;
                        a(canvas, f10, f12, f14, f15, f16, f17, f3, f2, z4);
                        a(canvas, 1, d4, c.top, f8);
                        canvas.restore();
                    }
                    if (a4 > 0 && Color.alpha(d5) != 0) {
                        float f19 = this.m.x;
                        float f20 = this.m.y;
                        float f21 = this.n.x;
                        float f22 = this.n.y;
                        float f23 = c.right;
                        if (z6) {
                            f7 = f23;
                            z3 = false;
                        } else {
                            float max2 = Math.max(f23, Math.max(c.top, c.bottom));
                            z3 = max2 - Math.min(c.top, c.bottom) >= 2.0f;
                            f7 = max2;
                        }
                        canvas.save();
                        a(canvas, f3, f2, f19, f20, f21, f22, f3, f, z3);
                        a(canvas, 2, d5, c.right, f7);
                        canvas.restore();
                    }
                    if (a5 > 0 && Color.alpha(d6) != 0) {
                        float f24 = this.o.x;
                        float f25 = this.o.y;
                        float f26 = this.n.x;
                        float f27 = this.n.y;
                        float f28 = c.bottom;
                        if (z6) {
                            f6 = f28;
                            z2 = false;
                        } else {
                            float max3 = Math.max(f28, Math.max(c.left, c.right));
                            z2 = max3 - Math.min(c.left, c.right) >= 2.0f;
                            f6 = max3;
                        }
                        canvas.save();
                        a(canvas, f4, f, f24, f25, f26, f27, f3, f, z2);
                        a(canvas, 3, d6, c.bottom, f6);
                        canvas.restore();
                    }
                    if (a2 > 0 && Color.alpha(d3) != 0) {
                        float f29 = this.l.x;
                        float f30 = this.l.y;
                        float f31 = this.o.x;
                        float f32 = this.o.y;
                        float f33 = c.left;
                        if (z6) {
                            f5 = f33;
                            z = false;
                        } else {
                            float max4 = Math.max(f33, Math.max(c.top, c.bottom));
                            z = max4 - Math.min(c.top, c.bottom) >= 2.0f;
                            f5 = max4;
                        }
                        canvas.save();
                        a(canvas, f4, f2, f29, f30, f31, f32, f4, f, z);
                        a(canvas, 0, d3, c.left, f5);
                        canvas.restore();
                    }
                }
            }
            canvas.restore();
        }
    }

    private boolean j() {
        if (this.x == null) {
            return false;
        }
        if (!this.s) {
            return true;
        }
        Rect bounds = getBounds();
        if (bounds.width() == 0 || bounds.height() == 0) {
            return false;
        }
        this.s = false;
        RectF c = c();
        i();
        b bVar = this.x;
        float[] c2 = bVar != null ? bVar.c() : null;
        if (this.g == null) {
            this.g = new a();
        }
        this.g.a(bounds, c2, c, 1.0f);
        if (this.h == null) {
            this.h = new a();
        }
        this.h.a(bounds, c2, c, 0.0f);
        b bVar2 = this.x;
        if (bVar2 != null && bVar2.d()) {
            a(a.EnumC0161a.CENTER, bounds, c2, c);
            if (this.e != null) {
                boolean z = false;
                boolean z2 = false;
                for (int i = 0; i <= 8; i++) {
                    c cVar = this.e[i];
                    if (cVar != null) {
                        if (cVar == c.DOUBLE) {
                            z = true;
                        } else if (cVar == c.GROOVE || cVar == c.RIDGE) {
                            z2 = true;
                        }
                    }
                }
                if (z) {
                    a(a.EnumC0161a.INNER3, bounds, c2, c);
                    a(a.EnumC0161a.OUTER3, bounds, c2, c);
                }
                if (z2) {
                    a(a.EnumC0161a.INNER2, bounds, c2, c);
                    a(a.EnumC0161a.OUTER2, bounds, c2, c);
                }
            }
        }
        Path path = this.j;
        if (path == null) {
            this.j = new Path();
        } else {
            path.reset();
        }
        this.j.addRoundRect(new RectF(bounds), a.a(c2, c, -0.5f), Path.Direction.CW);
        k();
        return true;
    }

    private void k() {
        RectF rectF = this.g.a;
        RectF rectF2 = this.h.a;
        float[] fArr = this.g.b;
        if (this.l == null) {
            this.l = new PointF();
        }
        this.l.x = this.g.a.left;
        this.l.y = this.g.a.top;
        a(rectF.left, rectF.top, rectF.left + (fArr[0] * 2.0f), rectF.top + (fArr[1] * 2.0f), rectF2.left, rectF2.top, rectF.left, rectF.top, this.l);
        if (this.o == null) {
            this.o = new PointF();
        }
        this.o.x = rectF.left;
        this.o.y = rectF.bottom;
        a(rectF.left, rectF.bottom - (fArr[6] * 2.0f), rectF.left + (fArr[7] * 2.0f), rectF.bottom, rectF2.left, rectF2.bottom, rectF.left, rectF.bottom, this.o);
        if (this.m == null) {
            this.m = new PointF();
        }
        this.m.x = rectF.right;
        this.m.y = rectF.top;
        a(rectF.right - (fArr[2] * 2.0f), rectF.top, rectF.right, rectF.top + (fArr[3] * 2.0f), rectF2.right, rectF2.top, rectF.right, rectF.top, this.m);
        if (this.n == null) {
            this.n = new PointF();
        }
        this.n.x = rectF.right;
        this.n.y = rectF.bottom;
        a(rectF.right - (fArr[4] * 2.0f), rectF.bottom - (fArr[5] * 2.0f), rectF.right, rectF.bottom, rectF2.right, rectF2.bottom, rectF.right, rectF.bottom, this.n);
    }

    private static void a(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, PointF pointF) {
        double d9 = (d + d3) / 2.0d;
        double d10 = (d2 + d4) / 2.0d;
        double d11 = d5 - d9;
        double d12 = d6 - d10;
        double abs = Math.abs(d3 - d) / 2.0d;
        double abs2 = Math.abs(d4 - d2) / 2.0d;
        double d13 = ((d8 - d10) - d12) / ((d7 - d9) - d11);
        double d14 = d12 - (d11 * d13);
        double d15 = abs2 * abs2;
        double d16 = abs * abs;
        double d17 = d15 + (d16 * d13 * d13);
        double d18 = abs * 2.0d * abs * d14 * d13;
        double d19 = (-(d16 * ((d14 * d14) - d15))) / d17;
        double d20 = d17 * 2.0d;
        double sqrt = ((-d18) / d20) - Math.sqrt(d19 + Math.pow(d18 / d20, 2.0d));
        double d21 = (d13 * sqrt) + d14;
        double d22 = sqrt + d9;
        double d23 = d21 + d10;
        if (Double.isNaN(d22) || Double.isNaN(d23)) {
            return;
        }
        pointF.x = (float) d22;
        pointF.y = (float) d23;
    }

    private boolean l() {
        c[] cVarArr = this.e;
        if (cVarArr == null) {
            return true;
        }
        c cVar = cVarArr[8];
        c cVar2 = cVarArr[0] != null ? cVarArr[0] : cVar;
        if ((cVarArr[2] != null ? cVarArr[2] : cVar) != cVar2) {
            return false;
        }
        if ((cVarArr[1] != null ? cVarArr[1] : cVar) != cVar2) {
            return false;
        }
        if (cVarArr[3] != null) {
            cVar = cVarArr[3];
        }
        if (cVar != cVar2) {
            return false;
        }
        return cVar2 == null || cVar2.a();
    }

    private c c(int i) {
        c[] cVarArr = this.e;
        c cVar = cVarArr == null ? null : cVarArr[i] != null ? cVarArr[i] : cVarArr[8];
        if (cVar != null) {
            return cVar;
        }
        if (this.y.s().c()) {
            return c.NONE;
        }
        return c.SOLID;
    }

    private void a(Canvas canvas, int i, float f, int i2, int i3, boolean z) {
        this.t.setPathEffect(null);
        this.t.setStyle(Paint.Style.STROKE);
        this.t.setStrokeWidth(f);
        boolean z2 = true;
        if (i != 1 && i != 0) {
            z2 = false;
        }
        this.t.setColor(e.a(z2 ? i3 : i2, this.v));
        a a2 = a(z ? a.EnumC0161a.OUTER3 : a.EnumC0161a.OUTER2);
        if (a2 != null) {
            a2.a(canvas, this.t);
        }
        Paint paint = this.t;
        if (!z2) {
            i2 = i3;
        }
        paint.setColor(e.a(i2, this.v));
        a a3 = a(z ? a.EnumC0161a.INNER3 : a.EnumC0161a.INNER2);
        if (a3 != null) {
            a3.a(canvas, this.t);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0032. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(android.graphics.Canvas r8, int r9, int r10, float r11, float r12) {
        /*
            r7 = this;
            com.lynx.tasm.behavior.ui.utils.c[] r1 = r7.e
            r3 = 0
            if (r1 != 0) goto L7
            r1 = r3
            goto L12
        L7:
            r4 = r1[r9]
            if (r4 == 0) goto Le
            r1 = r1[r9]
            goto L12
        Le:
            r4 = 8
            r1 = r1[r4]
        L12:
            if (r1 != 0) goto L25
            com.lynx.tasm.behavior.j r1 = r7.y
            com.lynx.tasm.h r1 = r1.s()
            boolean r1 = r1.c()
            if (r1 == 0) goto L23
            com.lynx.tasm.behavior.ui.utils.c r1 = com.lynx.tasm.behavior.ui.utils.c.NONE
            goto L25
        L23:
            com.lynx.tasm.behavior.ui.utils.c r1 = com.lynx.tasm.behavior.ui.utils.c.SOLID
        L25:
            r7.f = r3
            int[] r4 = com.lynx.tasm.behavior.ui.utils.BackgroundDrawable.AnonymousClass1.b
            int r5 = r1.ordinal()
            r4 = r4[r5]
            r5 = 1073741824(0x40000000, float:2.0)
            r6 = 1
            switch(r4) {
                case 1: goto L7d;
                case 2: goto L7d;
                case 3: goto L76;
                case 4: goto L76;
                case 5: goto L35;
                case 6: goto L6d;
                case 7: goto L62;
                case 8: goto L54;
                case 9: goto L45;
                case 10: goto L36;
                default: goto L35;
            }
        L35:
            goto L7e
        L36:
            float r3 = r11 / r5
            int r4 = b(r10)
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r5 = r10
            r0.a(r1, r2, r3, r4, r5, r6)
            return
        L45:
            float r3 = r11 / r5
            int r5 = b(r10)
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r10
            r0.a(r1, r2, r3, r4, r5, r6)
            return
        L54:
            r1 = 1077936128(0x40400000, float:3.0)
            float r3 = r11 / r1
            r6 = 1
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r10
            r5 = r10
            r0.a(r1, r2, r3, r4, r5, r6)
            return
        L62:
            r0 = 3
            if (r9 == r0) goto L68
            r0 = 2
            if (r9 != r0) goto L7e
        L68:
            int r0 = b(r10)
            goto L7f
        L6d:
            if (r9 == r6) goto L71
            if (r9 != 0) goto L7e
        L71:
            int r0 = b(r10)
            goto L7f
        L76:
            android.graphics.PathEffect r0 = r1.a(r11)
            r7.f = r0
            goto L7e
        L7d:
            return
        L7e:
            r0 = r10
        L7f:
            android.graphics.Paint r1 = r7.t
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            r1.setStyle(r2)
            android.graphics.Paint r1 = r7.t
            int r2 = r7.v
            int r0 = com.lynx.tasm.behavior.ui.utils.e.a(r0, r2)
            r1.setColor(r0)
            android.graphics.Paint r0 = r7.t
            r0.setStrokeWidth(r12)
            android.graphics.Paint r0 = r7.t
            android.graphics.PathEffect r1 = r7.f
            r0.setPathEffect(r1)
            android.graphics.Paint r0 = r7.t
            r0.setAntiAlias(r6)
            com.lynx.tasm.behavior.ui.utils.BackgroundDrawable$a$a r0 = com.lynx.tasm.behavior.ui.utils.BackgroundDrawable.a.EnumC0161a.CENTER
            com.lynx.tasm.behavior.ui.utils.BackgroundDrawable$a r0 = r7.a(r0)
            if (r0 == 0) goto Laf
            android.graphics.Paint r1 = r7.t
            r0.a(r8, r1)
        Laf:
            android.graphics.Paint r0 = r7.t
            r0.setPathEffect(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.utils.BackgroundDrawable.a(android.graphics.Canvas, int, int, float, float):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.lynx.tasm.behavior.ui.utils.BackgroundDrawable$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[c.values().length];
            b = iArr;
            try {
                iArr[c.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[c.HIDDEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[c.DASHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[c.DOTTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[c.SOLID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[c.INSET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[c.OUTSET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[c.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[c.GROOVE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[c.RIDGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr2 = new int[a.EnumC0161a.values().length];
            a = iArr2;
            try {
                iArr2[a.EnumC0161a.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[a.EnumC0161a.INNER2.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[a.EnumC0161a.OUTER2.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[a.EnumC0161a.INNER3.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[a.EnumC0161a.OUTER3.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    private int a(float f) {
        if (f <= 0.1f || f >= 1.0f) {
            return Math.round(f);
        }
        return 1;
    }

    private boolean m() {
        return (((Color.alpha(d(0)) & Color.alpha(d(1))) & Color.alpha(d(2))) & Color.alpha(d(3))) != 255;
    }

    private boolean a(c cVar) {
        return cVar == c.DASHED || cVar == c.DOTTED || cVar == c.HIDDEN;
    }

    private boolean n() {
        return a(a(0)) || a(a(1)) || a(a(2)) || a(a(3));
    }

    private boolean o() {
        return m() || n();
    }

    private void c(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        RectF c = c();
        int a2 = a(c.left);
        int a3 = a(c.top);
        int a4 = a(c.right);
        int a5 = a(c.bottom);
        if (a2 > 0 || a4 > 0 || a3 > 0 || a5 > 0) {
            Rect bounds = getBounds();
            int d = d(0);
            int d2 = d(1);
            int d3 = d(2);
            int d4 = d(3);
            int i18 = bounds.left;
            int i19 = bounds.top;
            this.t.setAntiAlias(false);
            this.t.setStyle(Paint.Style.STROKE);
            int a6 = a(a2, a3, a4, a5, d, d2, d3, d4);
            if (a6 != 0 && l()) {
                if (Color.alpha(a6) != 0) {
                    int i20 = bounds.right;
                    int i21 = bounds.bottom;
                    c c2 = c(0);
                    if (a3 > 0) {
                        float f = a3;
                        float f2 = i19 + (f * 0.5f);
                        i17 = a3;
                        i15 = i18;
                        i16 = a2;
                        c2.a(canvas, this.t, 1, c.top, a6, i15, f2, i20 - (a4 > 0 ? a4 : 0), f2, i20 - i15, f);
                    } else {
                        i15 = i18;
                        i16 = a2;
                        i17 = a3;
                    }
                    if (a4 > 0) {
                        float f3 = a4;
                        float f4 = i20 - (f3 * 0.5f);
                        c2.a(canvas, this.t, 2, c.right, a6, f4, i19, f4, i21 - (a5 > 0 ? a5 : 0), i21 - i19, f3);
                    }
                    if (a5 > 0) {
                        float f5 = a5;
                        float f6 = i21 - (f5 * 0.5f);
                        c2.a(canvas, this.t, 3, c.bottom, a6, i20, f6, (i16 > 0 ? i16 : 0) + i15, f6, i20 - i15, f5);
                    }
                    if (i16 > 0) {
                        float f7 = i16;
                        float f8 = i15 + (0.5f * f7);
                        c2.a(canvas, this.t, 0, c.left, a6, f8, i21, f8, i19 + (i17 > 0 ? i17 : 0), i21 - i19, f7);
                    }
                }
            } else {
                int width = bounds.width();
                int height = bounds.height();
                if (a3 <= 0 || Color.alpha(d2) == 0) {
                    i = i18;
                    i2 = i19;
                    i3 = height;
                    i4 = a5;
                    i5 = a2;
                    i6 = a3;
                } else {
                    float f9 = i18;
                    float f10 = i19;
                    float f11 = i18 + a2;
                    float f12 = i19 + a3;
                    float f13 = i18 + width;
                    float f14 = a3;
                    float f15 = f10 + (f14 * 0.5f);
                    canvas.save();
                    i = i18;
                    i6 = a3;
                    i2 = i19;
                    i3 = height;
                    i5 = a2;
                    i4 = a5;
                    a(canvas, f9, f10, f11, f12, r1 - a4, f12, f13, f10, false);
                    c(1).a(canvas, this.t, 1, c.top, d2, f9, f15, f13, f15, width, f14);
                    canvas.restore();
                }
                if (a4 <= 0 || Color.alpha(d3) == 0) {
                    i7 = width;
                    i8 = a4;
                    i9 = i3;
                    i10 = i;
                    i11 = i2;
                    i12 = i4;
                } else {
                    int i22 = i;
                    int i23 = i22 + width;
                    float f16 = i23;
                    int i24 = i2;
                    float f17 = i24;
                    float f18 = i24 + i3;
                    float f19 = i23 - a4;
                    float f20 = a4;
                    float f21 = f16 - (f20 * 0.5f);
                    canvas.save();
                    i12 = i4;
                    i8 = a4;
                    i11 = i24;
                    i7 = width;
                    i10 = i22;
                    a(canvas, f16, f17, f16, f18, f19, r0 - r5, f19, i24 + i6, false);
                    i9 = i3;
                    c(2).a(canvas, this.t, 2, c.right, d3, f21, f17, f21, f18, i9, f20);
                    canvas.restore();
                }
                if (i12 <= 0 || Color.alpha(d4) == 0) {
                    i13 = i12;
                    i14 = i9;
                } else {
                    float f22 = i10;
                    int i25 = i11 + i9;
                    float f23 = i25;
                    float f24 = i10 + i7;
                    float f25 = i25 - i12;
                    float f26 = i12;
                    float f27 = f23 - (f26 * 0.5f);
                    canvas.save();
                    i13 = i12;
                    i14 = i9;
                    a(canvas, f22, f23, f24, f23, r0 - i8, f25, i10 + i5, f25, false);
                    c(3).a(canvas, this.t, 3, c.bottom, d4, f24, f27, f22, f27, i7, f26);
                    canvas.restore();
                }
                if (i5 > 0 && Color.alpha(d) != 0) {
                    float f28 = i10;
                    float f29 = i11;
                    float f30 = i10 + i5;
                    float f31 = i11 + i14;
                    float f32 = i5;
                    float f33 = f28 + (0.5f * f32);
                    canvas.save();
                    a(canvas, f28, f29, f30, i11 + i6, f30, r4 - i13, f28, f31, false);
                    c(0).a(canvas, this.t, 0, c.left, d, f33, f31, f33, f29, i14, f32);
                    canvas.restore();
                }
            }
        }
        this.t.setAntiAlias(true);
    }

    private void a(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z) {
        if (z) {
            a aVar = this.h;
            if (aVar != null) {
                canvas.clipPath(aVar.c, Region.Op.INTERSECT);
            }
            a aVar2 = this.g;
            if (aVar2 != null) {
                canvas.clipPath(aVar2.c, Region.Op.DIFFERENCE);
            }
        }
        if (this.k == null) {
            this.k = new Path();
        }
        this.k.reset();
        this.k.moveTo(f, f2);
        this.k.lineTo(f3, f4);
        this.k.lineTo(f5, f6);
        this.k.lineTo(f7, f8);
        this.k.lineTo(f, f2);
        canvas.clipPath(this.k);
    }

    private int d(int i) {
        g gVar = this.c;
        float a2 = gVar != null ? gVar.a(i) : 0.0f;
        g gVar2 = this.d;
        return a(gVar2 != null ? gVar2.a(i) : 255.0f, a2);
    }

    public RectF c() {
        float a2 = this.a.a(1);
        float a3 = this.a.a(3);
        float a4 = this.a.a(0);
        float a5 = this.a.a(2);
        Rect bounds = getBounds();
        float f = a4 + a5;
        if (f > bounds.width() && bounds.width() >= 1) {
            float width = bounds.width() / f;
            a4 *= width;
            a5 *= width;
        }
        float f2 = a2 + a3;
        if (f2 > bounds.height() && bounds.height() >= 1) {
            float height = bounds.height() / f2;
            a2 *= height;
            a3 *= height;
        }
        return new RectF(a4, a2, a5, a3);
    }

    public void d() {
        this.w.c();
    }

    public void e() {
        this.w.d();
    }

    public Path f() {
        a aVar;
        if (this.x == null || !j() || (aVar = this.g) == null) {
            return null;
        }
        return aVar.c;
    }

    public void a(boolean z) {
        this.w.a(z);
        invalidateSelf();
    }

    public void a(UIShadowProxy.a aVar) {
        this.B = aVar;
    }

    public UIShadowProxy.a g() {
        return this.B;
    }
}
