package glide.y_.a.a;

import android.graphics.RectF;
import com.theartofdev.edmodo.cropper.CropImageOptions;
import com.theartofdev.edmodo.cropper.CropImageView;
import com.theartofdev.edmodo.cropper.CropWindowMoveHandler;

/* compiled from: CropWindowHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class e {
    public float c;
    public float d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f428f;
    public float g;
    public float h;
    public float i;
    public float j;
    public final RectF a = new RectF();
    public final RectF b = new RectF();
    public float k = 1.0f;
    public float l = 1.0f;

    public static boolean l(float f2, float f3, float f4, float f5, float f6, float f7) {
        return f2 > f4 && f2 < f6 && f3 > f5 && f3 < f7;
    }

    public static boolean m(float f2, float f3, float f4, float f5, float f6) {
        return Math.abs(f2 - f4) <= f6 && Math.abs(f3 - f5) <= f6;
    }

    public static boolean n(float f2, float f3, float f4, float f5, float f6, float f7) {
        return f2 > f4 && f2 < f5 && Math.abs(f3 - f6) <= f7;
    }

    public static boolean o(float f2, float f3, float f4, float f5, float f6, float f7) {
        return Math.abs(f2 - f4) <= f7 && f3 > f5 && f3 < f6;
    }

    public final boolean a() {
        return !u();
    }

    public float b() {
        return Math.min(this.f428f, this.j / this.l);
    }

    public float c() {
        return Math.min(this.e, this.i / this.k);
    }

    public float d() {
        return Math.max(this.d, this.h / this.l);
    }

    public float e() {
        return Math.max(this.c, this.g / this.k);
    }

    public CropWindowMoveHandler f(float f2, float f3, float f4, CropImageView.CropShape cropShape) {
        CropWindowMoveHandler.Type i;
        if (cropShape == CropImageView.CropShape.OVAL) {
            i = g(f2, f3);
        } else {
            i = i(f2, f3, f4);
        }
        if (i != null) {
            return new CropWindowMoveHandler(i, this, f2, f3);
        }
        return null;
    }

    public final CropWindowMoveHandler.Type g(float f2, float f3) {
        float width = this.a.width() / 6.0f;
        RectF rectF = this.a;
        float f4 = rectF.left;
        float f5 = f4 + width;
        float f6 = f4 + (width * 5.0f);
        float height = rectF.height() / 6.0f;
        float f7 = this.a.top;
        float f8 = f7 + height;
        float f9 = f7 + (height * 5.0f);
        if (f2 < f5) {
            if (f3 < f8) {
                return CropWindowMoveHandler.Type.TOP_LEFT;
            }
            if (f3 < f9) {
                return CropWindowMoveHandler.Type.LEFT;
            }
            return CropWindowMoveHandler.Type.BOTTOM_LEFT;
        }
        if (f2 < f6) {
            if (f3 < f8) {
                return CropWindowMoveHandler.Type.TOP;
            }
            if (f3 < f9) {
                return CropWindowMoveHandler.Type.CENTER;
            }
            return CropWindowMoveHandler.Type.BOTTOM;
        }
        if (f3 < f8) {
            return CropWindowMoveHandler.Type.TOP_RIGHT;
        }
        if (f3 < f9) {
            return CropWindowMoveHandler.Type.RIGHT;
        }
        return CropWindowMoveHandler.Type.BOTTOM_RIGHT;
    }

    public RectF h() {
        this.b.set(this.a);
        return this.b;
    }

    public final CropWindowMoveHandler.Type i(float f2, float f3, float f4) {
        RectF rectF = this.a;
        if (m(f2, f3, rectF.left, rectF.top, f4)) {
            return CropWindowMoveHandler.Type.TOP_LEFT;
        }
        RectF rectF2 = this.a;
        if (m(f2, f3, rectF2.right, rectF2.top, f4)) {
            return CropWindowMoveHandler.Type.TOP_RIGHT;
        }
        RectF rectF3 = this.a;
        if (m(f2, f3, rectF3.left, rectF3.bottom, f4)) {
            return CropWindowMoveHandler.Type.BOTTOM_LEFT;
        }
        RectF rectF4 = this.a;
        if (m(f2, f3, rectF4.right, rectF4.bottom, f4)) {
            return CropWindowMoveHandler.Type.BOTTOM_RIGHT;
        }
        RectF rectF5 = this.a;
        if (l(f2, f3, rectF5.left, rectF5.top, rectF5.right, rectF5.bottom) && a()) {
            return CropWindowMoveHandler.Type.CENTER;
        }
        RectF rectF6 = this.a;
        if (n(f2, f3, rectF6.left, rectF6.right, rectF6.top, f4)) {
            return CropWindowMoveHandler.Type.TOP;
        }
        RectF rectF7 = this.a;
        if (n(f2, f3, rectF7.left, rectF7.right, rectF7.bottom, f4)) {
            return CropWindowMoveHandler.Type.BOTTOM;
        }
        RectF rectF8 = this.a;
        if (o(f2, f3, rectF8.left, rectF8.top, rectF8.bottom, f4)) {
            return CropWindowMoveHandler.Type.LEFT;
        }
        RectF rectF9 = this.a;
        if (o(f2, f3, rectF9.right, rectF9.top, rectF9.bottom, f4)) {
            return CropWindowMoveHandler.Type.RIGHT;
        }
        RectF rectF10 = this.a;
        if (!l(f2, f3, rectF10.left, rectF10.top, rectF10.right, rectF10.bottom) || a()) {
            return null;
        }
        return CropWindowMoveHandler.Type.CENTER;
    }

    public float j() {
        return this.l;
    }

    public float k() {
        return this.k;
    }

    public void p(float f2, float f3, float f4, float f5) {
        this.e = f2;
        this.f428f = f3;
        this.k = f4;
        this.l = f5;
    }

    public void q(CropImageOptions cropImageOptions) {
        this.c = cropImageOptions.x;
        this.d = cropImageOptions.y;
        this.g = cropImageOptions.z;
        this.h = cropImageOptions.A;
        this.i = cropImageOptions.B;
        this.j = cropImageOptions.C;
    }

    public void r(int i, int i2) {
        this.i = i;
        this.j = i2;
    }

    public void s(int i, int i2) {
        this.g = i;
        this.h = i2;
    }

    public void t(RectF rectF) {
        this.a.set(rectF);
    }

    public boolean u() {
        return this.a.width() >= 100.0f && this.a.height() >= 100.0f;
    }
}
