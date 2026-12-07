package com.yunke.helper;
public class DoubleSlideSeekBar extends android.view.View {
    private int A;
    private int B;
    private int C;
    private float D;
    private float E;
    private String F;
    private int G;
    private String H;
    private int I;
    private int J;
    private android.graphics.Paint K;
    private android.graphics.Paint L;
    private android.graphics.Paint M;
    private android.graphics.Paint N;
    private com.yunke.helper.DoubleSlideSeekBar$a O;
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private boolean f;
    private boolean g;
    private boolean h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private android.graphics.Bitmap o;
    private android.graphics.Bitmap p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;

    public DoubleSlideSeekBar(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public DoubleSlideSeekBar(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public DoubleSlideSeekBar(android.content.Context p9, android.util.AttributeSet p10, int p11)
    {
        super(p9, p10, p11);
        super.b = 400;
        super.k = -16776961;
        super.l = -16776961;
        super.m = -16776961;
        super.n = -16776961;
        super.u = 1;
        super.v = 30;
        super.w = 50;
        super.x = 1;
        super.y = 1;
        super.A = (400 + 1);
        super.B = 100;
        super.C = 0;
        super.F = " ";
        super.G = 20;
        super.H = " ";
        super.I = 20;
        super.J = 20;
        android.content.res.TypedArray v9_2 = p9.getTheme().obtainStyledAttributes(p10, com.yunke.helper.ui.R$styleable.DoubleSlideSeekBar, p11, 0);
        int v10_1 = v9_2.getIndexCount();
        int v11_1 = 0;
        while (v11_1 < v10_1) {
            String v3_16 = v9_2.getIndex(v11_1);
            switch (v3_16) {
                case 0:
                    super.B = v9_2.getInteger(v3_16, 100);
                    break;
                case 1:
                    super.G = v9_2.getInt(v3_16, 10);
                    break;
                case 2:
                    super.f = v9_2.getBoolean(v3_16, 0);
                    break;
                case 3:
                    super.p = android.graphics.BitmapFactory.decodeResource(super.getResources(), v9_2.getResourceId(v3_16, 0));
                    break;
                case 4:
                    super.o = android.graphics.BitmapFactory.decodeResource(super.getResources(), v9_2.getResourceId(v3_16, 0));
                    break;
                case 5:
                    super.e = ((int) v9_2.getDimension(v3_16, ((float) super.b(super.getContext(), 1101004800))));
                    break;
                case 6:
                    super.d = ((int) v9_2.getDimension(v3_16, ((float) super.b(super.getContext(), 1101004800))));
                    break;
                case 7:
                    super.k = v9_2.getColor(v3_16, -16777216);
                    break;
                case 8:
                    super.a = ((int) v9_2.getDimension(v3_16, ((float) super.b(super.getContext(), 1092616192))));
                    break;
                case 9:
                    super.l = v9_2.getColor(v3_16, -256);
                    break;
                case 10:
                    super.m = v9_2.getColor(v3_16, -16776961);
                    break;
                case 11:
                    super.J = ((int) v9_2.getDimension(v3_16, ((float) super.b(super.getContext(), 1092616192))));
                    break;
                case 12:
                    super.n = v9_2.getColor(v3_16, -16776961);
                    break;
                case 13:
                    super.I = v9_2.getDimensionPixelSize(v3_16, ((int) android.util.TypedValue.applyDimension(2, 1098907648, super.getResources().getDisplayMetrics())));
                    break;
                case 14:
                    super.H = v9_2.getString(v3_16);
                    break;
                case 15:
                    super.C = v9_2.getInteger(v3_16, 100);
                    break;
                case 16:
                    super.j = v9_2.getColor(v3_16, -16776961);
                    break;
                case 17:
                    super.i = v9_2.getDimensionPixelSize(v3_16, ((int) android.util.TypedValue.applyDimension(2, 1098907648, super.getResources().getDisplayMetrics())));
                    break;
                case 18:
                    super.F = v9_2.getString(v3_16);
                    break;
                default:
            }
            v11_1++;
        }
        v9_2.recycle();
        super.f();
        return;
    }

    private float a(float p3)
    {
        int v1 = this.C;
        return ((float) Math.ceil(((double) ((((p3 - ((float) this.y)) * ((float) (this.B - v1))) / ((float) this.b)) + ((float) v1)))));
    }

    private int d(int p3)
    {
        int v0_0 = android.view.View$MeasureSpec.getMode(p3);
        int v3_3 = android.view.View$MeasureSpec.getSize(p3);
        if (v0_0 != 1073741824) {
            return Math.min(v3_3, (((this.x + this.w) + this.s) + 10));
        } else {
            return Math.max(v3_3, (((this.x + this.w) + this.s) + 10));
        }
    }

    private int e(int p5)
    {
        int v5_1;
        int v0_0 = android.view.View$MeasureSpec.getMode(p5);
        int v5_2 = android.view.View$MeasureSpec.getSize(p5);
        if (v0_0 != 1073741824) {
            v5_1 = Math.min(v5_2, ((this.u + this.v) + (this.t * 2)));
        } else {
            v5_1 = Math.max(v5_2, ((this.u + this.v) + (this.t * 2)));
        }
        int v0_5 = this.u;
        int v2_1 = this.t;
        int v1_6 = (((v5_1 - v0_5) - this.v) - v2_1);
        this.b = v1_6;
        int v1_8 = ((v1_6 + v0_5) + (v2_1 / 2));
        this.A = v1_8;
        int v0_6 = (v0_5 + (v2_1 / 2));
        this.y = v0_6;
        this.r = v1_8;
        this.q = v0_6;
        return v5_1;
    }

    private void f()
    {
        if (this.o == null) {
            this.o = android.graphics.BitmapFactory.decodeResource(this.getResources(), 2131755015);
        }
        if (this.p == null) {
            this.p = android.graphics.BitmapFactory.decodeResource(this.getResources(), 2131755015);
        }
        this.s = this.o.getHeight();
        int v0_6 = this.o.getWidth();
        this.t = v0_6;
        int v1_3 = (((float) this.d) / ((float) v0_6));
        int v0_9 = (((float) this.e) / ((float) this.s));
        android.graphics.Matrix v7_1 = new android.graphics.Matrix();
        v7_1.postScale(v1_3, v0_9);
        this.o = android.graphics.Bitmap.createBitmap(this.o, 0, 0, this.t, this.s, v7_1, 1);
        this.p = android.graphics.Bitmap.createBitmap(this.p, 0, 0, this.t, this.s, v7_1, 1);
        this.s = this.o.getHeight();
        this.t = this.o.getWidth();
        this.q = this.y;
        this.r = this.A;
        this.D = ((float) this.C);
        this.E = ((float) this.B);
        if (!this.f) {
            this.w = (this.w + this.i);
            return;
        } else {
            this.w = (this.w + Math.max(this.i, (this.J + this.I)));
            return;
        }
    }

    private void h()
    {
        this.D = this.a(((float) this.q));
        float v0_5 = this.a(((float) this.r));
        this.E = v0_5;
        com.yunke.helper.DoubleSlideSeekBar$a v1 = this.O;
        if (v1 != null) {
            v1.a(this.D, v0_5);
        }
        return;
    }

    public int b(android.content.Context p1, float p2)
    {
        return ((int) ((p2 * p1.getResources().getDisplayMetrics().density) + 1056964608));
    }

    protected void c(android.graphics.Canvas p10)
    {
        if (this.N == null) {
            this.N = new android.graphics.Paint();
        }
        this.N.setStrokeWidth(1065353216);
        this.N.setTextSize(((float) this.I));
        this.N.setTextAlign(android.graphics.Paint$Align.CENTER);
        this.N.setAntiAlias(1);
        int v0_3 = this.C;
        while(true) {
            int v1_3 = this.B;
            if (v0_3 > v1_3) {
                break;
            }
            float v4_1 = ((float) (this.y + ((this.b * v0_3) / (v1_3 - this.C))));
            int v1_6 = (this.z - this.J);
            this.N.setColor(this.m);
            float v7 = ((float) v1_6);
            p10.drawLine(v4_1, ((float) this.z), v4_1, v7, this.N);
            this.N.setColor(this.n);
            android.graphics.Canvas v10_3 = new StringBuilder();
            v10_3.append(String.valueOf(v0_3));
            v10_3.append(this.H);
            p10.drawText(v10_3.toString(), v4_1, v7, this.N);
            v0_3 += ((this.B - this.C) / this.G);
        }
        return;
    }

    public void g(int p6, int p7)
    {
        this.D = ((float) p6);
        this.E = ((float) p7);
        int v0 = this.C;
        int v1_1 = this.b;
        int v2_0 = this.B;
        int v3_2 = this.y;
        this.q = ((int) ((((((float) p6) - ((float) v0)) * ((float) v1_1)) / ((float) (v2_0 - v0))) + ((float) v3_2)));
        this.r = ((int) ((((((float) p7) - ((float) v0)) * ((float) v1_1)) / ((float) (v2_0 - v0))) + ((float) v3_2)));
        this.postInvalidate();
        return;
    }

    protected void onDraw(android.graphics.Canvas p9)
    {
        this = super.onDraw(p9);
        String v1_20 = this.s;
        android.graphics.Canvas v0_23 = ((this.getHeight() - this.x) - (v1_20 / 2));
        this.z = v0_23;
        this.c = ((v0_23 - (v1_20 / 2)) - 10);
        if (this.f) {
            this.c(p9);
        }
        if (this.K == null) {
            this.K = new android.graphics.Paint();
        }
        this.K.setAntiAlias(1);
        this.K.setStrokeWidth(((float) this.a));
        this.K.setColor(this.k);
        android.graphics.Paint$Cap v7 = android.graphics.Paint$Cap.ROUND;
        this.K.setStrokeCap(v7);
        android.graphics.Canvas v0_12 = this.z;
        p9.drawLine(((float) this.q), ((float) v0_12), ((float) this.r), ((float) v0_12), this.K);
        this.K.setColor(this.l);
        this.K.setStrokeCap(v7);
        android.graphics.Canvas v0_18 = this.z;
        p9.drawLine(((float) this.y), ((float) v0_18), ((float) this.q), ((float) v0_18), this.K);
        android.graphics.Canvas v0_21 = this.z;
        p9.drawLine(((float) this.r), ((float) v0_21), ((float) this.A), ((float) v0_21), this.K);
        if (this.L == null) {
            this.L = new android.graphics.Paint();
        }
        p9.drawBitmap(this.o, ((float) (this.q - (this.t / 2))), ((float) (this.z - (this.s / 2))), this.L);
        p9.drawBitmap(this.p, ((float) (this.r - (this.t / 2))), ((float) (this.z - (this.s / 2))), this.L);
        if (this.M == null) {
            this.M = new android.graphics.Paint();
        }
        this.M.setColor(this.j);
        this.M.setTextSize(((float) this.i));
        this.M.setAntiAlias(1);
        String v1_7 = new StringBuilder();
        v1_7.append("%.0f");
        v1_7.append(this.F);
        p9.drawText(String.format(v1_7.toString(), new Object[] {Float.valueOf(this.D)})), ((float) (this.q - (this.t / 3))), ((float) this.c), this.M);
        String v1_11 = new StringBuilder();
        v1_11.append("%.0f");
        v1_11.append(this.F);
        p9.drawText(String.format(v1_11.toString(), new Object[] {Float.valueOf(this.E)})), ((float) (this.r - (this.t / 3))), ((float) this.c), this.M);
        return;
    }

    protected void onMeasure(int p1, int p2)
    {
        this.setMeasuredDimension(this.e(p1), this.d(p2));
        return;
    }

    public boolean onTouchEvent(android.view.MotionEvent p11)
    {
        super.onTouchEvent(p11);
        int v0_5 = p11.getX();
        float v1_20 = p11.getY();
        int v11_21 = p11.getAction();
        int v4_0 = 0;
        if (v11_21 == 0) {
            int v11_20;
            if (Math.abs((v1_20 - ((float) this.z))) >= ((float) (this.s / 2))) {
                v11_20 = 0;
            } else {
                v11_20 = 1;
            }
            float v1_19;
            if (Math.abs((v0_5 - ((float) this.q))) >= ((float) (this.t / 2))) {
                v1_19 = 0;
            } else {
                v1_19 = 1;
            }
            int v8_0 = this.t;
            if (Math.abs((v0_5 - ((float) this.r))) < ((float) (v8_0 / 2))) {
                v4_0 = 1;
            }
            if ((v11_20 == 0) || (v1_19 == 0)) {
                if ((v11_20 == 0) || (v4_0 == 0)) {
                    if ((v0_5 < ((float) this.y)) || ((v0_5 > ((float) (this.q - (v8_0 / 2)))) || (v11_20 == 0))) {
                        if ((v0_5 <= ((float) this.A)) && ((v0_5 >= ((float) (this.r + (v8_0 / 2)))) && (v11_20 != 0))) {
                            this.r = ((int) v0_5);
                            this.h();
                            this.postInvalidate();
                        }
                    } else {
                        this.q = ((int) v0_5);
                        this.h();
                        this.postInvalidate();
                    }
                } else {
                    this.h = 1;
                }
            } else {
                this.g = 1;
            }
            int v11_25 = new StringBuilder();
            v11_25.append("down--slideBigX=");
            v11_25.append(this.r);
            v11_25.append("slideLowX==");
            v11_25.append(this.q);
            com.yunke.util.j.a("坐标获取", v11_25.toString());
        } else {
            if (v11_21 == 1) {
                this.h = 0;
                this.g = 0;
            } else {
                if (v11_21 == 2) {
                    if (!this.g) {
                        if (this.h) {
                            float v1_0 = this.t;
                            if (v0_5 >= ((float) (this.q + v1_0))) {
                                int v11_7 = this.A;
                                if (v0_5 <= ((float) ((v1_0 / 2) + v11_7))) {
                                    int v0_0 = ((int) v0_5);
                                    this.r = v0_0;
                                    if (v0_0 > v11_7) {
                                        this.r = v11_7;
                                    }
                                    this.h();
                                    this.postInvalidate();
                                }
                            }
                        }
                    } else {
                        float v1_5 = this.t;
                        if (v0_5 <= ((float) (this.r - v1_5))) {
                            int v11_12 = this.y;
                            if (v0_5 >= ((float) (v11_12 - (v1_5 / 2)))) {
                                int v0_1 = ((int) v0_5);
                                this.q = v0_1;
                                if (v0_1 < v11_12) {
                                    this.q = v11_12;
                                }
                                this.h();
                                this.postInvalidate();
                            }
                        }
                    }
                    int v11_16 = new StringBuilder();
                    v11_16.append("move--slideBigX=");
                    v11_16.append(this.r);
                    v11_16.append("slideLowX==");
                    v11_16.append(this.q);
                    com.yunke.util.j.a("坐标获取", v11_16.toString());
                }
            }
        }
        return 1;
    }

    public void setOnRangeListener(com.yunke.helper.DoubleSlideSeekBar$a p1)
    {
        this.O = p1;
        return;
    }
}
