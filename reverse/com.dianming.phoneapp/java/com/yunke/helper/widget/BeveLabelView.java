package com.yunke.helper.widget;
public class BeveLabelView extends android.view.View {
    private static final int o = 0;
    private static final int p = 1;
    private static final int q = 2;
    private static final int r = 3;
    private static final int s = 4;
    private static final int t = 5;
    private static final int u = 6;
    private static final int v = 7;
    private int a;
    private String b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private android.graphics.Paint h;
    private android.graphics.Path i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;

    public BeveLabelView(android.content.Context p1)
    {
        super(p1);
        super.l = 45;
        return;
    }

    public BeveLabelView(android.content.Context p3, android.util.AttributeSet p4)
    {
        super(p3, p4);
        super.l = 45;
        String v3_7 = p3.obtainStyledAttributes(p4, com.yunke.helper.ui.R$styleable.BeveLabelView);
        super.a = v3_7.getColor(0, -65536);
        super.b = v3_7.getString(4);
        super.c = v3_7.getDimensionPixelOffset(6, super.g(11));
        super.d = v3_7.getColor(5, -1);
        super.e = v3_7.getDimensionPixelOffset(2, super.a(40));
        super.f = v3_7.getDimensionPixelOffset(1, 0);
        super.g = v3_7.getInt(3, 1);
        String v3_3 = new android.graphics.Paint(1);
        super.h = v3_3;
        v3_3.setAntiAlias(1);
        super.i = new android.graphics.Path();
        if (android.text.TextUtils.isEmpty(super.b)) {
            super.b = "Label";
        }
        return;
    }

    public BeveLabelView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.l = 45;
        return;
    }

    private int a(int p3)
    {
        return ((int) android.util.TypedValue.applyDimension(1, ((float) p3), this.getResources().getDisplayMetrics()));
    }

    private void b(android.graphics.Canvas p5)
    {
        if (this.j != this.k) {
            throw new IllegalStateException("width must equal to height");
        } else {
            switch (this.g) {
                case 0:
                    this.f = 0;
                    this.d();
                    this.getLeftTop();
                    break;
                case 1:
                    this.f = 0;
                    this.f();
                    this.getRightTop();
                    break;
                case 2:
                    this.f = 0;
                    this.c();
                    this.getLeftBottom();
                    break;
                case 3:
                    this.f = 0;
                    this.e();
                    this.getRightBottom();
                    break;
                case 4:
                    this.d();
                    this.getLeftTopFill();
                    if (this.f == 0) {
                    } else {
                        p5.drawPath(this.i, this.h);
                        this.getLeftTop();
                    }
                    break;
                case 5:
                    this.f();
                    this.getRightTopFill();
                    if (this.f == 0) {
                    } else {
                        p5.drawPath(this.i, this.h);
                        this.getRightTop();
                    }
                    break;
                case 6:
                    this.c();
                    this.getLeftBottomFill();
                    if (this.f == 0) {
                    } else {
                        p5.drawPath(this.i, this.h);
                        this.getLeftBottom();
                    }
                    break;
                case 7:
                    this.e();
                    this.getRightBottomFill();
                    if (this.f == 0) {
                    } else {
                        p5.drawPath(this.i, this.h);
                        this.getRightBottom();
                    }
                    break;
                default:
            }
            p5.drawPath(this.i, this.h);
            this.h.setTextSize(((float) this.c));
            this.h.setTextAlign(android.graphics.Paint$Align.CENTER);
            this.h.setColor(this.d);
            p5.translate(((float) this.m), ((float) this.n));
            p5.rotate(((float) this.l));
            p5.drawText(this.b, 0, ((float) ((- ((int) (this.h.descent() + this.h.ascent()))) / 2)), this.h);
            return;
        }
    }

    private void c()
    {
        this.l = 45;
        int v1_1 = this.e;
        this.m = ((this.j / 2) - (v1_1 / 4));
        this.n = ((this.k / 2) + (v1_1 / 4));
        return;
    }

    private void d()
    {
        this.l = -45;
        int v0_3 = ((this.j / 2) - (this.e / 4));
        this.m = v0_3;
        this.n = v0_3;
        return;
    }

    private void e()
    {
        this.l = -45;
        int v0_3 = ((this.j / 2) + (this.e / 4));
        this.m = v0_3;
        this.n = v0_3;
        return;
    }

    private void f()
    {
        this.l = 45;
        int v1_1 = this.e;
        this.m = ((this.j / 2) + (v1_1 / 4));
        this.n = ((this.k / 2) - (v1_1 / 4));
        return;
    }

    private int g(int p3)
    {
        return ((int) android.util.TypedValue.applyDimension(2, ((float) p3), this.getResources().getDisplayMetrics()));
    }

    private void getLeftBottom()
    {
        this.i.moveTo(0, 0);
        this.i.lineTo(((float) this.j), ((float) this.k));
        float v2_0 = this.f;
        if (v2_0 == 0) {
            v2_0 = (this.j - this.e);
        }
        float v2_5;
        this.i.lineTo(((float) v2_0), ((float) this.k));
        float v2_3 = this.f;
        if (v2_3 == 0) {
            v2_5 = ((float) this.e);
        } else {
            v2_5 = ((float) (this.k - v2_3));
        }
        this.i.lineTo(0, v2_5);
        this.i.close();
        return;
    }

    private void getLeftBottomFill()
    {
        float v2_2 = this.f;
        if (v2_2 == 0) {
            this.i.moveTo(0, 0);
            this.i.lineTo(((float) this.j), ((float) this.k));
            this.i.lineTo(0, ((float) this.k));
            this.i.close();
            return;
        } else {
            float v3_1 = this.i;
            int v4_0 = this.k;
            float v5_1 = ((float) (v4_0 / 2));
            float v6_2 = ((float) (this.j / 2));
            float v7 = ((float) v4_0);
            int v4_1 = ((float) v2_2);
            float v2_3 = ((float) v2_2);
            float[] v8_1 = new float[8];
            v8_1[0] = 0;
            v8_1[1] = 0;
            v8_1[2] = 0;
            v8_1[3] = 0;
            v8_1[4] = 0;
            v8_1[5] = 0;
            v8_1[6] = v4_1;
            v8_1[7] = v2_3;
            v3_1.addRoundRect(0, v5_1, v6_2, v7, v8_1, android.graphics.Path$Direction.CW);
            return;
        }
    }

    private void getLeftTop()
    {
        int v1_0 = this.f;
        if (v1_0 == 0) {
            v1_0 = (this.j - this.e);
        }
        this.i.moveTo(((float) v1_0), 0);
        this.i.lineTo(((float) this.j), 0);
        this.i.lineTo(0, ((float) this.k));
        int v1_5 = this.f;
        if (v1_5 == 0) {
            v1_5 = (this.k - this.e);
        }
        this.i.lineTo(0, ((float) v1_5));
        this.i.close();
        return;
    }

    private void getLeftTopFill()
    {
        float v2_2 = this.f;
        if (v2_2 == 0) {
            this.i.moveTo(0, 0);
            this.i.lineTo(((float) this.j), 0);
            this.i.lineTo(0, ((float) this.k));
            this.i.close();
            return;
        } else {
            android.graphics.Path v3 = this.i;
            float v6 = ((float) (this.j / 2));
            float v7 = ((float) (this.k / 2));
            float v2_3 = ((float) v2_2);
            float[] v8 = new float[8];
            v8[0] = ((float) v2_2);
            v8[1] = v2_3;
            v8[2] = 0;
            v8[3] = 0;
            v8[4] = 0;
            v8[5] = 0;
            v8[6] = 0;
            v8[7] = 0;
            v3.addRoundRect(0, 0, v6, v7, v8, android.graphics.Path$Direction.CW);
            return;
        }
    }

    private void getRightBottom()
    {
        float v3_1;
        this.i.moveTo(((float) this.j), 0);
        float v3_6 = this.f;
        if (v3_6 == 0) {
            v3_1 = ((float) this.e);
        } else {
            v3_1 = ((float) (this.k - v3_6));
        }
        float v1_4;
        this.i.lineTo(((float) this.j), v3_1);
        float v1_1 = this.f;
        if (v1_1 == 0) {
            v1_4 = ((float) this.e);
        } else {
            v1_4 = ((float) (this.j - v1_1));
        }
        this.i.lineTo(v1_4, ((float) this.k));
        this.i.lineTo(0, ((float) this.k));
        this.i.close();
        return;
    }

    private void getRightBottomFill()
    {
        float v2_3 = this.f;
        if (v2_3 == 0) {
            this.i.moveTo(((float) this.j), 0);
            this.i.lineTo(((float) this.j), ((float) this.k));
            this.i.lineTo(0, ((float) this.k));
            this.i.close();
            return;
        } else {
            float v3_2 = this.i;
            float v4_0 = this.j;
            float v5_1 = ((float) (v4_0 / 2));
            float v6_0 = this.k;
            float v7_1 = ((float) (v6_0 / 2));
            float v4_1 = ((float) v4_0);
            float v6_1 = ((float) v6_0);
            float[] v8_0 = ((float) v2_3);
            float v2_4 = ((float) v2_3);
            android.graphics.Path$Direction v9_1 = new float[8];
            v9_1[0] = 0;
            v9_1[1] = 0;
            v9_1[2] = 0;
            v9_1[3] = 0;
            v9_1[4] = v8_0;
            v9_1[5] = v2_4;
            v9_1[6] = 0;
            v9_1[7] = 0;
            v3_2.addRoundRect(v5_1, v7_1, v4_1, v6_1, v9_1, android.graphics.Path$Direction.CW);
            return;
        }
    }

    private void getRightTop()
    {
        float v2_0;
        this.i.moveTo(0, 0);
        float v2_6 = this.f;
        if (v2_6 == 0) {
            v2_0 = ((float) this.e);
        } else {
            v2_0 = ((float) (this.j - v2_6));
        }
        this.i.lineTo(v2_0, 0);
        float v2_1 = this.f;
        if (v2_1 == 0) {
            v2_1 = (this.k - this.e);
        }
        this.i.lineTo(((float) this.j), ((float) v2_1));
        this.i.lineTo(((float) this.j), ((float) this.k));
        this.i.close();
        return;
    }

    private void getRightTopFill()
    {
        float v2_2 = this.f;
        if (v2_2 == 0) {
            this.i.moveTo(0, 0);
            this.i.lineTo(((float) this.j), 0);
            this.i.lineTo(((float) this.j), ((float) this.k));
            this.i.close();
            return;
        } else {
            android.graphics.Path v3 = this.i;
            float v4_0 = this.j;
            int v5_1 = ((float) (v4_0 / 2));
            float v6 = ((float) v4_0);
            float v7 = ((float) (this.k / 2));
            float v4_3 = ((float) v2_2);
            float v2_3 = ((float) v2_2);
            float[] v8_1 = new float[8];
            v8_1[0] = 0;
            v8_1[1] = 0;
            v8_1[2] = v4_3;
            v8_1[3] = v2_3;
            v8_1[4] = 0;
            v8_1[5] = 0;
            v8_1[6] = 0;
            v8_1[7] = 0;
            v3.addRoundRect(v5_1, 0, v6, v7, v8_1, android.graphics.Path$Direction.CW);
            return;
        }
    }

    protected void onDraw(android.graphics.Canvas p3)
    {
        this.h.setColor(this.a);
        this.b(p3);
        return;
    }

    protected void onMeasure(int p1, int p2)
    {
        super.onMeasure(p1, p2);
        int v1_1 = android.view.View$MeasureSpec.getSize(p1);
        this.j = v1_1;
        this.k = v1_1;
        return;
    }
}
