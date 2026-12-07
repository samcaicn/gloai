package com.yunke.material.tools.photo;
public class SmoothImageView extends android.widget.ImageView {
    private static final int o = 0;
    private static final int p = 1;
    private static final int q = 2;
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private android.graphics.Matrix f;
    private android.graphics.Bitmap g;
    private boolean h;
    private com.yunke.material.tools.photo.SmoothImageView$f i;
    private final int j;
    private int k;
    private android.graphics.Paint l;
    com.yunke.material.tools.photo.SmoothImageView$d m;
    private com.yunke.material.tools.photo.SmoothImageView$e n;

    public SmoothImageView(android.content.Context p2)
    {
        super(p2);
        super.e = 0;
        super.h = 0;
        super.j = -16777216;
        super.k = 0;
        super.f();
        return;
    }

    public SmoothImageView(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.e = 0;
        super.h = 0;
        super.j = -16777216;
        super.k = 0;
        super.f();
        return;
    }

    public SmoothImageView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.e = 0;
        super.h = 0;
        super.j = -16777216;
        super.k = 0;
        super.f();
        return;
    }

    static bridge synthetic com.yunke.material.tools.photo.SmoothImageView$e a(com.yunke.material.tools.photo.SmoothImageView p0)
    {
        return p0.n;
    }

    static bridge synthetic com.yunke.material.tools.photo.SmoothImageView$f b(com.yunke.material.tools.photo.SmoothImageView p0)
    {
        return p0.i;
    }

    static bridge synthetic void c(com.yunke.material.tools.photo.SmoothImageView p0, int p1)
    {
        p0.k = p1;
        return;
    }

    static bridge synthetic void d(com.yunke.material.tools.photo.SmoothImageView p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public static int e(android.content.Context p3)
    {
        try {
            int v0_3 = Class.forName("com.android.internal.R$dimen");
            return p3.getResources().getDimensionPixelSize(Integer.parseInt(v0_3.getField("status_bar_height").get(v0_3.newInstance()).toString()));
        } catch (Exception) {
            return 0;
        }
    }

    private void f()
    {
        this.f = new android.graphics.Matrix();
        android.graphics.Paint v0_3 = new android.graphics.Paint();
        this.l = v0_3;
        v0_3.setColor(-16777216);
        this.l.setStyle(android.graphics.Paint$Style.FILL);
        return;
    }

    private void g()
    {
        if (this.getDrawable() != null) {
            com.yunke.material.tools.photo.SmoothImageView$c v0_12 = this.g;
            if ((v0_12 == null) || (v0_12.isRecycled())) {
                this.g = ((android.graphics.drawable.BitmapDrawable) this.getDrawable()).getBitmap();
            }
            if (this.i != null) {
                this.i = 0;
            }
            if ((this.getWidth() != 0) && (this.getHeight() != 0)) {
                this.i = new com.yunke.material.tools.photo.SmoothImageView$f(this, 0);
                this.i.a = Math.max((((float) this.a) / ((float) this.g.getWidth())), (((float) this.b) / ((float) this.g.getHeight())));
                float v2_13 = this.i;
                v2_13.b = Math.min((((float) this.getWidth()) / ((float) this.g.getWidth())), (((float) this.getHeight()) / ((float) this.g.getHeight())));
                v2_13.d = new com.yunke.material.tools.photo.SmoothImageView$c(this, 0);
                com.yunke.material.tools.photo.SmoothImageView$c v0_22 = this.i;
                float v2_14 = v0_22.d;
                v2_14.a = ((float) this.c);
                v2_14.b = ((float) this.d);
                v2_14.c = ((float) this.a);
                v2_14.d = ((float) this.b);
                v0_22.e = new com.yunke.material.tools.photo.SmoothImageView$c(this, 0);
                com.yunke.material.tools.photo.SmoothImageView$c v0_27 = (((float) this.g.getWidth()) * this.i.b);
                com.yunke.material.tools.photo.SmoothImageView$f v3_17 = this.i;
                float v2_22 = (((float) this.g.getHeight()) * v3_17.b);
                v3_17.e.a = ((((float) this.getWidth()) - v0_27) / 1073741824);
                this.i.e.b = ((((float) this.getHeight()) - v2_22) / 1073741824);
                com.yunke.material.tools.photo.SmoothImageView$f v3_2 = this.i;
                com.yunke.material.tools.photo.SmoothImageView$c v4_8 = v3_2.e;
                v4_8.c = v0_27;
                v4_8.d = v2_22;
                v3_2.f = new com.yunke.material.tools.photo.SmoothImageView$c(this, 0);
            }
        }
        return;
    }

    private void getBmpMatrix()
    {
        if ((this.getDrawable() != null) && (this.i != null)) {
            android.graphics.Matrix v0_7 = this.g;
            if ((v0_7 == null) || (v0_7.isRecycled())) {
                this.g = ((android.graphics.drawable.BitmapDrawable) this.getDrawable()).getBitmap();
            }
            this.f.setScale(this.i.c, this.i.c);
            float v3_0 = this.i;
            this.f.postTranslate((- (((this.i.c * ((float) this.g.getWidth())) / 1073741824) - (v3_0.f.c / 1073741824))), (- (((v3_0.c * ((float) this.g.getHeight())) / 1073741824) - (this.i.f.d / 1073741824))));
            return;
        } else {
            return;
        }
    }

    private void getCenterCropMatrix()
    {
        if (this.getDrawable() != null) {
            float v0_6 = this.g;
            if ((v0_6 == 0) || (v0_6.isRecycled())) {
                this.g = ((android.graphics.drawable.BitmapDrawable) this.getDrawable()).getBitmap();
            }
            float v0_5 = (((float) this.a) / ((float) this.g.getWidth()));
            android.graphics.Matrix v1_5 = (((float) this.b) / ((float) this.g.getHeight()));
            if (v0_5 <= v1_5) {
                v0_5 = v1_5;
            }
            this.f.reset();
            this.f.setScale(v0_5, v0_5);
            this.f.postTranslate((- (((((float) this.g.getWidth()) * v0_5) / 1073741824) - ((float) (this.a / 2)))), (- (((v0_5 * ((float) this.g.getHeight())) / 1073741824) - ((float) (this.b / 2)))));
            return;
        } else {
            return;
        }
    }

    private void i(int p23)
    {
        if (this.i != null) {
            android.animation.ValueAnimator v5_2 = new android.animation.ValueAnimator();
            v5_2.setDuration(300);
            v5_2.setInterpolator(new android.view.animation.AccelerateDecelerateInterpolator());
            if (p23 != 1) {
                float[] v13_1 = this.i;
                float[] v13_2 = v13_1.a;
                float[] v15_0 = new float[2];
                v15_0[0] = v13_1.b;
                v15_0[1] = v13_2;
                android.animation.PropertyValuesHolder v16_0 = android.animation.PropertyValuesHolder.ofFloat("scale", v15_0);
                float[] v12_2 = this.i;
                float[] v12_4 = v12_2.d.a;
                float[] v14_1 = new float[2];
                v14_1[0] = v12_2.e.a;
                v14_1[1] = v12_4;
                android.animation.PropertyValuesHolder.ofFloat("left", v14_1);
                float v11_3 = this.i;
                float v11_5 = v11_3.d.b;
                float[] v13_5 = new float[2];
                v13_5[0] = v11_3.e.b;
                v13_5[1] = v11_5;
                android.animation.PropertyValuesHolder.ofFloat("top", v13_5);
                float v10_6 = this.i;
                float v10_8 = v10_6.d.c;
                float[] v12_7 = new float[2];
                v12_7[0] = v10_6.e.c;
                v12_7[1] = v10_8;
                android.animation.PropertyValuesHolder.ofFloat("width", v12_7);
                float v9_4 = this.i;
                float v9_6 = v9_4.d.d;
                com.yunke.material.tools.photo.SmoothImageView$b v2_8 = new float[2];
                v2_8[0] = v9_4.e.d;
                v2_8[1] = v9_6;
                android.animation.PropertyValuesHolder.ofFloat("height", v2_8);
                v5_2.setValues(new android.animation.PropertyValuesHolder[] {v16_0, android.animation.PropertyValuesHolder.ofInt("alpha", new int[] {255, 0}))}));
            } else {
                float[] v13_6 = this.i;
                float[] v13_7 = v13_6.b;
                float[] v15_1 = new float[2];
                v15_1[0] = v13_6.a;
                v15_1[1] = v13_7;
                android.animation.PropertyValuesHolder v16_1 = android.animation.PropertyValuesHolder.ofFloat("scale", v15_1);
                float[] v12_8 = this.i;
                float[] v12_10 = v12_8.e.a;
                float[] v14_3 = new float[2];
                v14_3[0] = v12_8.d.a;
                v14_3[1] = v12_10;
                android.animation.PropertyValuesHolder.ofFloat("left", v14_3);
                float v11_8 = this.i;
                float v11_10 = v11_8.e.b;
                float[] v13_0 = new float[2];
                v13_0[0] = v11_8.d.b;
                v13_0[1] = v11_10;
                android.animation.PropertyValuesHolder.ofFloat("top", v13_0);
                float v10_0 = this.i;
                float v10_2 = v10_0.e.c;
                float[] v12_0 = new float[2];
                v12_0[0] = v10_0.d.c;
                v12_0[1] = v10_2;
                android.animation.PropertyValuesHolder.ofFloat("width", v12_0);
                float v9_0 = this.i;
                float v9_2 = v9_0.e.d;
                com.yunke.material.tools.photo.SmoothImageView$b v2_0 = new float[2];
                v2_0[0] = v9_0.d.d;
                v2_0[1] = v9_2;
                android.animation.PropertyValuesHolder.ofFloat("height", v2_0);
                v5_2.setValues(new android.animation.PropertyValuesHolder[] {v16_1, android.animation.PropertyValuesHolder.ofInt("alpha", new int[] {0, 255}))}));
            }
            v5_2.addUpdateListener(new com.yunke.material.tools.photo.SmoothImageView$a(this));
            v5_2.addListener(new com.yunke.material.tools.photo.SmoothImageView$b(this, p23));
            v5_2.start();
            return;
        } else {
            return;
        }
    }

    public void h(int p1, int p2, int p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.d = (p4 - com.yunke.material.tools.photo.SmoothImageView.e(this.getContext()));
        return;
    }

    public void j()
    {
        this.e = 1;
        this.h = 1;
        this.invalidate();
        return;
    }

    public void k()
    {
        this.e = 2;
        this.h = 1;
        this.invalidate();
        return;
    }

    protected void onDraw(android.graphics.Canvas p5)
    {
        if (this.getDrawable() != null) {
            int v0_6 = this.e;
            if ((v0_6 != 1) && (v0_6 != 2)) {
                this.l.setAlpha(255);
                p5.drawPaint(this.l);
                super.onDraw(p5);
                return;
            } else {
                if (this.h) {
                    this.g();
                }
                int v0_3 = this.i;
                if (v0_3 != 0) {
                    if (this.h) {
                        if (this.e != 1) {
                            v0_3.b();
                        } else {
                            v0_3.a();
                        }
                    }
                    if (this.h) {
                        int v0 = this.i.b;
                        this.i.d.toString();
                        this.i.e.toString();
                        this.i.f.toString();
                    }
                    this.l.setAlpha(this.k);
                    p5.drawPaint(this.l);
                    int v0_17 = p5.getSaveCount();
                    p5.save();
                    this.getBmpMatrix();
                    android.graphics.drawable.Drawable v1_3 = this.i.f;
                    p5.translate(v1_3.a, v1_3.b);
                    android.graphics.drawable.Drawable v1_6 = this.i.f;
                    p5.clipRect(0, 0, v1_6.c, v1_6.d);
                    p5.concat(this.f);
                    this.getDrawable().draw(p5);
                    p5.restoreToCount(v0_17);
                    if (this.h) {
                        this.h = 0;
                        this.i(this.e);
                    }
                } else {
                    super.onDraw(p5);
                    return;
                }
            }
        }
        return;
    }

    public void setOnTransformListener(com.yunke.material.tools.photo.SmoothImageView$e p1)
    {
        this.n = p1;
        return;
    }

    public void setSmoothImageViewListener(com.yunke.material.tools.photo.SmoothImageView$d p1)
    {
        this.m = p1;
        return;
    }
}
