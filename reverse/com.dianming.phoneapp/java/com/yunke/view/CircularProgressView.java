package com.yunke.view;
public class CircularProgressView extends android.view.View {
    private android.graphics.Paint a;
    private android.graphics.Paint b;
    private android.graphics.Paint c;
    private android.graphics.RectF d;
    private int[] e;
    private int f;
    private float g;
    private float h;

    public CircularProgressView(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public CircularProgressView(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public CircularProgressView(android.content.Context p5, android.util.AttributeSet p6, int p7)
    {
        super(p5, p6, p7);
        android.content.res.TypedArray v5_1 = p5.obtainStyledAttributes(p6, com.yunke.enterprise.R$styleable.CircularProgressView);
        int v6_13 = new android.graphics.Paint();
        super.a = v6_13;
        int v7_7 = android.graphics.Paint$Style.STROKE;
        v6_13.setStyle(v7_7);
        int v0_0 = android.graphics.Paint$Cap.ROUND;
        super.a.setStrokeCap(v0_0);
        super.a.setAntiAlias(1);
        super.a.setDither(1);
        super.a.setStrokeWidth(v5_1.getDimension(com.yunke.enterprise.R$styleable.CircularProgressView_backWidth, 1084227584));
        super.a.setColor(v5_1.getColor(com.yunke.enterprise.R$styleable.CircularProgressView_backColor, -3355444));
        int v6_6 = new android.graphics.Paint();
        super.b = v6_6;
        v6_6.setStyle(v7_7);
        super.b.setStrokeCap(v0_0);
        super.b.setAntiAlias(1);
        super.b.setDither(1);
        super.b.setStrokeWidth(v5_1.getDimension(com.yunke.enterprise.R$styleable.CircularProgressView_progWidth, 1092616192));
        super.b.setColor(v5_1.getColor(com.yunke.enterprise.R$styleable.CircularProgressView_progColor, -16776961));
        int v6_15 = v5_1.getColor(com.yunke.enterprise.R$styleable.CircularProgressView_progStartColor, -1);
        int v2_5 = v5_1.getColor(com.yunke.enterprise.R$styleable.CircularProgressView_progFirstColor, -1);
        if ((v6_15 == -1) || (v2_5 == -1)) {
            super.e = 0;
        } else {
            super.e = new int[] {v6_15, v2_5});
        }
        int v6_19 = new android.graphics.Paint();
        super.c = v6_19;
        v6_19.setAntiAlias(1);
        super.c.setStyle(android.graphics.Paint$Style.FILL);
        super.c.setColor(v5_1.getColor(com.yunke.enterprise.R$styleable.CircularProgressView_textColor, -16776961));
        super.c.setTextSize(v5_1.getDimension(com.yunke.enterprise.R$styleable.CircularProgressView_textSize, 1098907648));
        int v6_24 = super.c.getFontMetrics();
        super.g = ((float) ((int) Math.ceil(((double) (v6_24.descent - v6_24.ascent)))));
        super.f = v5_1.getInteger(com.yunke.enterprise.R$styleable.CircularProgressView_progress, 0);
        v5_1.recycle();
        return;
    }

    public static synthetic void a(com.yunke.view.CircularProgressView p0, android.animation.ValueAnimator p1)
    {
        p0.getClass();
        p0.f = ((Integer) p1.getAnimatedValue()).intValue();
        p0.invalidate();
        return;
    }

    public void b(int p9, int p10)
    {
        this.e = new int[] {androidx.core.content.ContextCompat.getColor(this.getContext(), p9), androidx.core.content.ContextCompat.getColor(this.getContext(), p10)});
        this.b.setShader(new android.graphics.LinearGradient(0, 0, 0, ((float) this.getMeasuredWidth()), this.e, 0, android.graphics.Shader$TileMode.MIRROR));
        this.invalidate();
        return;
    }

    public void c(int p3, long p4)
    {
        if (p4 > 0) {
            android.animation.ValueAnimator v3_2 = android.animation.ValueAnimator.ofInt(new int[] {this.f, p3}));
            v3_2.addUpdateListener(new com.yunke.view.b(this));
            v3_2.setInterpolator(new android.view.animation.OvershootInterpolator());
            v3_2.setDuration(p4);
            v3_2.start();
            return;
        } else {
            this.setProgress(p3);
            return;
        }
    }

    public int getProgress()
    {
        return this.f;
    }

    protected void onDraw(android.graphics.Canvas p15)
    {
        super.onDraw(p15);
        float v0_1 = (this.getWidth() / 2);
        float v1_3 = (this.getHeight() / 2);
        p15.drawArc(this.d, 0, 1135869952, 0, this.a);
        p15.drawArc(this.d, 1133084672, ((float) ((this.f * 360) / 100)), 0, this.b);
        String v15_5 = new StringBuilder();
        v15_5.append("已完成 ");
        v15_5.append(this.f);
        v15_5.append("%");
        String v15_6 = v15_5.toString();
        android.graphics.Paint v3_4 = this.c.measureText(v15_6, 0, v15_6.length());
        this.h = v3_4;
        p15.drawText(v15_6, (((float) v0_1) - (v3_4 / 1073741824)), (((float) v1_3) + (this.g / 1082130432)), this.c);
        return;
    }

    protected void onMeasure(int p9, int p10)
    {
        super.onMeasure(p9, p10);
        android.graphics.Paint v9_12 = ((this.getMeasuredWidth() - this.getPaddingLeft()) - this.getPaddingRight());
        int v10_3 = ((this.getMeasuredHeight() - this.getPaddingTop()) - this.getPaddingBottom());
        android.graphics.LinearGradient v0_5 = ((int) (((float) Math.min(v9_12, v10_3)) - Math.max(this.a.getStrokeWidth(), this.b.getStrokeWidth())));
        int v1_4 = (this.getPaddingLeft() + ((v9_12 - v0_5) / 2));
        android.graphics.Paint v9_5 = (this.getPaddingTop() + ((v10_3 - v0_5) / 2));
        this.d = new android.graphics.RectF(((float) v1_4), ((float) v9_5), ((float) (v1_4 + v0_5)), ((float) (v9_5 + v0_5)));
        android.graphics.Paint v9_8 = this.e;
        if ((v9_8 != null) && (v9_8.length > 1)) {
            this.b.setShader(new android.graphics.LinearGradient(0, 0, 0, ((float) this.getMeasuredWidth()), this.e, 0, android.graphics.Shader$TileMode.MIRROR));
        }
        return;
    }

    public void setBackColor(int p3)
    {
        this.a.setColor(androidx.core.content.ContextCompat.getColor(this.getContext(), p3));
        this.invalidate();
        return;
    }

    public void setBackWidth(int p2)
    {
        this.a.setStrokeWidth(((float) p2));
        this.invalidate();
        return;
    }

    public void setProgColor(int p3)
    {
        this.b.setColor(androidx.core.content.ContextCompat.getColor(this.getContext(), p3));
        this.b.setShader(0);
        this.invalidate();
        return;
    }

    public void setProgColor(int[] p9)
    {
        if ((p9 != null) && (p9.length >= 2)) {
            android.graphics.LinearGradient v0_5 = new int[p9.length];
            this.e = v0_5;
            android.graphics.LinearGradient v0_3 = 0;
            while (v0_3 < p9.length) {
                this.e[v0_3] = androidx.core.content.ContextCompat.getColor(this.getContext(), p9[v0_3]);
                v0_3++;
            }
            this.b.setShader(new android.graphics.LinearGradient(0, 0, 0, ((float) this.getMeasuredWidth()), this.e, 0, android.graphics.Shader$TileMode.MIRROR));
            this.invalidate();
        }
        return;
    }

    public void setProgWidth(int p2)
    {
        this.b.setStrokeWidth(((float) p2));
        this.invalidate();
        return;
    }

    public void setProgress(int p1)
    {
        this.f = p1;
        this.invalidate();
        return;
    }
}
