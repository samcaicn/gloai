package com.theartofdev.edmodo.cropper;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.exifinterface.media.ExifInterface;
import com.theartofdev.edmodo.cropper.CropOverlayView;
import glide.y_.a.a.a;
import glide.y_.a.a.b;
import glide.y_.a.a.c;
import java.lang.ref.WeakReference;
import java.util.UUID;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CropImageView extends FrameLayout {
    public h A;
    public d B;
    public Uri C;
    public int D;
    public float E;
    public float F;
    public float G;
    public RectF H;
    public int I;
    public boolean J;
    public Uri K;
    public WeakReference<glide.y_.a.a.b> L;
    public WeakReference<glide.y_.a.a.a> M;
    public c a;
    public final ImageView b;
    public final CropOverlayView c;
    public final Matrix d;
    public final Matrix e;

    /* renamed from: f, reason: collision with root package name */
    public final ProgressBar f317f;
    public final float[] g;
    public final float[] h;
    public glide.y_.a.a.d i;
    public Bitmap j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public ScaleType r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public f x;
    public e y;
    public g z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public enum CropShape {
        RECTANGLE,
        OVAL
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public enum Guidelines {
        OFF,
        ON_TOUCH,
        ON
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public enum RequestSizeOptions {
        NONE,
        SAMPLING,
        RESIZE_INSIDE,
        RESIZE_FIT,
        RESIZE_EXACT
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public enum ScaleType {
        FIT_CENTER,
        CENTER,
        CENTER_CROP,
        CENTER_INSIDE
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements CropOverlayView.b {
        public a() {
        }

        @Override // com.theartofdev.edmodo.cropper.CropOverlayView.b
        public void a(boolean z) {
            if (CropImageView.this.a != null) {
                CropImageView.this.a.a(z);
            }
            CropImageView.this.m(z, true);
            f fVar = CropImageView.this.x;
            if (fVar != null && !z) {
                fVar.a(CropImageView.this.getCropRect());
            }
            e eVar = CropImageView.this.y;
            if (eVar == null || !z) {
                return;
            }
            eVar.a(CropImageView.this.getCropRect());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public final Uri a;
        public final Uri b;
        public final Exception c;
        public final float[] d;
        public final Rect e;

        /* renamed from: f, reason: collision with root package name */
        public final Rect f318f;
        public final int g;
        public final int h;

        public b(Bitmap bitmap, Uri uri, Bitmap bitmap2, Uri uri2, Exception exc, float[] fArr, Rect rect, Rect rect2, int i, int i2) {
            this.a = uri;
            this.b = uri2;
            this.c = exc;
            this.d = fArr;
            this.e = rect;
            this.f318f = rect2;
            this.g = i;
            this.h = i2;
        }

        public float[] a() {
            return this.d;
        }

        public Rect b() {
            return this.e;
        }

        public Exception c() {
            return this.c;
        }

        public Uri d() {
            return this.a;
        }

        public int e() {
            return this.g;
        }

        public int f() {
            return this.h;
        }

        public Uri g() {
            return this.b;
        }

        public Rect h() {
            return this.f318f;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a(boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface d {
        void f(CropImageView cropImageView, b bVar);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface e {
        void a(Rect rect);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface f {
        void a(Rect rect);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface g {
        void a();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface h {
        void d(CropImageView cropImageView, Uri uri, Exception exc);
    }

    public CropImageView(Context context) {
        this(context, null);
    }

    public static int l(int i, int i2, int i3) {
        return i == 1073741824 ? i2 : i == Integer.MIN_VALUE ? Math.min(i3, i2) : i3;
    }

    public final void e(float f2, float f3, boolean z, boolean z2) {
        if (this.j != null) {
            if (f2 <= 0.0f || f3 <= 0.0f) {
                return;
            }
            this.d.invert(this.e);
            RectF cropWindowRect = this.c.getCropWindowRect();
            this.e.mapRect(cropWindowRect);
            this.d.reset();
            this.d.postTranslate((f2 - this.j.getWidth()) / 2.0f, (f3 - this.j.getHeight()) / 2.0f);
            n();
            int i = this.l;
            if (i > 0) {
                this.d.postRotate(i, glide.y_.a.a.c.q(this.g), glide.y_.a.a.c.r(this.g));
                n();
            }
            float min = Math.min(f2 / glide.y_.a.a.c.x(this.g), f3 / glide.y_.a.a.c.t(this.g));
            ScaleType scaleType = this.r;
            if (scaleType == ScaleType.FIT_CENTER || ((scaleType == ScaleType.CENTER_INSIDE && min < 1.0f) || (min > 1.0f && this.v))) {
                this.d.postScale(min, min, glide.y_.a.a.c.q(this.g), glide.y_.a.a.c.r(this.g));
                n();
            }
            float f4 = this.m ? -this.E : this.E;
            float f5 = this.n ? -this.E : this.E;
            this.d.postScale(f4, f5, glide.y_.a.a.c.q(this.g), glide.y_.a.a.c.r(this.g));
            n();
            this.d.mapRect(cropWindowRect);
            if (z) {
                this.F = f2 > glide.y_.a.a.c.x(this.g) ? 0.0f : Math.max(Math.min((f2 / 2.0f) - cropWindowRect.centerX(), -glide.y_.a.a.c.u(this.g)), getWidth() - glide.y_.a.a.c.v(this.g)) / f4;
                this.G = f3 <= glide.y_.a.a.c.t(this.g) ? Math.max(Math.min((f3 / 2.0f) - cropWindowRect.centerY(), -glide.y_.a.a.c.w(this.g)), getHeight() - glide.y_.a.a.c.p(this.g)) / f5 : 0.0f;
            } else {
                this.F = Math.min(Math.max(this.F * f4, -cropWindowRect.left), (-cropWindowRect.right) + f2) / f4;
                this.G = Math.min(Math.max(this.G * f5, -cropWindowRect.top), (-cropWindowRect.bottom) + f3) / f5;
            }
            this.d.postTranslate(this.F * f4, this.G * f5);
            cropWindowRect.offset(this.F * f4, this.G * f5);
            this.c.setCropWindowRect(cropWindowRect);
            n();
            this.c.invalidate();
            if (z2) {
                this.i.b(this.g, this.d);
                this.b.startAnimation(this.i);
            } else {
                this.b.setImageMatrix(this.d);
            }
            w(false);
        }
    }

    public void f() {
        g();
        this.c.setInitialCropWindowRect(null);
    }

    public final void g() {
        Bitmap bitmap = this.j;
        if (bitmap != null && (this.q > 0 || this.C != null)) {
            bitmap.recycle();
        }
        this.j = null;
        this.q = 0;
        this.C = null;
        this.D = 1;
        this.l = 0;
        this.E = 1.0f;
        this.F = 0.0f;
        this.G = 0.0f;
        this.d.reset();
        this.K = null;
        this.b.setImageBitmap(null);
        t();
    }

    public Pair<Integer, Integer> getAspectRatio() {
        return new Pair<>(Integer.valueOf(this.c.getAspectRatioX()), Integer.valueOf(this.c.getAspectRatioY()));
    }

    public float[] getCropPoints() {
        RectF cropWindowRect = this.c.getCropWindowRect();
        float[] fArr = new float[8];
        float f2 = cropWindowRect.left;
        fArr[0] = f2;
        float f3 = cropWindowRect.top;
        fArr[1] = f3;
        float f4 = cropWindowRect.right;
        fArr[2] = f4;
        fArr[3] = f3;
        fArr[4] = f4;
        float f5 = cropWindowRect.bottom;
        fArr[5] = f5;
        fArr[6] = f2;
        fArr[7] = f5;
        this.d.invert(this.e);
        this.e.mapPoints(fArr);
        for (int i = 0; i < 8; i++) {
            fArr[i] = fArr[i] * this.D;
        }
        return fArr;
    }

    public Rect getCropRect() {
        int i = this.D;
        Bitmap bitmap = this.j;
        if (bitmap == null) {
            return null;
        }
        return glide.y_.a.a.c.s(getCropPoints(), bitmap.getWidth() * i, i * bitmap.getHeight(), this.c.m(), this.c.getAspectRatioX(), this.c.getAspectRatioY());
    }

    public CropShape getCropShape() {
        return this.c.getCropShape();
    }

    public RectF getCropWindowRect() {
        CropOverlayView cropOverlayView = this.c;
        if (cropOverlayView == null) {
            return null;
        }
        return cropOverlayView.getCropWindowRect();
    }

    public Bitmap getCroppedImage() {
        return j(0, 0, RequestSizeOptions.NONE);
    }

    public void getCroppedImageAsync() {
        k(0, 0, RequestSizeOptions.NONE);
    }

    public Guidelines getGuidelines() {
        return this.c.getGuidelines();
    }

    public int getImageResource() {
        return this.q;
    }

    public Uri getImageUri() {
        return this.C;
    }

    public int getMaxZoom() {
        return this.w;
    }

    public int getRotatedDegrees() {
        return this.l;
    }

    public ScaleType getScaleType() {
        return this.r;
    }

    public Rect getWholeImageRect() {
        int i = this.D;
        Bitmap bitmap = this.j;
        if (bitmap == null) {
            return null;
        }
        return new Rect(0, 0, bitmap.getWidth() * i, bitmap.getHeight() * i);
    }

    public void h() {
        this.m = !this.m;
        e(getWidth(), getHeight(), true, false);
    }

    public void i() {
        this.n = !this.n;
        e(getWidth(), getHeight(), true, false);
    }

    public Bitmap j(int i, int i2, RequestSizeOptions requestSizeOptions) {
        int i3;
        Bitmap bitmap;
        if (this.j == null) {
            return null;
        }
        this.b.clearAnimation();
        RequestSizeOptions requestSizeOptions2 = RequestSizeOptions.NONE;
        int i4 = requestSizeOptions != requestSizeOptions2 ? i : 0;
        int i5 = requestSizeOptions != requestSizeOptions2 ? i2 : 0;
        if (this.C != null && (this.D > 1 || requestSizeOptions == RequestSizeOptions.SAMPLING)) {
            i3 = i4;
            bitmap = glide.y_.a.a.c.d(getContext(), this.C, getCropPoints(), this.l, this.j.getWidth() * this.D, this.j.getHeight() * this.D, this.c.m(), this.c.getAspectRatioX(), this.c.getAspectRatioY(), i4, i5, this.m, this.n).a;
        } else {
            i3 = i4;
            bitmap = glide.y_.a.a.c.g(this.j, getCropPoints(), this.l, this.c.m(), this.c.getAspectRatioX(), this.c.getAspectRatioY(), this.m, this.n).a;
        }
        return glide.y_.a.a.c.y(bitmap, i3, i5, requestSizeOptions);
    }

    public void k(int i, int i2, RequestSizeOptions requestSizeOptions) {
        if (this.B != null) {
            v(i, i2, requestSizeOptions, null, null, 0);
            return;
        }
        throw new IllegalArgumentException("mOnCropImageCompleteListener is not set");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.theartofdev.edmodo.cropper.CropImageView.m(boolean, boolean):void");
    }

    public final void n() {
        float[] fArr = this.g;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = this.j.getWidth();
        float[] fArr2 = this.g;
        fArr2[3] = 0.0f;
        fArr2[4] = this.j.getWidth();
        this.g[5] = this.j.getHeight();
        float[] fArr3 = this.g;
        fArr3[6] = 0.0f;
        fArr3[7] = this.j.getHeight();
        this.d.mapPoints(this.g);
        float[] fArr4 = this.h;
        fArr4[0] = 0.0f;
        fArr4[1] = 0.0f;
        fArr4[2] = 100.0f;
        fArr4[3] = 0.0f;
        fArr4[4] = 100.0f;
        fArr4[5] = 100.0f;
        fArr4[6] = 0.0f;
        fArr4[7] = 100.0f;
        this.d.mapPoints(fArr4);
    }

    public void o(a.C0241a c0241a) {
        this.M = null;
        u();
        d dVar = this.B;
        if (dVar != null) {
            dVar.f(this, new b(this.j, this.C, c0241a.a, c0241a.b, c0241a.c, getCropPoints(), getCropRect(), getWholeImageRect(), getRotatedDegrees(), c0241a.d));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.o > 0 && this.p > 0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.width = this.o;
            layoutParams.height = this.p;
            setLayoutParams(layoutParams);
            if (this.j != null) {
                float f2 = i3 - i;
                float f3 = i4 - i2;
                e(f2, f3, true, false);
                if (this.H != null) {
                    int i5 = this.I;
                    if (i5 != this.k) {
                        this.l = i5;
                        e(f2, f3, true, false);
                    }
                    this.d.mapRect(this.H);
                    this.c.setCropWindowRect(this.H);
                    m(false, false);
                    this.c.i();
                    this.H = null;
                    return;
                }
                if (this.J) {
                    this.J = false;
                    m(false, false);
                    return;
                }
                return;
            }
            w(true);
            return;
        }
        w(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int width;
        int i3;
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        Bitmap bitmap = this.j;
        if (bitmap != null) {
            if (size2 == 0) {
                size2 = bitmap.getHeight();
            }
            double width2 = size < this.j.getWidth() ? size / this.j.getWidth() : Double.POSITIVE_INFINITY;
            double height = size2 < this.j.getHeight() ? size2 / this.j.getHeight() : Double.POSITIVE_INFINITY;
            if (width2 == Double.POSITIVE_INFINITY && height == Double.POSITIVE_INFINITY) {
                width = this.j.getWidth();
                i3 = this.j.getHeight();
            } else if (width2 <= height) {
                i3 = (int) (this.j.getHeight() * width2);
                width = size;
            } else {
                width = (int) (this.j.getWidth() * height);
                i3 = size2;
            }
            int l = l(mode, size, width);
            int l2 = l(mode2, size2, i3);
            this.o = l;
            this.p = l2;
            setMeasuredDimension(l, l2);
            return;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            if (this.L == null && this.C == null && this.j == null && this.q == 0) {
                Uri uri = (Uri) bundle.getParcelable("LOADED_IMAGE_URI");
                if (uri != null) {
                    String string = bundle.getString("LOADED_IMAGE_STATE_BITMAP_KEY");
                    if (string != null) {
                        Pair<String, WeakReference<Bitmap>> pair = glide.y_.a.a.c.g;
                        Bitmap bitmap = (pair == null || !((String) pair.first).equals(string)) ? null : (Bitmap) ((WeakReference) glide.y_.a.a.c.g.second).get();
                        glide.y_.a.a.c.g = null;
                        if (bitmap != null && !bitmap.isRecycled()) {
                            s(bitmap, 0, uri, bundle.getInt("LOADED_SAMPLE_SIZE"), 0);
                        }
                    }
                    if (this.C == null) {
                        setImageUriAsync(uri);
                    }
                } else {
                    int i = bundle.getInt("LOADED_IMAGE_RESOURCE");
                    if (i > 0) {
                        setImageResource(i);
                    } else {
                        Uri uri2 = (Uri) bundle.getParcelable("LOADING_IMAGE_URI");
                        if (uri2 != null) {
                            setImageUriAsync(uri2);
                        }
                    }
                }
                int i2 = bundle.getInt("DEGREES_ROTATED");
                this.I = i2;
                this.l = i2;
                Rect rect = (Rect) bundle.getParcelable("INITIAL_CROP_RECT");
                if (rect != null && (rect.width() > 0 || rect.height() > 0)) {
                    this.c.setInitialCropWindowRect(rect);
                }
                RectF rectF = (RectF) bundle.getParcelable("CROP_WINDOW_RECT");
                if (rectF != null && (rectF.width() > 0.0f || rectF.height() > 0.0f)) {
                    this.H = rectF;
                }
                this.c.setCropShape(CropShape.valueOf(bundle.getString("CROP_SHAPE")));
                this.v = bundle.getBoolean("CROP_AUTO_ZOOM_ENABLED");
                this.w = bundle.getInt("CROP_MAX_ZOOM");
                this.m = bundle.getBoolean("CROP_FLIP_HORIZONTALLY");
                this.n = bundle.getBoolean("CROP_FLIP_VERTICALLY");
            }
            super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        glide.y_.a.a.b bVar;
        if (this.C == null && this.j == null && this.q < 1) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        Uri uri = this.C;
        if (this.s && uri == null && this.q < 1) {
            uri = glide.y_.a.a.c.D(getContext(), this.j, this.K);
            this.K = uri;
        }
        if (uri != null && this.j != null) {
            String uuid = UUID.randomUUID().toString();
            glide.y_.a.a.c.g = new Pair<>(uuid, new WeakReference(this.j));
            bundle.putString("LOADED_IMAGE_STATE_BITMAP_KEY", uuid);
        }
        WeakReference<glide.y_.a.a.b> weakReference = this.L;
        if (weakReference != null && (bVar = weakReference.get()) != null) {
            bundle.putParcelable("LOADING_IMAGE_URI", bVar.b());
        }
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putParcelable("LOADED_IMAGE_URI", uri);
        bundle.putInt("LOADED_IMAGE_RESOURCE", this.q);
        bundle.putInt("LOADED_SAMPLE_SIZE", this.D);
        bundle.putInt("DEGREES_ROTATED", this.l);
        bundle.putParcelable("INITIAL_CROP_RECT", this.c.getInitialCropWindowRect());
        RectF rectF = glide.y_.a.a.c.c;
        rectF.set(this.c.getCropWindowRect());
        this.d.invert(this.e);
        this.e.mapRect(rectF);
        bundle.putParcelable("CROP_WINDOW_RECT", rectF);
        bundle.putString("CROP_SHAPE", this.c.getCropShape().name());
        bundle.putBoolean("CROP_AUTO_ZOOM_ENABLED", this.v);
        bundle.putInt("CROP_MAX_ZOOM", this.w);
        bundle.putBoolean("CROP_FLIP_HORIZONTALLY", this.m);
        bundle.putBoolean("CROP_FLIP_VERTICALLY", this.n);
        return bundle;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.J = i3 > 0 && i4 > 0;
    }

    public void p(b.a aVar) {
        this.L = null;
        u();
        if (aVar.e == null) {
            int i = aVar.d;
            this.k = i;
            s(aVar.b, 0, aVar.a, aVar.c, i);
        }
        h hVar = this.A;
        if (hVar != null) {
            hVar.d(this, aVar.a, aVar.e);
        }
    }

    public void q(int i) {
        int i2;
        if (this.j != null) {
            if (i < 0) {
                i2 = (i % 360) + 360;
            } else {
                i2 = i % 360;
            }
            boolean z = !this.c.m() && ((i2 > 45 && i2 < 135) || (i2 > 215 && i2 < 305));
            RectF rectF = glide.y_.a.a.c.c;
            rectF.set(this.c.getCropWindowRect());
            float height = (z ? rectF.height() : rectF.width()) / 2.0f;
            float width = (z ? rectF.width() : rectF.height()) / 2.0f;
            if (z) {
                boolean z2 = this.m;
                this.m = this.n;
                this.n = z2;
            }
            this.d.invert(this.e);
            float[] fArr = glide.y_.a.a.c.d;
            fArr[0] = rectF.centerX();
            fArr[1] = rectF.centerY();
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 1.0f;
            fArr[5] = 0.0f;
            this.e.mapPoints(fArr);
            this.l = (this.l + i2) % 360;
            e(getWidth(), getHeight(), true, false);
            Matrix matrix = this.d;
            float[] fArr2 = glide.y_.a.a.c.e;
            matrix.mapPoints(fArr2, fArr);
            float sqrt = (float) (this.E / Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d)));
            this.E = sqrt;
            this.E = Math.max(sqrt, 1.0f);
            e(getWidth(), getHeight(), true, false);
            this.d.mapPoints(fArr2, fArr);
            double sqrt2 = Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d));
            float f2 = (float) (height * sqrt2);
            float f3 = (float) (width * sqrt2);
            rectF.set(fArr2[0] - f2, fArr2[1] - f3, fArr2[0] + f2, fArr2[1] + f3);
            this.c.r();
            this.c.setCropWindowRect(rectF);
            e(getWidth(), getHeight(), true, false);
            m(false, false);
            this.c.i();
        }
    }

    public void r(Uri uri, Bitmap.CompressFormat compressFormat, int i, int i2, int i3, RequestSizeOptions requestSizeOptions) {
        if (this.B != null) {
            v(i2, i3, requestSizeOptions, uri, compressFormat, i);
            return;
        }
        throw new IllegalArgumentException("mOnCropImageCompleteListener is not set");
    }

    public final void s(Bitmap bitmap, int i, Uri uri, int i2, int i3) {
        Bitmap bitmap2 = this.j;
        if (bitmap2 == null || !bitmap2.equals(bitmap)) {
            this.b.clearAnimation();
            g();
            this.j = bitmap;
            this.b.setImageBitmap(bitmap);
            this.C = uri;
            this.q = i;
            this.D = i2;
            this.l = i3;
            e(getWidth(), getHeight(), true, false);
            CropOverlayView cropOverlayView = this.c;
            if (cropOverlayView != null) {
                cropOverlayView.r();
                t();
            }
        }
    }

    public void setAspectRatio(int i, int i2) {
        this.c.setAspectRatioX(i);
        this.c.setAspectRatioY(i2);
        setFixedAspectRatio(true);
    }

    public void setAutoZoomEnabled(boolean z) {
        if (this.v != z) {
            this.v = z;
            m(false, false);
            this.c.invalidate();
        }
    }

    public void setCropRect(Rect rect) {
        this.c.setInitialCropWindowRect(rect);
    }

    public void setCropShape(CropShape cropShape) {
        this.c.setCropShape(cropShape);
    }

    public void setFixedAspectRatio(boolean z) {
        this.c.setFixedAspectRatio(z);
    }

    public void setFlippedHorizontally(boolean z) {
        if (this.m != z) {
            this.m = z;
            e(getWidth(), getHeight(), true, false);
        }
    }

    public void setFlippedVertically(boolean z) {
        if (this.n != z) {
            this.n = z;
            e(getWidth(), getHeight(), true, false);
        }
    }

    public void setGuidelines(Guidelines guidelines) {
        this.c.setGuidelines(guidelines);
    }

    public void setIOperationCallBack(c cVar) {
        this.a = cVar;
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.c.setInitialCropWindowRect(null);
        s(bitmap, 0, null, 1, 0);
    }

    public void setImageResource(int i) {
        if (i != 0) {
            this.c.setInitialCropWindowRect(null);
            s(BitmapFactory.decodeResource(getResources(), i), i, null, 1, 0);
        }
    }

    public void setImageUriAsync(Uri uri) {
        if (uri != null) {
            WeakReference<glide.y_.a.a.b> weakReference = this.L;
            glide.y_.a.a.b bVar = weakReference != null ? weakReference.get() : null;
            if (bVar != null) {
                bVar.cancel(true);
            }
            g();
            this.H = null;
            this.I = 0;
            this.c.setInitialCropWindowRect(null);
            WeakReference<glide.y_.a.a.b> weakReference2 = new WeakReference<>(new glide.y_.a.a.b(this, uri));
            this.L = weakReference2;
            weakReference2.get().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            u();
        }
    }

    public void setMaxCropResultSize(int i, int i2) {
        this.c.setMaxCropResultSize(i, i2);
    }

    public void setMaxZoom(int i) {
        if (this.w == i || i <= 0) {
            return;
        }
        this.w = i;
        m(false, false);
        this.c.invalidate();
    }

    public void setMinCropResultSize(int i, int i2) {
        this.c.setMinCropResultSize(i, i2);
    }

    public void setMultiTouchEnabled(boolean z) {
        if (this.c.s(z)) {
            m(false, false);
            this.c.invalidate();
        }
    }

    public void setOnCropImageCompleteListener(d dVar) {
        this.B = dVar;
    }

    public void setOnCropWindowChangedListener(g gVar) {
        this.z = gVar;
    }

    public void setOnSetCropOverlayMovedListener(e eVar) {
        this.y = eVar;
    }

    public void setOnSetCropOverlayReleasedListener(f fVar) {
        this.x = fVar;
    }

    public void setOnSetImageUriCompleteListener(h hVar) {
        this.A = hVar;
    }

    public void setRotatedDegrees(int i) {
        int i2 = this.l;
        if (i2 != i) {
            q(i - i2);
        }
    }

    public void setSaveBitmapToInstanceState(boolean z) {
        this.s = z;
    }

    public void setScaleType(ScaleType scaleType) {
        if (scaleType != this.r) {
            this.r = scaleType;
            this.E = 1.0f;
            this.G = 0.0f;
            this.F = 0.0f;
            this.c.r();
            requestLayout();
        }
    }

    public void setShowCropOverlay(boolean z) {
        if (this.t != z) {
            this.t = z;
            t();
        }
    }

    public void setShowProgressBar(boolean z) {
        if (this.u != z) {
            this.u = z;
            u();
        }
    }

    public void setSnapRadius(float f2) {
        if (f2 >= 0.0f) {
            this.c.setSnapRadius(f2);
        }
    }

    public final void t() {
        CropOverlayView cropOverlayView = this.c;
        if (cropOverlayView != null) {
            cropOverlayView.setVisibility((!this.t || this.j == null) ? 4 : 0);
        }
    }

    public final void u() {
        this.f317f.setVisibility(this.u && ((this.j == null && this.L != null) || this.M != null) ? 0 : 4);
    }

    public void v(int i, int i2, RequestSizeOptions requestSizeOptions, Uri uri, Bitmap.CompressFormat compressFormat, int i3) {
        CropImageView cropImageView;
        Bitmap bitmap = this.j;
        if (bitmap != null) {
            this.b.clearAnimation();
            WeakReference<glide.y_.a.a.a> weakReference = this.M;
            glide.y_.a.a.a aVar = weakReference != null ? weakReference.get() : null;
            if (aVar != null) {
                aVar.cancel(true);
            }
            RequestSizeOptions requestSizeOptions2 = RequestSizeOptions.NONE;
            int i4 = requestSizeOptions != requestSizeOptions2 ? i : 0;
            int i5 = requestSizeOptions != requestSizeOptions2 ? i2 : 0;
            int width = bitmap.getWidth() * this.D;
            int height = bitmap.getHeight();
            int i6 = this.D;
            int i7 = height * i6;
            if (this.C != null && (i6 > 1 || requestSizeOptions == RequestSizeOptions.SAMPLING)) {
                this.M = new WeakReference<>(new glide.y_.a.a.a(this, this.C, getCropPoints(), this.l, width, i7, this.c.m(), this.c.getAspectRatioX(), this.c.getAspectRatioY(), i4, i5, this.m, this.n, requestSizeOptions, uri, compressFormat, i3));
                cropImageView = this;
            } else {
                cropImageView = this;
                cropImageView.M = new WeakReference<>(new glide.y_.a.a.a(this, bitmap, getCropPoints(), this.l, this.c.m(), this.c.getAspectRatioX(), this.c.getAspectRatioY(), i4, i5, this.m, this.n, requestSizeOptions, uri, compressFormat, i3));
            }
            cropImageView.M.get().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            u();
        }
    }

    public final void w(boolean z) {
        if (this.j != null && !z) {
            this.c.setCropWindowLimits(getWidth(), getHeight(), (this.D * 100.0f) / glide.y_.a.a.c.x(this.h), (this.D * 100.0f) / glide.y_.a.a.c.t(this.h));
        }
        this.c.setBounds(z ? null : this.g, getWidth(), getHeight());
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Bundle bundleExtra;
        this.d = new Matrix();
        this.e = new Matrix();
        this.g = new float[8];
        this.h = new float[8];
        this.s = false;
        this.t = true;
        this.u = true;
        this.v = true;
        this.D = 1;
        this.E = 1.0f;
        CropImageOptions cropImageOptions = null;
        Intent intent = context instanceof Activity ? ((Activity) context).getIntent() : null;
        if (intent != null && (bundleExtra = intent.getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE")) != null) {
            cropImageOptions = (CropImageOptions) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
        }
        if (cropImageOptions == null) {
            cropImageOptions = new CropImageOptions();
            if (attributeSet != null) {
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CropImageView, 0, 0);
                try {
                    int i = R.styleable.CropImageView_cropFixAspectRatio;
                    cropImageOptions.l = obtainStyledAttributes.getBoolean(i, cropImageOptions.l);
                    int i2 = R.styleable.CropImageView_cropAspectRatioX;
                    cropImageOptions.m = obtainStyledAttributes.getInteger(i2, cropImageOptions.m);
                    cropImageOptions.n = obtainStyledAttributes.getInteger(R.styleable.CropImageView_cropAspectRatioY, cropImageOptions.n);
                    cropImageOptions.e = ScaleType.values()[obtainStyledAttributes.getInt(R.styleable.CropImageView_cropScaleType, cropImageOptions.e.ordinal())];
                    cropImageOptions.h = obtainStyledAttributes.getBoolean(R.styleable.CropImageView_cropAutoZoomEnabled, cropImageOptions.h);
                    cropImageOptions.i = obtainStyledAttributes.getBoolean(R.styleable.CropImageView_cropMultiTouchEnabled, cropImageOptions.i);
                    cropImageOptions.j = obtainStyledAttributes.getInteger(R.styleable.CropImageView_cropMaxZoom, cropImageOptions.j);
                    cropImageOptions.a = CropShape.values()[obtainStyledAttributes.getInt(R.styleable.CropImageView_cropShape, cropImageOptions.a.ordinal())];
                    cropImageOptions.d = Guidelines.values()[obtainStyledAttributes.getInt(R.styleable.CropImageView_cropGuidelines, cropImageOptions.d.ordinal())];
                    cropImageOptions.b = obtainStyledAttributes.getDimension(R.styleable.CropImageView_cropSnapRadius, cropImageOptions.b);
                    cropImageOptions.c = obtainStyledAttributes.getDimension(R.styleable.CropImageView_cropTouchRadius, cropImageOptions.c);
                    cropImageOptions.k = obtainStyledAttributes.getFloat(R.styleable.CropImageView_cropInitialCropWindowPaddingRatio, cropImageOptions.k);
                    cropImageOptions.o = obtainStyledAttributes.getDimension(R.styleable.CropImageView_cropBorderLineThickness, cropImageOptions.o);
                    cropImageOptions.p = obtainStyledAttributes.getInteger(R.styleable.CropImageView_cropBorderLineColor, cropImageOptions.p);
                    int i3 = R.styleable.CropImageView_cropBorderCornerThickness;
                    cropImageOptions.q = obtainStyledAttributes.getDimension(i3, cropImageOptions.q);
                    cropImageOptions.r = obtainStyledAttributes.getDimension(R.styleable.CropImageView_cropBorderCornerOffset, cropImageOptions.r);
                    cropImageOptions.s = obtainStyledAttributes.getDimension(R.styleable.CropImageView_cropBorderCornerLength, cropImageOptions.s);
                    cropImageOptions.t = obtainStyledAttributes.getInteger(R.styleable.CropImageView_cropBorderCornerColor, cropImageOptions.t);
                    cropImageOptions.u = obtainStyledAttributes.getDimension(R.styleable.CropImageView_cropGuidelinesThickness, cropImageOptions.u);
                    cropImageOptions.v = obtainStyledAttributes.getInteger(R.styleable.CropImageView_cropGuidelinesColor, cropImageOptions.v);
                    cropImageOptions.w = obtainStyledAttributes.getInteger(R.styleable.CropImageView_cropBackgroundColor, cropImageOptions.w);
                    cropImageOptions.f316f = obtainStyledAttributes.getBoolean(R.styleable.CropImageView_cropShowCropOverlay, this.t);
                    cropImageOptions.g = obtainStyledAttributes.getBoolean(R.styleable.CropImageView_cropShowProgressBar, this.u);
                    cropImageOptions.q = obtainStyledAttributes.getDimension(i3, cropImageOptions.q);
                    cropImageOptions.x = (int) obtainStyledAttributes.getDimension(R.styleable.CropImageView_cropMinCropWindowWidth, cropImageOptions.x);
                    cropImageOptions.y = (int) obtainStyledAttributes.getDimension(R.styleable.CropImageView_cropMinCropWindowHeight, cropImageOptions.y);
                    cropImageOptions.z = (int) obtainStyledAttributes.getFloat(R.styleable.CropImageView_cropMinCropResultWidthPX, cropImageOptions.z);
                    cropImageOptions.A = (int) obtainStyledAttributes.getFloat(R.styleable.CropImageView_cropMinCropResultHeightPX, cropImageOptions.A);
                    cropImageOptions.B = (int) obtainStyledAttributes.getFloat(R.styleable.CropImageView_cropMaxCropResultWidthPX, cropImageOptions.B);
                    cropImageOptions.C = (int) obtainStyledAttributes.getFloat(R.styleable.CropImageView_cropMaxCropResultHeightPX, cropImageOptions.C);
                    int i4 = R.styleable.CropImageView_cropFlipHorizontally;
                    cropImageOptions.S = obtainStyledAttributes.getBoolean(i4, cropImageOptions.S);
                    cropImageOptions.T = obtainStyledAttributes.getBoolean(i4, cropImageOptions.T);
                    this.s = obtainStyledAttributes.getBoolean(R.styleable.CropImageView_cropSaveBitmapToInstanceState, this.s);
                    if (obtainStyledAttributes.hasValue(i2) && obtainStyledAttributes.hasValue(i2) && !obtainStyledAttributes.hasValue(i)) {
                        cropImageOptions.l = true;
                    }
                } finally {
                    obtainStyledAttributes.recycle();
                }
            }
        }
        cropImageOptions.a();
        this.r = cropImageOptions.e;
        this.v = cropImageOptions.h;
        this.w = cropImageOptions.j;
        this.t = cropImageOptions.f316f;
        this.u = cropImageOptions.g;
        this.m = cropImageOptions.S;
        this.n = cropImageOptions.T;
        View inflate = LayoutInflater.from(context).inflate(R.layout.crop_image_view, (ViewGroup) this, true);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.ImageView_image);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        CropOverlayView cropOverlayView = (CropOverlayView) inflate.findViewById(R.id.CropOverlayView);
        this.c = cropOverlayView;
        cropOverlayView.setCropWindowChangeListener(new a());
        cropOverlayView.setInitialAttributeValues(cropImageOptions);
        this.f317f = (ProgressBar) inflate.findViewById(R.id.CropProgressBar);
        u();
    }

    public void setImageBitmap(Bitmap bitmap, ExifInterface exifInterface) {
        Bitmap bitmap2;
        int i;
        if (bitmap == null || exifInterface == null) {
            bitmap2 = bitmap;
            i = 0;
        } else {
            c.b B = glide.y_.a.a.c.B(bitmap, exifInterface);
            Bitmap bitmap3 = B.a;
            int i2 = B.b;
            this.k = i2;
            i = i2;
            bitmap2 = bitmap3;
        }
        this.c.setInitialCropWindowRect(null);
        s(bitmap2, 0, null, 1, i);
    }
}
