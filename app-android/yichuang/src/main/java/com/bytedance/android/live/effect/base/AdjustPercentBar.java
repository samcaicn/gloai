package com.bytedance.android.live.effect.base;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.ViewCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class AdjustPercentBar extends View {
    static Drawable K;
    static Drawable L;
    int A;
    String B;
    float C;
    boolean D;
    boolean E;
    Context F;
    boolean G;
    Rect H;
    boolean I;
    boolean J;
    boolean M;
    ValueAnimator N;
    boolean O;
    private b P;
    private String Q;
    private int R;
    private float S;
    private float T;
    private float U;
    private float V;
    private float W;

    /* renamed from: a, reason: collision with root package name */
    int f3817a;
    private int aa;
    private int ab;
    private int ac;
    private int ad;
    private int ae;
    private int af;
    private Runnable ag;
    private int ah;
    private boolean ai;
    private String aj;
    private ValueAnimator ak;
    private float al;
    private Handler am;
    private Runnable an;

    /* renamed from: b, reason: collision with root package name */
    int f3818b;

    /* renamed from: c, reason: collision with root package name */
    int f3819c;
    int d;
    int e;
    int f;
    int g;
    int h;
    int i;
    int j;
    int k;
    int l;
    int m;
    int n;
    int o;
    float p;
    int q;
    int r;
    int s;
    Paint t;
    Paint u;
    Paint v;
    Paint w;
    Paint x;
    Paint y;
    int z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a();

        void a(int i);

        void b(int i);
    }

    public AdjustPercentBar(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AdjustPercentBar(android.content.Context r4, android.util.AttributeSet r5, int r6) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.util.AttributeSet r5 = (android.util.AttributeSet) r5
            r3.<init>(r4, r5, r6)
            r6 = 1082130432(0x40800000, float:4.0)
            int r6 = com.bytedance.android.live.core.utils.an.a(r6)
            r3.f3819c = r6
            r6 = 1091567616(0x41100000, float:9.0)
            int r6 = com.bytedance.android.live.core.utils.an.a(r6)
            r3.d = r6
            r6 = 1073741824(0x40000000, float:2.0)
            int r6 = com.bytedance.android.live.core.utils.an.a(r6)
            r3.e = r6
            r6 = 1092616192(0x41200000, float:10.0)
            int r6 = com.bytedance.android.live.core.utils.an.a(r6)
            r3.f = r6
            r6 = 1
            r3.g = r6
            int r0 = r3.e
            r3.s = r0
            r3.E = r6
            r0 = 0
            r3.G = r0
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r3.H = r1
            r1 = 0
            r3.Q = r1
            r3.R = r0
            r2 = 0
            r3.S = r2
            r3.T = r2
            r3.U = r2
            r3.V = r2
            r2 = 1109393408(0x42200000, float:40.0)
            int r2 = com.bytedance.android.live.core.utils.an.a(r2)
            float r2 = (float) r2
            r3.W = r2
            r3.I = r6
            r3.J = r0
            r3.O = r6
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r3.af = r6
            com.bytedance.android.live.effect.base.AdjustPercentBar$a r6 = new com.bytedance.android.live.effect.base.AdjustPercentBar$a
            r6.<init>()
            r3.ag = r6
            r3.ah = r0
            r6 = 1036831949(0x3dcccccd, float:0.1)
            r3.al = r6
            android.os.Handler r6 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r6.<init>(r0)
            r3.am = r6
            com.bytedance.android.live.effect.base.AdjustPercentBar$1 r6 = new com.bytedance.android.live.effect.base.AdjustPercentBar$1
            r6.<init>()
            r3.an = r6
            r3.a(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.base.AdjustPercentBar.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void a(Context context, AttributeSet attributeSet) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        AttributeSet attributeSet2 = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite");
        this.F = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        if (attributeSet2 == null) {
            return;
        }
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet2, R.styleable.AdjustPercentBar);
        String string = obtainStyledAttributes.getString(ZeusTransformUtils.mapRes(R.styleable.AdjustPercentBar_ttlive_effect_text, "styleable", "AdjustPercentBar_ttlive_effect_text"));
        if (string == null) {
            string = "";
        }
        this.Q = string;
        this.R = obtainStyledAttributes.getColor(ZeusTransformUtils.mapRes(R.styleable.AdjustPercentBar_ttlive_effect_textColor, "styleable", "AdjustPercentBar_ttlive_effect_textColor"), ViewCompat.MEASURED_STATE_MASK);
        this.T = obtainStyledAttributes.getDimension(ZeusTransformUtils.mapRes(R.styleable.AdjustPercentBar_ttlive_effect_textSize, "styleable", "AdjustPercentBar_ttlive_effect_textSize"), an.a(14.0f));
        this.S = obtainStyledAttributes.getDimension(ZeusTransformUtils.mapRes(R.styleable.AdjustPercentBar_ttlive_effect_textPadding, "styleable", "AdjustPercentBar_ttlive_effect_textPadding"), 0.0f);
        this.W = obtainStyledAttributes.getDimension(ZeusTransformUtils.mapRes(R.styleable.AdjustPercentBar_ttlive_effect_bar_padding, "styleable", "AdjustPercentBar_ttlive_effect_bar_padding"), an.a(40.0f));
        this.U = obtainStyledAttributes.getDimension(ZeusTransformUtils.mapRes(R.styleable.AdjustPercentBar_ttlive_effect_sliderRadius, "styleable", "AdjustPercentBar_ttlive_effect_sliderRadius"), this.d);
        this.V = obtainStyledAttributes.getDimension(ZeusTransformUtils.mapRes(R.styleable.AdjustPercentBar_ttlive_effect_lineWidth, "styleable", "AdjustPercentBar_ttlive_effect_lineWidth"), this.f3819c);
        this.aa = obtainStyledAttributes.getInt(ZeusTransformUtils.mapRes(R.styleable.AdjustPercentBar_ttlive_effect_step, "styleable", "AdjustPercentBar_ttlive_effect_step"), this.g);
        this.r = obtainStyledAttributes.getColor(ZeusTransformUtils.mapRes(R.styleable.AdjustPercentBar_ttlive_effect_followTextColor, "styleable", "AdjustPercentBar_ttlive_effect_followTextColor"), -1);
        obtainStyledAttributes.recycle();
        setLayerType(1, null);
        this.h = -1;
        this.i = 1040187391;
        this.j = ViewCompat.MEASURED_STATE_MASK;
        this.k = -1291902464;
        this.l = 1073741824;
        this.m = an.b(ZeusTransformUtils.mapRes(R.color.transparent, "color", "transparent"));
        this.q = an.a("#ff4e33", -1);
        Paint paint = new Paint();
        this.t = paint;
        paint.setStyle(Paint.Style.FILL);
        this.t.setStrokeWidth(this.V);
        this.t.setStrokeCap(Paint.Cap.ROUND);
        this.t.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.u = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.u.setStrokeWidth(this.V);
        this.u.setStrokeCap(Paint.Cap.ROUND);
        this.u.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.v = paint3;
        paint3.setStyle(Paint.Style.FILL);
        this.v.setAntiAlias(true);
        Paint paint4 = new Paint();
        this.w = paint4;
        paint4.setStyle(Paint.Style.FILL);
        this.w.setAntiAlias(true);
        Paint paint5 = new Paint();
        this.x = paint5;
        paint5.setTextSize(this.T);
        this.x.setAntiAlias(true);
        Paint paint6 = new Paint();
        this.y = paint6;
        paint6.setTextSize(this.T);
        this.y.setAntiAlias(true);
        a(false, true);
    }

    public void a(boolean z, boolean z2) {
        this.t.setColor(z ? this.j : this.h);
        if (z2) {
            this.t.setShadowLayer(an.a(z ? 0.0f : 1.0f), 0.0f, 0.0f, z ? this.m : this.l);
        }
        this.u.setColor(z ? this.k : this.i);
        if (z2) {
            this.u.setShadowLayer(an.a(z ? 0.0f : 1.0f), 0.0f, 0.0f, z ? this.m : this.l);
        }
        this.v.setColor(z ? this.j : this.q);
        if (z2) {
            this.v.setShadowLayer(an.a(z ? 0.0f : 3.0f), 0.0f, 0.0f, z ? this.m : this.l);
        }
        this.w.setColor(z ? this.j : this.h);
        this.x.setColor(this.r);
        this.y.setColor(z ? this.j : this.h);
        setTextAlpha(this.ah);
        this.M = z;
        if (z && L == null) {
            L = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_effect_bg_progress_drawable, "drawable", "ttlive_effect_bg_progress_drawable"));
        }
        if (!this.M && K == null) {
            K = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_effect_bg_progress_drawable, "drawable", "ttlive_effect_bg_progress_drawable"));
        }
        invalidate();
    }

    public void setDefaultCircleConfig(int i) {
        Paint paint = this.w;
        if (paint != null) {
            paint.setColor(an.b(i));
        }
    }

    public void setDefaultCircleRadius(int i) {
        this.s = i;
    }

    public void setTextInCenter(boolean z) {
        this.J = z;
    }

    public void a(int i, int i2, int i3, boolean z) {
        a(i, i2, i3, null, z);
    }

    public void a(int i, int i2, int i3, String str, boolean z) {
        this.ac = i;
        this.ad = i2;
        if (i3 <= i && i3 >= i2) {
            this.ae = i3;
        } else {
            this.ae = i;
        }
        this.ab = i - i2;
        this.I = z;
        if (this.f3817a > 0 && this.f3818b > 0) {
            a();
        }
        invalidate();
        this.aj = str;
        ValueAnimator valueAnimator = this.ak;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.ak = null;
        }
        this.al = 0.0f;
    }

    public int getMaxPercent() {
        return this.ac;
    }

    public int getMinPercent() {
        return this.ad;
    }

    void a() {
        this.n = this.f3817a / 2;
        this.o = an.a(32.0f);
        this.p = (this.f3817a - (this.W * 2.0f)) / this.ab;
        this.G = true;
        invalidate();
    }

    public void a(int i, int i2, int i3) {
        this.h = i;
        this.i = i2;
        this.q = i3;
        a(false, false);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        String str;
        super.onDraw(canvas);
        if (this.G) {
            int i = this.z;
            int i2 = this.ad;
            float f = this.W;
            float f2 = this.p;
            float f3 = ((i - i2) * f2) + f;
            float f4 = ((this.ae - i2) * f2) + f;
            int i3 = this.o;
            canvas.drawLine(f, i3, this.f3817a - f, i3, this.u);
            if (this.I) {
                float f5 = this.W;
                int i4 = this.o;
                canvas.drawLine(f5, i4, f3, i4, this.t);
            } else {
                int i5 = this.o;
                canvas.drawLine(f3, i5, f4, i5, this.t);
            }
            int i6 = 255;
            this.v.setAlpha(255);
            this.w.setAlpha(255);
            this.y.setAlpha(255);
            this.x.setAlpha(255);
            canvas.drawCircle(f3, this.o, this.U, this.v);
            int i7 = this.ae;
            if (i7 >= this.ad && i7 <= this.ac && b()) {
                canvas.drawCircle(f4, this.o, this.s, this.w);
            }
            int i8 = this.af;
            if (i8 == Integer.MIN_VALUE) {
                i8 = this.z;
            }
            if (this.al == 0.0f) {
                str = String.valueOf(i8);
            } else {
                str = this.aj;
                if (str == null) {
                    str = "";
                }
            }
            if (TextUtils.isEmpty(this.Q) || TextUtils.isEmpty(str)) {
                this.B = str;
            } else {
                this.B = this.Q + " " + str;
            }
            if (TextUtils.isEmpty(this.B)) {
                return;
            }
            Paint paint = this.J ? this.y : this.x;
            Paint paint2 = this.x;
            String str2 = this.B;
            paint2.getTextBounds(str2, 0, str2.length(), this.H);
            int width = this.H.width();
            int a2 = an.a(14.0f);
            int i9 = this.J ? this.n : (int) f3;
            int a3 = (i9 - (width / 2)) - an.a(1.0f);
            int i10 = (int) ((this.o - a2) - this.S);
            Drawable drawable = this.M ? L : K;
            if (!this.J && drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int max = Math.max(width, intrinsicWidth);
                float f6 = this.al;
                if (f6 == 1.0f) {
                    i6 = this.ah;
                    max += intrinsicWidth;
                } else if (f6 > 0.0f) {
                    max = (int) (((int) (((max - intrinsicWidth) * f6) + r12)) + (intrinsicWidth * f6));
                } else {
                    i6 = this.ah;
                }
                float a4 = this.o - an.a(57.0f);
                drawable.setAlpha(i6);
                drawable.setBounds(0, 0, max, drawable.getIntrinsicHeight());
                canvas.save();
                canvas.translate(i9 - (max / 2.0f), a4);
                drawable.draw(canvas);
                canvas.restore();
            }
            float f7 = this.al;
            if (f7 > 0.0f && f7 < 1.0f) {
                int alpha = paint.getAlpha();
                paint.setAlpha((int) (this.al * 255.0f));
                canvas.drawText(this.B, a3, i10, paint);
                paint.setAlpha(alpha);
                return;
            }
            canvas.drawText(this.B, a3, i10, paint);
        }
    }

    boolean b() {
        return (this.ad == 0 && this.ae == 0) ? false : true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        b bVar;
        if (!this.E) {
            return true;
        }
        if (motionEvent.getAction() == 0 && (motionEvent.getX() < this.W - this.f || motionEvent.getX() > an.b() - (this.W - this.f))) {
            return false;
        }
        if (motionEvent.getAction() == 0 && Math.abs(motionEvent.getY() - this.o) > this.f3818b - this.o) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            c();
            this.A = this.z;
            this.D = !a(motionEvent.getX(), motionEvent.getY());
            float x = motionEvent.getX();
            this.C = x;
            int a2 = a((int) ((x - this.W) / this.p));
            if (this.z != a2) {
                this.z = a2;
                this.A = a2;
                b bVar2 = this.P;
                if (bVar2 != null) {
                    bVar2.a(a2);
                }
                invalidate();
            }
        } else if (action == 1) {
            float x2 = motionEvent.getX();
            if (this.D && Math.abs(x2 - this.C) <= an.a(3.0f)) {
                int a3 = a((int) ((x2 - this.W) / this.p));
                b bVar3 = this.P;
                if (bVar3 != null) {
                    this.z = a3;
                    bVar3.a(a3);
                    this.P.b(a3);
                }
                a(this.z, a3);
            } else {
                b bVar4 = this.P;
                if (bVar4 != null) {
                    bVar4.b(this.z);
                }
            }
        } else if (action == 2) {
            c();
            int a4 = a((this.A - this.ad) + ((int) ((motionEvent.getX() - this.C) / this.p)));
            b bVar5 = this.P;
            if (bVar5 != null && this.z != a4) {
                this.z = a4;
                bVar5.a(a4);
            }
            invalidate();
        } else if (action == 3 && (bVar = this.P) != null) {
            bVar.b(this.z);
        }
        b bVar6 = this.P;
        if (bVar6 != null) {
            bVar6.a();
        }
        return true;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f3818b == getMeasuredHeight() && this.f3817a == getMeasuredWidth()) {
            return;
        }
        this.f3817a = getMeasuredWidth();
        this.f3818b = getMeasuredHeight();
        a();
    }

    void a(final int i, final int i2) {
        this.E = false;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setTarget(this);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.live.effect.base.AdjustPercentBar.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
                AdjustPercentBar.this.z = (int) (i + ((i2 - r1) * floatValue));
                AdjustPercentBar.this.invalidate();
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.live.effect.base.AdjustPercentBar.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                AdjustPercentBar.this.E = true;
                super.onAnimationEnd(animator);
            }
        });
        ofFloat.setDuration(50L);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.start();
    }

    public void setPercent(int i) {
        this.z = i;
        invalidate();
    }

    public int getPercent() {
        return this.z;
    }

    int a(int i) {
        int i2;
        if (this.aa > 1) {
            i = b(i);
        }
        if (i > this.ab) {
            i2 = this.ac;
        } else if (i <= 0) {
            i2 = this.ad;
        } else {
            i2 = i + this.ad;
        }
        if (!b()) {
            return i2;
        }
        int i3 = this.ae;
        return (i2 < i3 + (-2) || i2 > i3 + 2) ? i2 : i3;
    }

    boolean a(float f, float f2) {
        return ((double) Math.abs(f - (this.W + (((float) (this.z - this.ad)) * this.p)))) <= ((double) this.d) * 2.5d && ((double) Math.abs(f2 - ((float) this.o))) <= ((double) this.d) * 2.5d;
    }

    int b(int i) {
        int i2;
        int i3 = this.aa;
        if (i % i3 >= i3 / 2.0f) {
            i2 = (i / i3) + 1;
        } else {
            i2 = i / i3;
        }
        return i2 * i3;
    }

    public void setOnLevelChangeListener(b bVar) {
        this.P = new b(this, (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite")) { // from class: com.bytedance.android.live.effect.base.AdjustPercentBar.4

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f3825a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ AdjustPercentBar f3826b;

            {
                b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(r4, b.class, "com.byted.broadcast.lite");
                this.f3826b = this;
                this.f3825a = bVar2;
            }

            @Override // com.bytedance.android.live.effect.base.AdjustPercentBar.b
            public void a(int i) {
                this.f3826b.am.removeCallbacks(this.f3826b.an);
                if (this.f3826b.aj == null || i != this.f3826b.ae) {
                    if (this.f3826b.ak != null) {
                        this.f3826b.ak.cancel();
                        this.f3826b.ak = null;
                    }
                } else {
                    this.f3826b.am.postDelayed(this.f3826b.an, 100L);
                }
                this.f3825a.a(i);
            }

            @Override // com.bytedance.android.live.effect.base.AdjustPercentBar.b
            public void b(int i) {
                this.f3825a.b(i);
            }

            @Override // com.bytedance.android.live.effect.base.AdjustPercentBar.b
            public void a() {
                this.f3825a.a();
            }
        };
    }

    @Override // android.view.View
    public void buildDrawingCache(boolean z) {
        if (Build.VERSION.SDK_INT >= 23 || getWidth() * getHeight() * 4 < 838860800) {
            super.buildDrawingCache(z);
        }
    }

    @Override // android.view.View
    public void buildDrawingCache() {
        if (Build.VERSION.SDK_INT >= 23 || getWidth() * getHeight() * 4 < 838860800) {
            super.buildDrawingCache();
        }
    }

    public void setLevelAdjustBarTitle(String str) {
        this.Q = str;
    }

    void c() {
        removeCallbacks(this.ag);
        if (this.O || TextUtils.isEmpty(this.B)) {
            return;
        }
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.N.cancel();
        }
        this.y.setShadowLayer(an.a(this.M ? 0.0f : 3.0f), 0.0f, 0.0f, this.l);
        setTextAlpha(255);
        this.O = true;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextAlpha(int i) {
        this.ah = i;
        this.y.setAlpha(i);
        this.x.setAlpha(i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AdjustPercentBar.this.O) {
                if (AdjustPercentBar.this.N != null) {
                    AdjustPercentBar.this.N.removeAllListeners();
                    AdjustPercentBar.this.N.cancel();
                }
                AdjustPercentBar.this.y.setShadowLayer(0.0f, 0.0f, 0.0f, AdjustPercentBar.this.l);
                AdjustPercentBar.this.N = ValueAnimator.ofFloat(1.0f);
                AdjustPercentBar.this.N.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.live.effect.base.AdjustPercentBar.a.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        AdjustPercentBar.this.setTextAlpha((int) ((1.0f - ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue()) * 255.0f));
                        AdjustPercentBar.this.invalidate();
                    }
                });
                AdjustPercentBar.this.N.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.live.effect.base.AdjustPercentBar.a.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                    }
                });
                AdjustPercentBar.this.N.setDuration(300L);
                AdjustPercentBar.this.N.start();
                AdjustPercentBar.this.O = false;
            }
        }
    }

    public void setIsTwoWayMode(boolean z) {
        this.ai = z;
    }
}
