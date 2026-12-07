package com.yunke.view.switchButton;
public class SwitchButton extends android.view.View {
    public static final com.yunke.view.switchButton.SwitchButton$Companion L = None;
    private static final int M = 42;
    private static final int N = 150;
    private static final int O = 90;
    private android.graphics.Path A;
    private android.graphics.RectF B;
    private float C;
    private float D;
    private float E;
    private float F;
    private float G;
    private int H;
    private int I;
    private int J;
    private final kotlin.Lazy K;
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private boolean o;
    private boolean p;
    private boolean q;
    private float r;
    private com.yunke.view.switchButton.SwitchChangeListener s;
    private android.graphics.Paint t;
    private android.graphics.Paint u;
    private android.graphics.Paint v;
    private android.graphics.Paint w;
    private android.graphics.Paint x;
    private android.graphics.Path y;
    private android.graphics.Path z;

    static SwitchButton()
    {
        com.yunke.view.switchButton.SwitchButton.L = new com.yunke.view.switchButton.SwitchButton$Companion(0);
        return;
    }

    public SwitchButton(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public SwitchButton(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public SwitchButton(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        super(p2, p3, p4);
        super.a = -16777216;
        super.b = 14;
        super.c = 8;
        super.d = 16;
        super.e = -1;
        super.f = -1;
        super.g = -12303292;
        super.h = -16711936;
        super.i = -3355444;
        super.k = (super.j * 2);
        super.p = (super.o ^ 1);
        super.r = 1065353216;
        super.t = new android.graphics.Paint();
        super.u = new android.graphics.Paint();
        super.v = new android.graphics.Paint();
        super.w = new android.graphics.Paint();
        super.x = new android.graphics.Paint();
        super.y = new android.graphics.Path();
        super.z = new android.graphics.Path();
        super.A = new android.graphics.Path();
        super.B = new android.graphics.RectF();
        super.H = 300;
        super.K = kotlin.LazyKt.lazy(new com.yunke.view.switchButton.SwitchButton$a(super));
        super.k(p2, p3, p4);
        return;
    }

    public static synthetic void a(com.yunke.view.switchButton.SwitchButton p0, android.animation.ValueAnimator p1)
    {
        com.yunke.view.switchButton.SwitchButton.q(p0, p1);
        return;
    }

    private final int b()
    {
        int v0_0 = this.k;
        if (v0_0 <= this.m) {
            int v1_5 = this.m;
            if ((v0_0 + this.getThumbShadowSize()) <= v1_5) {
                v0_0 = v1_5;
            } else {
                v0_0 = this.k;
            }
        }
        if ((this.q) && (v0_0 < (this.k + this.getThumbShadowSize()))) {
            v0_0 = this.getThumbShadowSize();
        }
        return v0_0;
    }

    private final void c(android.util.AttributeSet p4)
    {
        android.content.res.TypedArray v4_1 = this.getContext().obtainStyledAttributes(p4, com.yunke.enterprise.R$styleable.SwitchButton);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "context.obtainStyledAttr…R.styleable.SwitchButton)");
        this.a = v4_1.getColor(com.yunke.enterprise.R$styleable.SwitchButton_thumbBgShadowColor, this.a);
        this.e = v4_1.getColor(com.yunke.enterprise.R$styleable.SwitchButton_thumbOnBgColor, this.e);
        this.f = v4_1.getColor(com.yunke.enterprise.R$styleable.SwitchButton_thumbOffBgColor, -1);
        this.g = v4_1.getColor(com.yunke.enterprise.R$styleable.SwitchButton_trackOffTransitBgColor, this.g);
        this.h = v4_1.getColor(com.yunke.enterprise.R$styleable.SwitchButton_trackOnBgColor, this.h);
        this.i = v4_1.getColor(com.yunke.enterprise.R$styleable.SwitchButton_trackOffBgColor, this.i);
        if (this.f == -1) {
            this.f = this.e;
        }
        this.j = v4_1.getDimensionPixelOffset(com.yunke.enterprise.R$styleable.SwitchButton_thumbRadius, 42);
        this.l = v4_1.getDimensionPixelOffset(com.yunke.enterprise.R$styleable.SwitchButton_trackWidth, 150);
        this.m = v4_1.getDimensionPixelOffset(com.yunke.enterprise.R$styleable.SwitchButton_trackHeight, 90);
        int v0_22 = v4_1.getDimensionPixelOffset(com.yunke.enterprise.R$styleable.SwitchButton_trackBgRadius, -1);
        this.n = v0_22;
        if (v0_22 == -1) {
            this.n = (this.m / 2);
        }
        this.setThumbAnimatorDuration(v4_1.getInt(com.yunke.enterprise.R$styleable.SwitchButton_thumbAnimatorDuration, this.getThumbAnimatorDuration()));
        this.k = (this.j * 2);
        this.c = v4_1.getInt(com.yunke.enterprise.R$styleable.SwitchButton_thumbShadowDx, this.c);
        this.b = v4_1.getInt(com.yunke.enterprise.R$styleable.SwitchButton_thumbShadowDy, this.b);
        this.d = v4_1.getInt(com.yunke.enterprise.R$styleable.SwitchButton_thumbShadowRadius, this.d);
        this.o = v4_1.getBoolean(com.yunke.enterprise.R$styleable.SwitchButton_isOpen, this.o);
        this.q = v4_1.getBoolean(com.yunke.enterprise.R$styleable.SwitchButton_isEnableThumbShadow, 1);
        this.p = (this.o ^ 1);
        v4_1.recycle();
        return;
    }

    private final void d()
    {
        if (!this.o) {
            this.setBgAlpha(0);
            this.r = 1065353216;
            this.setThumbOffsetParent(0);
            return;
        } else {
            this.setBgAlpha(255);
            this.r = 0;
            this.setThumbOffsetParent(1065353216);
            return;
        }
    }

    private final void f()
    {
        this.j();
        this.g();
        return;
    }

    private final void h()
    {
        this.getThumbOnBgPaint().setAntiAlias(1);
        this.getThumbOnBgPaint().setDither(1);
        android.graphics.Paint$Style v2 = android.graphics.Paint$Style.FILL;
        this.getThumbOnBgPaint().setStyle(v2);
        android.graphics.Paint$Join v3 = android.graphics.Paint$Join.ROUND;
        this.getThumbOnBgPaint().setStrokeJoin(v3);
        android.graphics.Paint$Cap v4 = android.graphics.Paint$Cap.ROUND;
        this.getThumbOnBgPaint().setStrokeCap(v4);
        this.getThumbOnBgPaint().setColor(this.e);
        this.getThumbOffBgPaint().setAntiAlias(1);
        this.getThumbOffBgPaint().setDither(1);
        this.getThumbOffBgPaint().setStyle(v2);
        this.getThumbOffBgPaint().setStrokeJoin(v3);
        this.getThumbOffBgPaint().setStrokeCap(v4);
        this.getThumbOffBgPaint().setColor(this.f);
        this.getThumbShadowPaint().setAntiAlias(1);
        this.getThumbShadowPaint().setDither(1);
        this.getThumbShadowPaint().setStyle(v2);
        this.getThumbShadowPaint().setStrokeJoin(v3);
        this.getThumbShadowPaint().setStrokeCap(v4);
        return;
    }

    private final int o(int p3, int p4)
    {
        int v0 = android.view.View$MeasureSpec.getMode(p3);
        int v3_2 = android.view.View$MeasureSpec.getSize(p3);
        if (v0 != 1073741824) {
            if (v0 != -2147483648) {
                return p4;
            } else {
                return kotlin.ranges.RangesKt.coerceAtMost(p4, v3_2);
            }
        } else {
            return v3_2;
        }
    }

    private static final void q(com.yunke.view.switchButton.SwitchButton p2, android.animation.ValueAnimator p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        p2.r = p3.getAnimatedFraction();
        float v0_7 = p3.getAnimatedValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7, "null cannot be cast to non-null type kotlin.Float");
        p2.setThumbOffsetParent(((Float) v0_7).floatValue());
        int v3_1 = p3.getAnimatedValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1, "null cannot be cast to non-null type kotlin.Float");
        p2.setBgAlpha(((int) (((Float) v3_1).floatValue() * ((float) 255))));
        p2.postInvalidate();
        return;
    }

    protected void e()
    {
        this.i();
        this.h();
        return;
    }

    protected void g()
    {
        int v0_1 = (((float) (this.getHeight() - this.k)) * 1056964608);
        if (this.q) {
            v0_1 -= ((float) (this.getThumbShadowSize() / 2));
        }
        this.setThumbOffCenterX(((((float) this.k) * 1056964608) + v0_1));
        this.setThumbOnCenterX(((((float) this.getWidth()) - v0_1) - (((float) this.k) * 1056964608)));
        this.setThumbCenterY((((float) this.getHeight()) * 1056964608));
        this.setThumbTotalOffset((((((float) this.getWidth()) - v0_1) - this.getThumbOffCenterX()) - (((float) this.k) * 1056964608)));
        this.setThumbShadowSize((this.k - (this.d * 3)));
        return;
    }

    public final float getAnimatedFraction()
    {
        return this.r;
    }

    protected int getBgAlpha()
    {
        return this.J;
    }

    protected android.animation.ValueAnimator getThumbAnimator()
    {
        return ((android.animation.ValueAnimator) this.K.getValue());
    }

    protected int getThumbAnimatorDuration()
    {
        return this.H;
    }

    public final int getThumbBgShadowColor()
    {
        return this.a;
    }

    protected float getThumbCenterY()
    {
        return this.E;
    }

    public final int getThumbOffBgColor()
    {
        return this.f;
    }

    protected android.graphics.Paint getThumbOffBgPaint()
    {
        return this.x;
    }

    protected float getThumbOffCenterX()
    {
        return this.C;
    }

    protected float getThumbOffsetParent()
    {
        return this.G;
    }

    public final int getThumbOnBgColor()
    {
        return this.e;
    }

    protected android.graphics.Paint getThumbOnBgPaint()
    {
        return this.w;
    }

    protected float getThumbOnCenterX()
    {
        return this.D;
    }

    protected android.graphics.Path getThumbPath()
    {
        return this.z;
    }

    public final int getThumbRadius()
    {
        return this.j;
    }

    public final int getThumbShadowDx()
    {
        return this.c;
    }

    public final int getThumbShadowDy()
    {
        return this.b;
    }

    protected android.graphics.Paint getThumbShadowPaint()
    {
        return this.v;
    }

    protected android.graphics.Path getThumbShadowPath()
    {
        return this.A;
    }

    public final int getThumbShadowRadius()
    {
        return this.d;
    }

    protected int getThumbShadowSize()
    {
        return this.I;
    }

    public final int getThumbSize()
    {
        return this.k;
    }

    protected float getThumbTotalOffset()
    {
        return this.F;
    }

    public final com.yunke.view.switchButton.SwitchChangeListener getToggleListener()
    {
        return this.s;
    }

    public final int getTrackBgRadius()
    {
        return this.n;
    }

    public final int getTrackHeight()
    {
        return this.m;
    }

    public final int getTrackOffBgColor()
    {
        return this.i;
    }

    protected android.graphics.Paint getTrackOffPaint()
    {
        return this.u;
    }

    public final int getTrackOffTransitBgColor()
    {
        return this.g;
    }

    public final int getTrackOnBgColor()
    {
        return this.h;
    }

    protected android.graphics.Paint getTrackOnPaint()
    {
        return this.t;
    }

    protected android.graphics.Path getTrackPath()
    {
        return this.y;
    }

    protected android.graphics.RectF getTrackRectF()
    {
        return this.B;
    }

    public final int getTrackWidth()
    {
        return this.l;
    }

    protected void i()
    {
        int v1_0 = android.graphics.Paint$Style.FILL;
        this.getTrackOnPaint().setStyle(v1_0);
        android.graphics.Paint$Join v2 = android.graphics.Paint$Join.ROUND;
        this.getTrackOnPaint().setStrokeJoin(v2);
        android.graphics.Paint$Cap v3 = android.graphics.Paint$Cap.ROUND;
        this.getTrackOnPaint().setStrokeCap(v3);
        this.getTrackOnPaint().setColor(this.h);
        this.getTrackOnPaint().setAntiAlias(1);
        this.getTrackOnPaint().setDither(1);
        this.getTrackOffPaint().setStyle(v1_0);
        this.getTrackOffPaint().setStrokeJoin(v2);
        this.getTrackOffPaint().setStrokeCap(v3);
        this.getTrackOffPaint().setColor(this.i);
        this.getTrackOffPaint().setAntiAlias(1);
        this.getTrackOffPaint().setDither(1);
        return;
    }

    protected void j()
    {
        this.getTrackPath().reset();
        this.getTrackRectF().left = ((((float) this.getWidth()) - ((float) this.l)) / ((float) 2));
        this.getTrackRectF().right = (this.getTrackRectF().left + ((float) this.l));
        this.getTrackRectF().top = ((((float) this.getHeight()) - ((float) this.m)) / ((float) 2));
        this.getTrackRectF().bottom = (this.getTrackRectF().top + ((float) this.m));
        float v2_4 = this.n;
        this.getTrackPath().addRoundRect(this.getTrackRectF(), ((float) v2_4), ((float) v2_4), android.graphics.Path$Direction.CW);
        return;
    }

    protected void k(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        this.setLayerType(1, 0);
        this.c(p2);
        this.d();
        this.e();
        return;
    }

    public final boolean l()
    {
        return this.q;
    }

    public final boolean m()
    {
        return this.o;
    }

    public final boolean n()
    {
        return this.p;
    }

    protected void onDraw(android.graphics.Canvas p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "canvas");
        super.onDraw(p4);
        p4.setDrawFilter(new android.graphics.PaintFlagsDrawFilter(0, 3));
        this.t(p4);
        this.s(p4);
        this.r(p4);
        return;
    }

    protected void onMeasure(int p3, int p4)
    {
        this.setMeasuredDimension(this.o(p3, this.l), this.o(p4, this.b()));
        return;
    }

    protected void onSizeChanged(int p1, int p2, int p3, int p4)
    {
        super.onSizeChanged(p1, p2, p3, p4);
        this.f();
        return;
    }

    public boolean onTouchEvent(android.view.MotionEvent p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "event");
        if ((this.getThumbOffsetParent() == 0) || (this.getThumbOffsetParent() == 1065353216)) {
            com.yunke.view.switchButton.SwitchChangeListener v0_2 = p4.getAction();
            if (v0_2 != null) {
                if ((v0_2 == 1) && (this.w((this.o ^ 1)))) {
                    com.yunke.view.switchButton.SwitchChangeListener v0_6 = this.s;
                    if (v0_6 != null) {
                        v0_6.a(this.o, this);
                    }
                    this.callOnClick();
                }
                return super.onTouchEvent(p4);
            }
        }
        return 1;
    }

    protected android.animation.ValueAnimator p()
    {
        android.animation.ValueAnimator v0_1 = new float[2];
        v0_1 = {0, 1065353216};
        android.animation.ValueAnimator v0_2 = android.animation.ValueAnimator.ofFloat(v0_1);
        v0_2.setDuration(((long) this.getThumbAnimatorDuration()));
        v0_2.addUpdateListener(new com.yunke.view.switchButton.a(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "valueAnimator");
        return v0_2;
    }

    protected void r(android.graphics.Canvas p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "canvas");
        this.getThumbPath().reset();
        this.getThumbPath().addCircle((this.getThumbOffCenterX() + (this.getThumbOffsetParent() * this.getThumbTotalOffset())), this.getThumbCenterY(), (((float) this.k) * 1056964608), android.graphics.Path$Direction.CW);
        p6.save();
        p6.drawPath(this.getThumbPath(), this.getThumbOffBgPaint());
        this.getThumbOnBgPaint().setAlpha(this.getBgAlpha());
        p6.drawPath(this.getThumbPath(), this.getThumbOnBgPaint());
        p6.restore();
        return;
    }

    protected void s(android.graphics.Canvas p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "canvas");
        if (this.q) {
            android.graphics.Paint v1_3;
            this.getThumbShadowPath().reset();
            android.graphics.Path v0_1 = (this.r * ((float) 255));
            if (!this.p) {
                v1_3 = (- ((float) this.c));
            } else {
                v1_3 = ((float) this.c);
            }
            float v2_1 = (this.getThumbOffCenterX() + (this.getThumbOffsetParent() * this.getThumbTotalOffset()));
            this.getThumbShadowPaint().setAlpha(((int) v0_1));
            this.getThumbShadowPaint().setShadowLayer(((float) this.d), v1_3, ((float) this.b), this.a);
            this.getThumbShadowPath().addCircle(v2_1, this.getThumbCenterY(), (((float) this.getThumbShadowSize()) * 1056964608), android.graphics.Path$Direction.CW);
            p7.save();
            p7.drawPath(this.getThumbShadowPath(), this.getThumbShadowPaint());
            p7.restore();
            return;
        } else {
            return;
        }
    }

    public final void setAnimatedFraction(float p1)
    {
        this.r = p1;
        return;
    }

    protected void setBgAlpha(int p1)
    {
        this.J = p1;
        return;
    }

    public final void setChecked(boolean p1)
    {
        this.w(p1);
        return;
    }

    public final void setEnableThumbShadow(boolean p1)
    {
        this.q = p1;
        return;
    }

    public final void setOpened(boolean p1)
    {
        this.o = p1;
        return;
    }

    public final void setOpenedLast(boolean p1)
    {
        this.p = p1;
        return;
    }

    protected void setThumbAnimatorDuration(int p1)
    {
        this.H = p1;
        return;
    }

    public final void setThumbBgShadowColor(int p1)
    {
        this.a = p1;
        return;
    }

    protected void setThumbCenterY(float p1)
    {
        this.E = p1;
        return;
    }

    public final void setThumbOffBgColor(int p1)
    {
        this.f = p1;
        return;
    }

    protected void setThumbOffBgPaint(android.graphics.Paint p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.x = p2;
        return;
    }

    protected void setThumbOffCenterX(float p1)
    {
        this.C = p1;
        return;
    }

    protected void setThumbOffsetParent(float p1)
    {
        this.G = p1;
        return;
    }

    public final void setThumbOnBgColor(int p1)
    {
        this.e = p1;
        return;
    }

    protected void setThumbOnBgPaint(android.graphics.Paint p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.w = p2;
        return;
    }

    protected void setThumbOnCenterX(float p1)
    {
        this.D = p1;
        return;
    }

    protected void setThumbPath(android.graphics.Path p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.z = p2;
        return;
    }

    public final void setThumbRadius(int p1)
    {
        this.j = p1;
        return;
    }

    public final void setThumbShadowDx(int p1)
    {
        this.c = p1;
        return;
    }

    public final void setThumbShadowDy(int p1)
    {
        this.b = p1;
        return;
    }

    protected void setThumbShadowPaint(android.graphics.Paint p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.v = p2;
        return;
    }

    protected void setThumbShadowPath(android.graphics.Path p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.A = p2;
        return;
    }

    public final void setThumbShadowRadius(int p1)
    {
        this.d = p1;
        return;
    }

    protected void setThumbShadowSize(int p1)
    {
        this.I = p1;
        return;
    }

    public final void setThumbSize(int p1)
    {
        this.k = p1;
        return;
    }

    protected void setThumbTotalOffset(float p1)
    {
        this.F = p1;
        return;
    }

    public final void setToggleListener(com.yunke.view.switchButton.SwitchChangeListener p1)
    {
        this.s = p1;
        return;
    }

    public final void setTrackBgRadius(int p1)
    {
        this.n = p1;
        return;
    }

    public final void setTrackHeight(int p1)
    {
        this.m = p1;
        return;
    }

    public final void setTrackOffBgColor(int p1)
    {
        this.i = p1;
        return;
    }

    protected void setTrackOffPaint(android.graphics.Paint p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.u = p2;
        return;
    }

    public final void setTrackOffTransitBgColor(int p1)
    {
        this.g = p1;
        return;
    }

    public final void setTrackOnBgColor(int p1)
    {
        this.h = p1;
        return;
    }

    protected void setTrackOnPaint(android.graphics.Paint p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.t = p2;
        return;
    }

    protected void setTrackPath(android.graphics.Path p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.y = p2;
        return;
    }

    protected void setTrackRectF(android.graphics.RectF p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.B = p2;
        return;
    }

    public final void setTrackWidth(int p1)
    {
        this.l = p1;
        return;
    }

    protected void t(android.graphics.Canvas p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "canvas");
        p3.save();
        p3.drawPath(this.getTrackPath(), this.getTrackOffPaint());
        this.getTrackOnPaint().setAlpha(this.getBgAlpha());
        p3.drawPath(this.getTrackPath(), this.getTrackOnPaint());
        p3.restore();
        return;
    }

    public final com.yunke.view.switchButton.SwitchButton u(com.yunke.view.switchButton.SwitchChangeListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.s = p2;
        return this;
    }

    protected void v()
    {
        if (this.p) {
            android.animation.ValueAnimator v1_1 = this.getThumbAnimator();
            android.animation.ValueAnimator v0_3 = new float[2];
            v0_3 = {1065353216, 0};
            v1_1.setFloatValues(v0_3);
        } else {
            android.animation.ValueAnimator v1_2 = this.getThumbAnimator();
            android.animation.ValueAnimator v0_1 = new float[2];
            v0_1 = {0, 1065353216};
            v1_2.setFloatValues(v0_1);
        }
        this.getThumbAnimator().start();
        return;
    }

    public boolean w(boolean p2)
    {
        boolean v0 = this.o;
        if (v0 != p2) {
            this.p = v0;
            this.o = p2;
            this.v();
            return 1;
        } else {
            return 0;
        }
    }
}
