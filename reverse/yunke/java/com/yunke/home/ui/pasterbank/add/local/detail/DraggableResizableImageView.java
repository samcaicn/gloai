package com.yunke.home.ui.pasterbank.add.local.detail;
public final class DraggableResizableImageView extends android.view.View {
    public final android.graphics.Paint a;
    public final android.graphics.Paint b;
    public android.graphics.RectF c;
    public android.graphics.Bitmap d;
    public android.view.ScaleGestureDetector e;
    public float f;
    public boolean g;
    public float h;
    public float i;
    public boolean j;
    public int k;
    public boolean l;
    public boolean m;
    public float n;
    public float o;

    public DraggableResizableImageView(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        this(p3, 0, 2, 0);
        return;
    }

    public DraggableResizableImageView(android.content.Context p4, android.util.AttributeSet p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        super(p4, p5);
        float v5_10 = new android.graphics.Paint();
        v5_10.setAntiAlias(1);
        super.a = v5_10;
        float v5_12 = new android.graphics.Paint();
        v5_12.setColor(-1);
        v5_12.setStyle(android.graphics.Paint$Style.STROKE);
        v5_12.setStrokeWidth(1084227584);
        super.b = v5_12;
        super.c = new android.graphics.RectF();
        super.e = new android.view.ScaleGestureDetector(p4, new com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView$a(super));
        super.f = 1065353216;
        super.k = -1;
        super.l = 1;
        super.n = 1120403456;
        super.o = 1120403456;
        float v4_2 = p4.getResources().getDisplayMetrics();
        super.c.set(0, 0, ((float) v4_2.widthPixels), ((float) v4_2.heightPixels));
        return;
    }

    public synthetic DraggableResizableImageView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static final synthetic void a(com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView p0)
    {
        p0.f();
        return;
    }

    public static final synthetic android.graphics.RectF b(com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView p0)
    {
        return p0.c;
    }

    public static final synthetic float c(com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView p0)
    {
        return p0.f;
    }

    public static final synthetic void d(com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView p0, android.graphics.Bitmap p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void e(com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView p0, float p1)
    {
        p0.f = p1;
        return;
    }

    public final void f()
    {
        android.graphics.RectF v0_0 = this.c;
        float v1_0 = v0_0.left;
        if (v1_0 < 0) {
            v0_0.right = (v0_0.right - v1_0);
            v0_0.left = 0;
        }
        float v1_11 = v0_0.top;
        if (v1_11 < 0) {
            v0_0.bottom = (v0_0.bottom - v1_11);
            v0_0.top = 0;
        }
        if (v0_0.right > ((float) this.getWidth())) {
            android.graphics.RectF v0_3 = this.c;
            v0_3.left = (v0_3.left - (v0_3.right - ((float) this.getWidth())));
            this.c.right = ((float) this.getWidth());
        }
        if (this.c.bottom > ((float) this.getHeight())) {
            android.graphics.RectF v0_8 = this.c;
            v0_8.top = (v0_8.top - (v0_8.bottom - ((float) this.getHeight())));
            this.c.bottom = ((float) this.getHeight());
        }
        return;
    }

    public final float g(float p2)
    {
        return android.util.TypedValue.applyDimension(1, p2, this.getResources().getDisplayMetrics());
    }

    public final float[] getCoordinates()
    {
        float v5_1 = this.c;
        float v1 = v5_1.top;
        float v2 = v5_1.right;
        float v5_2 = v5_1.bottom;
        float[] v3_1 = new float[4];
        v3_1[0] = v5_1.left;
        v3_1[1] = v1;
        v3_1[2] = v2;
        v3_1[3] = v5_2;
        return v3_1;
    }

    public final void h(float p4, float p5)
    {
        this.c.offset((p4 - this.h), (p5 - this.i));
        this.f();
        this.invalidate();
        this.h = p4;
        this.i = p5;
        return;
    }

    public final int i(float p4, float p5)
    {
        if (Math.abs((p4 - this.c.left)) < ((float) 20)) {
            float v0_28 = this.c;
            if ((p5 <= v0_28.bottom) && (v0_28.top <= p5)) {
                return 0;
            }
        }
        if (Math.abs((p4 - this.c.right)) < ((float) 20)) {
            float v0_11 = this.c;
            if ((p5 <= v0_11.bottom) && (v0_11.top <= p5)) {
                return 1;
            }
        }
        if (Math.abs((p5 - this.c.top)) < ((float) 20)) {
            float v0_20 = this.c;
            if ((p4 <= v0_20.right) && (v0_20.left <= p4)) {
                return 2;
            }
        }
        if (Math.abs((p5 - this.c.bottom)) < ((float) 20)) {
            int v3_1 = this.c;
            if ((p4 <= v3_1.right) && (v3_1.left <= p4)) {
                return 3;
            }
        }
        return -1;
    }

    public final void j(String p2, float p3, float p4, boolean p5)
    {
        if (p5 != 0) {
            if ((p3 <= 0) || (p4 <= 0)) {
                float v3_1 = this.getContext().getResources().getDisplayMetrics();
                this.c.set(0, 0, ((float) v3_1.widthPixels), ((float) v3_1.heightPixels));
            } else {
                this.c.set(0, 0, this.g(p3), this.g(p4));
            }
        }
        com.bumptech.glide.Glide.with(this.getContext()).asBitmap().load(p2).into(new com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView$b(this));
        return;
    }

    public final void k(float p3, float p4)
    {
        float v0_0 = this.k;
        if (v0_0 == 0) {
            if ((this.c.right - p3) > this.g(this.n)) {
                this.c.left = p3;
            }
        } else {
            if (v0_0 == 1) {
                this.c.right = p3;
            } else {
                if (v0_0 == 2) {
                    if ((this.c.bottom - p4) > this.g(this.o)) {
                        this.c.top = p4;
                    }
                } else {
                    if (v0_0 == 3) {
                        this.c.bottom = p4;
                    }
                }
            }
        }
        this.f();
        this.invalidate();
        return;
    }

    public final void l(float p2, float p3, float p4, float p5)
    {
        this.c.set(p2, p3, p4, p5);
        this.invalidate();
        return;
    }

    public final void m(String p2, float p3, float p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "url");
        this.j(p2, p3, p4, 1);
        return;
    }

    public final void n(String p3, float p4, float p5, float p6, float p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        this.j(p3, 0, 0, 0);
        this.l(p4, p5, p6, p7);
        return;
    }

    public void onDraw(android.graphics.Canvas p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "canvas");
        super.onDraw(p5);
        android.graphics.RectF v0_2 = this.d;
        if (v0_2 != null) {
            p5.drawBitmap(v0_2, 0, this.c, this.a);
        }
        if (this.l) {
            p5.drawRect(this.c, this.b);
        }
        return;
    }

    public boolean onTouchEvent(android.view.MotionEvent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "event");
        if (this.l) {
            if (this.m) {
                this.e.onTouchEvent(p5);
            }
            float v0_1 = p5.getAction();
            if (v0_1 == 0) {
                this.h = p5.getX();
                this.i = p5.getY();
                float v5_2 = this.i(p5.getX(), p5.getY());
                this.k = v5_2;
                if (v5_2 == -1) {
                    this.g = 1;
                } else {
                    this.j = 1;
                }
            } else {
                if (v0_1 != 1) {
                    if (v0_1 == 2) {
                        if (!this.j) {
                            if (!this.g) {
                                return 1;
                            } else {
                                this.h(p5.getX(), p5.getY());
                                return 1;
                            }
                        } else {
                            this.k(p5.getX(), p5.getY());
                            return 1;
                        }
                    } else {
                        if (v0_1 != 3) {
                            return 1;
                        }
                    }
                }
                this.g = 0;
                this.j = 0;
            }
            return 1;
        } else {
            return 0;
        }
    }

    public final void setEditable(boolean p1)
    {
        this.l = p1;
        this.invalidate();
        return;
    }

    public final void setZoomEnabled(boolean p1)
    {
        this.m = p1;
        return;
    }
}
