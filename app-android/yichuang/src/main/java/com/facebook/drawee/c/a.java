package com.facebook.drawee.c;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.exception.BytePatchException;
import com.facebook.drawee.c.a.b;
import com.facebook.drawee.d.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: DebugControllerOverlayDrawable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends Drawable implements b {
    private String a;
    private String b;
    private int c;
    private int d;
    private int e;
    private String f;
    private q.b g;
    private int h;
    private int i;
    private int j = 80;
    private final Paint k = new Paint(1);
    private final Matrix l = new Matrix();
    private final Rect m = new Rect();
    private final RectF n = new RectF();
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private long t;
    private String u;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public a() {
        a();
    }

    public void a() {
        this.c = -1;
        this.d = -1;
        this.e = -1;
        this.h = -1;
        this.i = -1;
        this.f = null;
        a((String) null);
        this.t = -1L;
        this.u = null;
        invalidateSelf();
    }

    public void a(@Nullable String str) {
        if (str == null) {
            str = "none";
        }
        this.a = str;
        invalidateSelf();
    }

    public void a(int i, int i2) {
        this.c = i;
        this.d = i2;
        invalidateSelf();
    }

    public void b(String str) {
        this.u = str;
        invalidateSelf();
    }

    public void a(int i) {
        this.e = i;
    }

    public void a(q.b bVar) {
        this.g = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        a(rect, 9, 8);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        this.k.setStyle(Paint.Style.STROKE);
        this.k.setStrokeWidth(2.0f);
        this.k.setColor(-26624);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.k);
        this.k.setStyle(Paint.Style.FILL);
        this.k.setColor(a(this.c, this.d, this.g));
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.k);
        this.k.setStyle(Paint.Style.FILL);
        this.k.setStrokeWidth(0.0f);
        this.k.setColor(-1);
        this.r = this.o;
        this.s = this.p;
        String str = this.b;
        if (str != null) {
            a(canvas, "IDs: %s, %s", this.a, str);
        } else {
            a(canvas, "ID: %s", this.a);
        }
        a(canvas, "D: %dx%d", Integer.valueOf(bounds.width()), Integer.valueOf(bounds.height()));
        a(canvas, "I: %dx%d", Integer.valueOf(this.c), Integer.valueOf(this.d));
        a(canvas, "I: %d KiB", Integer.valueOf(this.e / BytePatchException.ErrorCode.modifySameFile));
        String str2 = this.f;
        if (str2 != null) {
            a(canvas, "i format: %s", str2);
        }
        int i = this.h;
        if (i > 0) {
            a(canvas, "anim: f %d, l %d", Integer.valueOf(i), Integer.valueOf(this.i));
        }
        q.b bVar = this.g;
        if (bVar != null) {
            a(canvas, "scale: %s", bVar);
        }
        long j = this.t;
        if (j >= 0) {
            a(canvas, "t: %d ms", Long.valueOf(j));
        }
        String str3 = this.u;
        if (str3 != null) {
            a(canvas, "origin: %s", str3);
        }
    }

    private void a(Rect rect, int i, int i2) {
        int min = Math.min(40, Math.max(10, Math.min(rect.width() / i2, rect.height() / i)));
        this.k.setTextSize(min);
        int i3 = min + 8;
        this.q = i3;
        if (this.j == 80) {
            this.q = i3 * (-1);
        }
        this.o = rect.left + 10;
        this.p = this.j == 80 ? rect.bottom - 10 : rect.top + 10 + 10;
    }

    private void a(Canvas canvas, String str, @Nullable Object... objArr) {
        if (objArr == null) {
            canvas.drawText(str, this.r, this.s, this.k);
        } else {
            canvas.drawText(String.format(str, objArr), this.r, this.s, this.k);
        }
        this.s += this.q;
    }

    int a(int i, int i2, @Nullable q.b bVar) {
        q.b bVar2 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int width = getBounds().width();
        int height = getBounds().height();
        if (width > 0 && height > 0 && i > 0 && i2 > 0) {
            if (bVar2 != null) {
                Rect rect = this.m;
                rect.top = 0;
                rect.left = 0;
                this.m.right = width;
                this.m.bottom = height;
                this.l.reset();
                bVar2.a(this.l, this.m, i, i2, 0.0f, 0.0f);
                RectF rectF = this.n;
                rectF.top = 0.0f;
                rectF.left = 0.0f;
                this.n.right = i;
                this.n.bottom = i2;
                this.l.mapRect(this.n);
                int width2 = (int) this.n.width();
                int height2 = (int) this.n.height();
                width = Math.min(width, width2);
                height = Math.min(height, height2);
            }
            float f = width;
            float f2 = f * 0.1f;
            float f3 = f * 0.5f;
            float f4 = height;
            float f5 = 0.1f * f4;
            float f6 = f4 * 0.5f;
            int abs = Math.abs(i - width);
            int abs2 = Math.abs(i2 - height);
            float f7 = abs;
            if (f7 < f2 && abs2 < f5) {
                return 1716301648;
            }
            if (f7 < f3 && abs2 < f6) {
                return 1728026624;
            }
        }
        return 1727284022;
    }

    @Override // com.facebook.drawee.c.a.b
    public void a(long j) {
        this.t = j;
        invalidateSelf();
    }
}
