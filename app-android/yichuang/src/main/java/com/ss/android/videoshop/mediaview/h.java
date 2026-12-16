package com.ss.android.videoshop.mediaview;

import android.graphics.RectF;
import android.util.Pair;
import android.view.View;
import com.ss.android.videoshop.log.VideoLogger;
import com.ss.android.videoshop.utils.VideoCommonUtils;
import com.ss.android.videoshop.widget.VideoViewAnimator;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VideoViewOperator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h {
    public static boolean b = true;

    /* renamed from: e, reason: collision with root package name */
    private static String f426e = "VideoViewOperator";
    View a;
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public int f427d;

    /* renamed from: f, reason: collision with root package name */
    private int f428f;

    /* renamed from: g, reason: collision with root package name */
    private int f429g;
    private int h;
    private int i;
    private float j;
    private float k;
    private int l;
    private boolean m;
    private com.ss.android.videoshop.widget.a n;
    private float[] o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private a v;
    private final b w;

    public float j() {
        return 1.0f;
    }

    public h(View view, b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        this.j = Float.MAX_VALUE;
        this.k = 0.0f;
        this.l = 0;
        this.p = true;
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = true;
        this.a = view;
        this.w = bVar2;
        f426e = view.getClass().getSimpleName();
    }

    public boolean a(int i) {
        if (i == 0) {
            return c();
        }
        if (i == 1) {
            return this.l == 1;
        }
        if (i != 2) {
            return false;
        }
        return d();
    }

    public void b(int i) {
        if (this.l != i) {
            c(i);
            this.a.requestLayout();
        }
    }

    public void a(int i, VideoViewAnimator videoViewAnimator) {
        VideoLogger.d(f426e, "Set TextureLayout. oldTextureLayout=" + this.l + ", newTextureLayout=" + i);
        if (videoViewAnimator == null || !this.u) {
            b(i);
            VideoLogger.d(f426e, "Set TextureLayout and requestLayout.");
        } else {
            c(i);
            if (this.c != 0 && this.f427d != 0) {
                if (!a(i)) {
                    float l = l();
                    videoViewAnimator.setScaleX(l).setScaleY(l);
                    if (i == 2) {
                        float[] m = m();
                        if (a(m, l)) {
                            videoViewAnimator.setTranslationX(m[0]).setTranslationY(m[1]);
                        }
                    }
                    if (videoViewAnimator.isShowAnimation()) {
                        videoViewAnimator.resizeWithAnimation(this.w);
                        i();
                        VideoLogger.d(f426e, "Set TextureLayout with animation. ScaleFactor=" + l);
                    } else {
                        videoViewAnimator.resizeWithoutAnimation(this.w);
                        VideoLogger.d(f426e, "Set TextureLayout without animation. ScaleFactor=" + l);
                    }
                } else {
                    VideoLogger.d(f426e, "Set TextureLayout failed. Same layout!");
                }
            } else {
                VideoLogger.d(f426e, "Set TextureLayout failed. Parent size error!");
            }
        }
        VideoLogger.d(f426e, "Set TextureLayout over. parentSize:" + this.c + "*" + this.f427d + ", videoSize:" + this.f428f + "*" + this.f429g + ", newScaleFactor:" + l() + ", newScaledSize:" + (this.h * l()) + "*" + (this.i * l()));
    }

    private void c(int i) {
        int i2 = this.l;
        this.l = i;
        a aVar = this.v;
        if (aVar != null) {
            aVar.a(i2, i);
        }
    }

    public Pair<Integer, Integer> a() {
        int i;
        int i2 = this.f428f;
        if (i2 <= 0 || (i = this.f429g) <= 0) {
            return new Pair<>(0, 0);
        }
        int i3 = this.f427d;
        int i4 = this.c;
        if (i / i2 > i3 / i4) {
            i3 = (int) (i * ((i4 * 1.0f) / i2));
        } else {
            i4 = (int) (i2 * ((i3 * 1.0f) / i));
        }
        return new Pair<>(Integer.valueOf(i4), Integer.valueOf(i3));
    }

    public Pair<Integer, Integer> b() {
        int i;
        int i2 = this.f428f;
        if (i2 <= 0 || (i = this.f429g) <= 0) {
            return new Pair<>(0, 0);
        }
        int i3 = this.f427d;
        int i4 = this.c;
        int i5 = (int) (i * ((i4 * 1.0f) / i2));
        if (i5 > i3) {
            i4 = (int) (i2 * ((i3 * 1.0f) / i));
        } else {
            i3 = i5;
        }
        return new Pair<>(Integer.valueOf(i4), Integer.valueOf(i3));
    }

    public boolean c() {
        return a(true);
    }

    public boolean a(boolean z) {
        if (!z) {
            return this.l == 0;
        }
        float scaleX = this.a.getScaleX();
        return VideoCommonUtils.isEqual(scaleX, this.a.getScaleY(), 0.01f) && VideoCommonUtils.isEqual(scaleX, j());
    }

    public boolean d() {
        return b(true);
    }

    public boolean b(boolean z) {
        if (!z) {
            return this.l == 2;
        }
        if (c()) {
            return false;
        }
        float scaleX = this.a.getScaleX();
        boolean z2 = VideoCommonUtils.isEqual(scaleX, this.a.getScaleY(), 0.01f) && VideoCommonUtils.isEqual(scaleX, k());
        if (!z2 || this.n == null || !this.m) {
            return z2;
        }
        float[] m = m();
        return VideoCommonUtils.isEqual(m[0], this.a.getTranslationX()) && VideoCommonUtils.isEqual(m[1], this.a.getTranslationY());
    }

    public boolean e() {
        return VideoCommonUtils.isBigger(this.a.getScaleX(), j()) && VideoCommonUtils.isBigger(this.a.getScaleY(), j());
    }

    public boolean f() {
        float k = k();
        return VideoCommonUtils.isBigger(this.a.getScaleX(), k) && VideoCommonUtils.isBigger(this.a.getScaleY(), k);
    }

    public boolean g() {
        return VideoCommonUtils.isLess(this.a.getScaleX(), j()) && VideoCommonUtils.isLess(this.a.getScaleY(), j());
    }

    public boolean h() {
        float k = k();
        return VideoCommonUtils.isLess(this.a.getScaleX(), k) && VideoCommonUtils.isLess(this.a.getScaleY(), k);
    }

    public void a(a aVar) {
        this.v = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void i() {
        a aVar = this.v;
        if (aVar != null) {
            aVar.a(this.w);
        }
    }

    public float a(float f2) {
        if (Float.isNaN(f2)) {
            return this.k;
        }
        return Math.max(Math.min(f2, this.j), this.k);
    }

    public float k() {
        int i;
        float f2;
        float f3;
        int i2 = this.c;
        if (i2 == 0 || (i = this.f428f) == 0) {
            return 0.0f;
        }
        if (this.n == null) {
            float f4 = this.f427d / i2;
            float f5 = this.f429g / i;
            Pair<Integer, Integer> b2 = b();
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(b2.first, Integer.class, "com.byted.broadcast.lite")).intValue();
            int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(b2.second, Integer.class, "com.byted.broadcast.lite")).intValue();
            if (f5 > f4) {
                f2 = this.c * 1.0f;
                f3 = intValue;
            } else {
                f2 = this.f427d * 1.0f;
                f3 = intValue2;
            }
            return f2 / f3;
        }
        return this.c / ((this.n.b() - this.n.a()) * ((Integer) ZeusTransformUtils.preCheckCast(b().first, Integer.class, "com.byted.broadcast.lite")).intValue());
    }

    public float l() {
        int i = this.l;
        if (i == -1 || i == 0) {
            return j();
        }
        if (i != 2) {
            return 1.0f;
        }
        return k();
    }

    public void b(float f2) {
        if (Float.isNaN(f2) || f2 < 0.0f || f2 > Float.MAX_VALUE) {
            return;
        }
        this.j = f2;
    }

    public void c(float f2) {
        if (Float.isNaN(f2) || f2 < 0.0f || f2 > Float.MAX_VALUE) {
            return;
        }
        this.k = f2;
    }

    public boolean a(float[] fArr, float f2) {
        int i = this.f427d;
        float f3 = i;
        float f4 = (((-(f2 - 1.0f)) / 2.0f) * f3) + fArr[1];
        boolean z = f4 < 2.0f && (f3 * f2) + f4 > ((float) (i + (-2)));
        this.m = z;
        return z;
    }

    public float[] m() {
        float[] fArr = {0.0f, 0.0f};
        com.ss.android.videoshop.widget.a aVar = this.n;
        if (aVar != null) {
            if (this.o == null) {
                if (this.c == 0 || this.f427d == 0 || this.f428f == 0) {
                    return fArr;
                }
                float b2 = this.c / ((aVar.b() - this.n.a()) * this.f428f);
                if (!VideoCommonUtils.isEqual(this.n.b() - this.n.a(), 1.0f)) {
                    fArr[0] = ((this.f428f / 2.0f) - (((this.n.b() + this.n.a()) / 2.0f) * this.f428f)) * b2;
                }
                if (!VideoCommonUtils.isEqual(this.n.d() - this.n.c(), 1.0f)) {
                    fArr[1] = ((this.f429g / 2.0f) - (((this.n.d() + this.n.c()) / 2.0f) * this.f429g)) * b2;
                }
                this.o = fArr;
                if (this.p && !a(fArr, this.a.getScaleX())) {
                    this.o[1] = ((-(this.a.getScaleX() - 1.0f)) / 2.0f) * this.f427d;
                }
            }
        } else {
            if (this.q) {
                fArr[1] = ((-(this.a.getScaleX() - 1.0f)) / 2.0f) * this.f427d;
            }
            this.o = fArr;
        }
        return this.o;
    }

    public void a(int i, int i2) {
        if (this.f428f == i && this.f429g == i2) {
            return;
        }
        this.f428f = i;
        this.f429g = i2;
        this.h = 0;
        this.i = 0;
        VideoLogger.d(f426e, "setVideoSize videoWidth:" + i + " videoHeight:" + i2);
        this.a.requestLayout();
    }

    public boolean n() {
        return Math.abs(this.a.getRotation()) > 0.001f;
    }

    public boolean o() {
        return !c();
    }

    public boolean c(boolean z) {
        return !a(z);
    }

    public boolean p() {
        return Math.abs(this.a.getTranslationX()) > 3.0f || Math.abs(this.a.getTranslationY()) > 3.0f;
    }

    public boolean q() {
        return d(true);
    }

    public boolean d(boolean z) {
        return p() || n() || c(z);
    }

    public void d(float f2) {
        a(f2, 0.0f, 0.0f);
    }

    public void a(float f2, float f3) {
        a(0.0f, f2, f3);
    }

    public void a(float f2, float f3, float f4) {
        if (this.r) {
            b(f2, f3, f4);
        }
    }

    private void b(float f2, float f3, float f4) {
        if (this.u) {
            this.a.setRotation(f2);
            this.a.setRotationX(f3);
            this.a.setRotationY(f4);
            i();
        }
    }

    public void e(float f2) {
        a(f2, true);
    }

    public void a(float f2, boolean z) {
        a(f2, f2, z);
    }

    public void b(float f2, float f3) {
        a(f2, f3, true);
    }

    public void a(float f2, float f3, boolean z) {
        if (r()) {
            d(f2, f3);
            if (z && this.u) {
                c(-1);
            }
        }
    }

    private void d(float f2, float f3) {
        float a = a(f2);
        float a2 = a(f3);
        this.a.setScaleX(a);
        this.a.setScaleY(a2);
        i();
    }

    public boolean r() {
        return this.s;
    }

    public void a(com.ss.android.videoshop.widget.a aVar) {
        if (aVar != this.n) {
            this.n = aVar;
            s();
            this.a.requestLayout();
        }
    }

    public void s() {
        this.o = null;
    }

    public int t() {
        return this.l;
    }

    public void e(boolean z) {
        this.s = z;
    }

    public void c(float f2, float f3) {
        if (this.t) {
            e(f2, f3);
        }
    }

    public boolean u() {
        return this.u;
    }

    public void f(boolean z) {
        this.u = z;
    }

    public void g(boolean z) {
        this.p = z;
    }

    public void h(boolean z) {
        this.q = z;
    }

    public boolean v() {
        return this.t;
    }

    public void i(boolean z) {
        this.t = z;
    }

    private void e(float f2, float f3) {
        View view = this.a;
        view.setTranslationX(view.getTranslationX() - f2);
        View view2 = this.a;
        view2.setTranslationY(view2.getTranslationY() - f3);
        i();
    }

    public void w() {
        this.a.setTranslationX(0.0f);
        this.a.setTranslationY(0.0f);
    }

    public boolean x() {
        return this.r;
    }

    public void j(boolean z) {
        this.r = z;
    }

    public float y() {
        return this.a.getWidth() * this.a.getScaleX();
    }

    public float z() {
        return this.a.getHeight() * this.a.getScaleY();
    }

    public float A() {
        return C() + y();
    }

    public float B() {
        return E() + z();
    }

    public float C() {
        return this.a.getLeft() + ((this.a.getWidth() - y()) / 2.0f) + this.a.getTranslationX();
    }

    public RectF D() {
        return new RectF(C(), E(), A(), B());
    }

    public float E() {
        return this.a.getTop() + ((this.a.getHeight() - z()) / 2.0f) + this.a.getTranslationY();
    }

    public RectF F() {
        return new RectF(C(), E(), A(), B());
    }

    public int G() {
        return this.f428f;
    }

    public int H() {
        return this.f429g;
    }

    public Pair<Integer, Integer> a(int i, int i2, int i3, int i4) {
        int i5;
        Pair<Integer, Integer> b2;
        VideoLogger.v(f426e, "widthMeasureSpec:" + View.MeasureSpec.toString(i));
        VideoLogger.v(f426e, "heightMeasureSpec:" + View.MeasureSpec.toString(i2));
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            i3 = size;
        } else if (mode == Integer.MIN_VALUE) {
            i3 = Math.min(i3, size);
        }
        if (mode2 == 1073741824) {
            i4 = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            i4 = Math.min(i4, size2);
        }
        this.c = i3;
        this.f427d = i4;
        s();
        w();
        float scaleX = this.a.getScaleX();
        int i6 = this.l;
        int i7 = 0;
        if (i6 == 1 || this.f428f <= 0 || this.f429g <= 0) {
            i7 = i3;
            i5 = i4;
        } else if (i6 == -1 || i6 == 0 || i6 == 2) {
            if (this.u) {
                b2 = b();
                float l = l();
                if (!VideoCommonUtils.isEqual(scaleX, l)) {
                    d(l, l);
                    scaleX = l;
                }
                if (this.l == 2) {
                    float[] m = m();
                    if (a(m, scaleX)) {
                        this.a.setTranslationX(m[0]);
                        this.a.setTranslationY(m[1]);
                    }
                }
            } else {
                b2 = i6 == 0 ? b() : a();
                d(1.0f, 1.0f);
            }
            i7 = ((Integer) ZeusTransformUtils.preCheckCast(b2.first, Integer.class, "com.byted.broadcast.lite")).intValue();
            i5 = ((Integer) ZeusTransformUtils.preCheckCast(b2.second, Integer.class, "com.byted.broadcast.lite")).intValue();
        } else {
            i5 = 0;
        }
        if (this.h != i7 || this.i != i5) {
            this.h = i7;
            this.i = i5;
            VideoLogger.d(f426e, "sv_size_Measure:" + i7 + "*" + i5 + " Parent:" + i3 + "*" + i4 + " textureLayout:" + this.l + " Video:" + this.f428f + "*" + this.f429g + " scaleFactor:" + scaleX + " scaled_size:" + (i7 * scaleX) + "*" + (i5 * scaleX));
        } else if (ZeusTransformUtils.instanceOf(this.a, e.class) && b) {
            int i8 = this.h + 1;
            int i9 = this.i + 1;
            this.h = i8;
            this.i = i9;
            VideoLogger.d(f426e, "set dummy dimension:" + i8 + "*" + i9);
            return new Pair<>(Integer.valueOf(i8), Integer.valueOf(i9));
        }
        return new Pair<>(Integer.valueOf(i7), Integer.valueOf(i5));
    }

    public void I() {
        this.h = 0;
        this.i = 0;
    }
}
