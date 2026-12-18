package glide.l_.a.a;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;

/* compiled from: PhotoViewAttacher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class k implements View.OnTouchListener, View.OnLayoutChangeListener {
    public static float F = 3.0f;
    public static float G = 1.75f;
    public static float H = 1.0f;
    public static int I = 200;
    public static int J = 1;
    public float B;
    public ImageView h;
    public GestureDetector i;
    public glide.l_.a.a.b j;
    public glide.l_.a.a.d p;
    public glide.l_.a.a.f q;
    public glide.l_.a.a.e r;
    public j s;
    public View.OnClickListener t;
    public View.OnLongClickListener u;
    public g v;
    public h w;
    public i x;
    public f y;
    public Interpolator a = new AccelerateDecelerateInterpolator();
    public int b = I;

    /* renamed from: c, reason: collision with root package name */
    public float f1424c = H;

    /* renamed from: d, reason: collision with root package name */
    public float f1425d = G;

    /* renamed from: e, reason: collision with root package name */
    public float f1426e = F;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1427f = true;
    public boolean g = false;
    public final Matrix k = new Matrix();
    public final Matrix l = new Matrix();
    public final Matrix m = new Matrix();
    public final RectF n = new RectF();
    public final float[] o = new float[9];
    public int z = 2;
    public int A = 2;
    public boolean C = true;
    public ImageView.ScaleType D = ImageView.ScaleType.FIT_CENTER;
    public glide.l_.a.a.c E = new a();

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements glide.l_.a.a.c {
        public a() {
        }

        @Override // glide.l_.a.a.c
        public void a(float f2, float f3) {
            if (k.this.j.e()) {
                return;
            }
            if (k.this.x != null) {
                k.this.x.a(f2, f3);
            }
            k.this.m.postTranslate(f2, f3);
            k.this.B();
            ViewParent parent = k.this.h.getParent();
            if (!k.this.f1427f || k.this.j.e() || k.this.g) {
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else if ((k.this.z == 2 || ((k.this.z == 0 && f2 >= 1.0f) || ((k.this.z == 1 && f2 <= -1.0f) || ((k.this.A == 0 && f3 >= 1.0f) || (k.this.A == 1 && f3 <= -1.0f))))) && parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }

        @Override // glide.l_.a.a.c
        public void b(float f2, float f3, float f4) {
            if (k.this.M() < k.this.f1426e || f2 < 1.0f) {
                if (k.this.v != null) {
                    k.this.v.a(f2, f3, f4);
                }
                k.this.m.postScale(f2, f2, f3, f4);
                k.this.B();
            }
        }

        @Override // glide.l_.a.a.c
        public void c(float f2, float f3, float f4, float f5) {
            k kVar = k.this;
            kVar.y = new f(kVar.h.getContext());
            f fVar = k.this.y;
            k kVar2 = k.this;
            int I = kVar2.I(kVar2.h);
            k kVar3 = k.this;
            fVar.b(I, kVar3.H(kVar3.h), (int) f4, (int) f5);
            k.this.h.post(k.this.y);
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
            if (k.this.w == null || k.this.M() > k.H || motionEvent.getPointerCount() > k.J || motionEvent2.getPointerCount() > k.J) {
                return false;
            }
            return k.this.w.onFling(motionEvent, motionEvent2, f2, f3);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (k.this.u != null) {
                k.this.u.onLongClick(k.this.h);
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class c implements GestureDetector.OnDoubleTapListener {
        public c() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float M = k.this.M();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (M < k.this.K()) {
                    k kVar = k.this;
                    kVar.i0(kVar.K(), x, y, true);
                } else if (M >= k.this.K() && M < k.this.J()) {
                    k kVar2 = k.this;
                    kVar2.i0(kVar2.J(), x, y, true);
                } else {
                    k kVar3 = k.this;
                    kVar3.i0(kVar3.L(), x, y, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (k.this.t != null) {
                k.this.t.onClick(k.this.h);
            }
            RectF D = k.this.D();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (k.this.s != null) {
                k.this.s.a(k.this.h, x, y);
            }
            if (D == null) {
                return false;
            }
            if (!D.contains(x, y)) {
                if (k.this.r == null) {
                    return false;
                }
                k.this.r.a(k.this.h);
                return false;
            }
            float width = (x - D.left) / D.width();
            float height = (y - D.top) / D.height();
            if (k.this.q == null) {
                return true;
            }
            k.this.q.a(k.this.h, width, height);
            return true;
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class e implements Runnable {
        public final float a;
        public final float b;

        /* renamed from: c, reason: collision with root package name */
        public final long f1428c = System.currentTimeMillis();

        /* renamed from: d, reason: collision with root package name */
        public final float f1429d;

        /* renamed from: e, reason: collision with root package name */
        public final float f1430e;

        public e(float f2, float f3, float f4, float f5) {
            this.a = f4;
            this.b = f5;
            this.f1429d = f2;
            this.f1430e = f3;
        }

        public final float a() {
            return k.this.a.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f1428c)) * 1.0f) / k.this.b));
        }

        @Override // java.lang.Runnable
        public void run() {
            float a = a();
            float f2 = this.f1429d;
            k.this.E.b((f2 + ((this.f1430e - f2) * a)) / k.this.M(), this.a, this.b);
            if (a < 1.0f) {
                glide.l_.a.a.a.a(k.this.h, this);
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class f implements Runnable {
        public final OverScroller a;
        public int b;

        /* renamed from: c, reason: collision with root package name */
        public int f1432c;

        public f(Context context) {
            this.a = new OverScroller(context);
        }

        public void a() {
            this.a.forceFinished(true);
        }

        public void b(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF D = k.this.D();
            if (D == null) {
                return;
            }
            int round = Math.round(-D.left);
            float f2 = i;
            if (f2 < D.width()) {
                i6 = Math.round(D.width() - f2);
                i5 = 0;
            } else {
                i5 = round;
                i6 = i5;
            }
            int round2 = Math.round(-D.top);
            float f3 = i2;
            if (f3 < D.height()) {
                i8 = Math.round(D.height() - f3);
                i7 = 0;
            } else {
                i7 = round2;
                i8 = i7;
            }
            this.b = round;
            this.f1432c = round2;
            if (round == i6 && round2 == i8) {
                return;
            }
            this.a.fling(round, round2, i3, i4, i5, i6, i7, i8, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.a.isFinished() && this.a.computeScrollOffset()) {
                int currX = this.a.getCurrX();
                int currY = this.a.getCurrY();
                k.this.m.postTranslate(this.b - currX, this.f1432c - currY);
                k.this.B();
                this.b = currX;
                this.f1432c = currY;
                glide.l_.a.a.a.a(k.this.h, this);
            }
        }
    }

    public k(ImageView imageView) {
        this.h = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.B = 0.0f;
        this.j = new glide.l_.a.a.b(imageView.getContext(), this.E);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new b());
        this.i = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new c());
    }

    public final void A() {
        f fVar = this.y;
        if (fVar != null) {
            fVar.a();
            this.y = null;
        }
    }

    public final void B() {
        if (C()) {
            R(F());
        }
    }

    public final boolean C() {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        RectF E = E(F());
        if (E == null) {
            return false;
        }
        float height = E.height();
        float width = E.width();
        float H2 = H(this.h);
        float f7 = 0.0f;
        if (height <= H2) {
            int i = d.a[this.D.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    f5 = (H2 - height) / 2.0f;
                    f6 = E.top;
                } else {
                    f5 = H2 - height;
                    f6 = E.top;
                }
                f2 = f5 - f6;
            } else {
                f2 = -E.top;
            }
            this.A = 2;
        } else {
            float f8 = E.top;
            if (f8 > 0.0f) {
                this.A = 0;
                f2 = -f8;
            } else {
                float f9 = E.bottom;
                if (f9 < H2) {
                    this.A = 1;
                    f2 = H2 - f9;
                } else {
                    this.A = -1;
                    f2 = 0.0f;
                }
            }
        }
        float I2 = I(this.h);
        if (width <= I2) {
            int i2 = d.a[this.D.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f3 = (I2 - width) / 2.0f;
                    f4 = E.left;
                } else {
                    f3 = I2 - width;
                    f4 = E.left;
                }
                f7 = f3 - f4;
            } else {
                f7 = -E.left;
            }
            this.z = 2;
        } else {
            float f10 = E.left;
            if (f10 > 0.0f) {
                this.z = 0;
                f7 = -f10;
            } else {
                float f11 = E.right;
                if (f11 < I2) {
                    f7 = I2 - f11;
                    this.z = 1;
                } else {
                    this.z = -1;
                }
            }
        }
        this.m.postTranslate(f7, f2);
        return true;
    }

    public RectF D() {
        C();
        return E(F());
    }

    public final RectF E(Matrix matrix) {
        if (this.h.getDrawable() == null) {
            return null;
        }
        this.n.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
        matrix.mapRect(this.n);
        return this.n;
    }

    public final Matrix F() {
        this.l.set(this.k);
        this.l.postConcat(this.m);
        return this.l;
    }

    public Matrix G() {
        return this.l;
    }

    public final int H(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    public final int I(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    public float J() {
        return this.f1426e;
    }

    public float K() {
        return this.f1425d;
    }

    public float L() {
        return this.f1424c;
    }

    public float M() {
        return (float) Math.sqrt(((float) Math.pow(O(this.m, 0), 2.0d)) + ((float) Math.pow(O(this.m, 3), 2.0d)));
    }

    public ImageView.ScaleType N() {
        return this.D;
    }

    public final float O(Matrix matrix, int i) {
        matrix.getValues(this.o);
        return this.o[i];
    }

    public final void P() {
        this.m.reset();
        f0(this.B);
        R(F());
        C();
    }

    public void Q(boolean z) {
        this.f1427f = z;
    }

    public final void R(Matrix matrix) {
        RectF E;
        this.h.setImageMatrix(matrix);
        if (this.p == null || (E = E(matrix)) == null) {
            return;
        }
        this.p.a(E);
    }

    public void S(float f2) {
        l.a(this.f1424c, this.f1425d, f2);
        this.f1426e = f2;
    }

    public void T(float f2) {
        l.a(this.f1424c, f2, this.f1426e);
        this.f1425d = f2;
    }

    public void U(float f2) {
        l.a(f2, this.f1425d, this.f1426e);
        this.f1424c = f2;
    }

    public void V(View.OnClickListener onClickListener) {
        this.t = onClickListener;
    }

    public void W(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.i.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void X(View.OnLongClickListener onLongClickListener) {
        this.u = onLongClickListener;
    }

    public void Y(glide.l_.a.a.d dVar) {
        this.p = dVar;
    }

    public void Z(glide.l_.a.a.e eVar) {
        this.r = eVar;
    }

    public void a0(glide.l_.a.a.f fVar) {
        this.q = fVar;
    }

    public void b0(g gVar) {
        this.v = gVar;
    }

    public void c0(h hVar) {
        this.w = hVar;
    }

    public void d0(i iVar) {
        this.x = iVar;
    }

    public void e0(j jVar) {
        this.s = jVar;
    }

    public void f0(float f2) {
        this.m.postRotate(f2 % 360.0f);
        B();
    }

    public void g0(float f2) {
        this.m.setRotate(f2 % 360.0f);
        B();
    }

    public void h0(float f2) {
        j0(f2, false);
    }

    public void i0(float f2, float f3, float f4, boolean z) {
        if (f2 < this.f1424c || f2 > this.f1426e) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z) {
            this.h.post(new e(M(), f2, f3, f4));
        } else {
            this.m.setScale(f2, f2, f3, f4);
            B();
        }
    }

    public void j0(float f2, boolean z) {
        i0(f2, this.h.getRight() / 2, this.h.getBottom() / 2, z);
    }

    public void k0(float f2, float f3, float f4) {
        l.a(f2, f3, f4);
        this.f1424c = f2;
        this.f1425d = f3;
        this.f1426e = f4;
    }

    public void l0(ImageView.ScaleType scaleType) {
        if (!l.d(scaleType) || scaleType == this.D) {
            return;
        }
        this.D = scaleType;
        o0();
    }

    public void m0(int i) {
        this.b = i;
    }

    public void n0(boolean z) {
        this.C = z;
        o0();
    }

    public void o0() {
        if (this.C) {
            p0(this.h.getDrawable());
        } else {
            P();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        p0(this.h.getDrawable());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
        /*
            r10 = this;
            boolean r0 = r10.C
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lbe
            r0 = r11
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            boolean r0 = glide.l_.a.a.l.c(r0)
            if (r0 == 0) goto Lbe
            int r0 = r12.getAction()
            if (r0 == 0) goto L6e
            if (r0 == r2) goto L1b
            r3 = 3
            if (r0 == r3) goto L1b
            goto L7a
        L1b:
            float r0 = r10.M()
            float r3 = r10.f1424c
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L44
            android.graphics.RectF r0 = r10.D()
            if (r0 == 0) goto L7a
            glide.l_.a.a.k$e r9 = new glide.l_.a.a.k$e
            float r5 = r10.M()
            float r6 = r10.f1424c
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
            goto L6c
        L44:
            float r0 = r10.M()
            float r3 = r10.f1426e
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L7a
            android.graphics.RectF r0 = r10.D()
            if (r0 == 0) goto L7a
            glide.l_.a.a.k$e r9 = new glide.l_.a.a.k$e
            float r5 = r10.M()
            float r6 = r10.f1426e
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
        L6c:
            r11 = 1
            goto L7b
        L6e:
            android.view.ViewParent r11 = r11.getParent()
            if (r11 == 0) goto L77
            r11.requestDisallowInterceptTouchEvent(r2)
        L77:
            r10.A()
        L7a:
            r11 = 0
        L7b:
            glide.l_.a.a.b r0 = r10.j
            if (r0 == 0) goto Lb2
            boolean r11 = r0.e()
            glide.l_.a.a.b r0 = r10.j
            boolean r0 = r0.d()
            glide.l_.a.a.b r3 = r10.j
            boolean r3 = r3.f(r12)
            if (r11 != 0) goto L9b
            glide.l_.a.a.b r11 = r10.j
            boolean r11 = r11.e()
            if (r11 != 0) goto L9b
            r11 = 1
            goto L9c
        L9b:
            r11 = 0
        L9c:
            if (r0 != 0) goto La8
            glide.l_.a.a.b r0 = r10.j
            boolean r0 = r0.d()
            if (r0 != 0) goto La8
            r0 = 1
            goto La9
        La8:
            r0 = 0
        La9:
            if (r11 == 0) goto Lae
            if (r0 == 0) goto Lae
            r1 = 1
        Lae:
            r10.g = r1
            r1 = r3
            goto Lb3
        Lb2:
            r1 = r11
        Lb3:
            android.view.GestureDetector r11 = r10.i
            if (r11 == 0) goto Lbe
            boolean r11 = r11.onTouchEvent(r12)
            if (r11 == 0) goto Lbe
            r1 = 1
        Lbe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.l_.a.a.k.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public final void p0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        float I2 = I(this.h);
        float H2 = H(this.h);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.k.reset();
        float f2 = intrinsicWidth;
        float f3 = I2 / f2;
        float f4 = intrinsicHeight;
        float f5 = H2 / f4;
        ImageView.ScaleType scaleType = this.D;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.k.postTranslate((I2 - f2) / 2.0f, (H2 - f4) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float max = Math.max(f3, f5);
            this.k.postScale(max, max);
            this.k.postTranslate((I2 - (f2 * max)) / 2.0f, (H2 - (f4 * max)) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float min = Math.min(1.0f, Math.min(f3, f5));
            this.k.postScale(min, min);
            this.k.postTranslate((I2 - (f2 * min)) / 2.0f, (H2 - (f4 * min)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f2, f4);
            RectF rectF2 = new RectF(0.0f, 0.0f, I2, H2);
            if (((int) this.B) % 180 != 0) {
                rectF = new RectF(0.0f, 0.0f, f4, f2);
            }
            int i = d.a[this.D.ordinal()];
            if (i == 1) {
                this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i == 2) {
                this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
            } else if (i == 3) {
                this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
            } else if (i == 4) {
                this.k.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            }
        }
        P();
    }
}
