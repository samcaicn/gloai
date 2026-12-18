package glide.q_.b.g;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.lansosdk.svga.SVGAVideoEntity;
import l.m.b.f;

/* compiled from: SVGADrawable.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class c extends Drawable {
    public boolean a;
    public int b;
    public ImageView.ScaleType c;
    public final b d;
    public final SVGAVideoEntity e;

    /* renamed from: f, reason: collision with root package name */
    public final glide.q_.b.h.b f346f;

    public c(SVGAVideoEntity sVGAVideoEntity, glide.q_.b.h.b bVar) {
        glide.f(sVGAVideoEntity, "videoItem");
        glide.f(bVar, "dynamicItem");
        this.e = sVGAVideoEntity;
        this.f346f = bVar;
        this.a = true;
        this.c = ImageView.ScaleType.MATRIX;
        this.d = new b(sVGAVideoEntity, bVar);
    }

    public final SVGAVideoEntity a() {
        return this.e;
    }

    public final void b(boolean z) {
        if (this.a == z) {
            return;
        }
        this.a = z;
        invalidateSelf();
    }

    public final void c(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        glide.f(canvas, "canvas");
        if (this.a) {
            return;
        }
        this.d.a(canvas, this.b, this.c);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
