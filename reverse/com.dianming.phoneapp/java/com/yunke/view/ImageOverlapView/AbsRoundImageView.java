package com.yunke.view.ImageOverlapView;
abstract class AbsRoundImageView extends androidx.appcompat.widget.AppCompatImageView {
    private static final android.graphics.PorterDuffXfermode g;
    private android.graphics.Paint a;
    protected android.graphics.Path b;
    protected android.graphics.Path c;
    protected float d;
    protected int e;
    private android.graphics.Paint f;

    static AbsRoundImageView()
    {
        com.yunke.view.ImageOverlapView.AbsRoundImageView.g = new android.graphics.PorterDuffXfermode(android.graphics.PorterDuff$Mode.DST_IN);
        return;
    }

    public AbsRoundImageView(android.content.Context p3)
    {
        this(p3, 0, 0);
        return;
    }

    public AbsRoundImageView(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public AbsRoundImageView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.c(p2);
        super.init();
        return;
    }

    private void a(android.graphics.Canvas p3)
    {
        this.f.setStyle(android.graphics.Paint$Style.STROKE);
        this.f.setColor(this.e);
        p3.drawPath(this.c, this.f);
        return;
    }

    private void b(android.graphics.Canvas p7)
    {
        android.graphics.Paint v0_0 = this.getDrawable();
        try {
            if ((!this.isInEditMode()) && (v0_0 != null)) {
                android.graphics.Bitmap v1_0;
                if (!(v0_0 instanceof android.graphics.drawable.ColorDrawable)) {
                    v1_0 = android.graphics.Bitmap.createBitmap(v0_0.getIntrinsicWidth(), v0_0.getIntrinsicHeight(), android.graphics.Bitmap$Config.ARGB_8888);
                } else {
                    v1_0 = android.graphics.Bitmap.createBitmap(2, 2, android.graphics.Bitmap$Config.ARGB_8888);
                }
                int v2_3 = new android.graphics.Canvas(v1_0);
                v0_0.setBounds(0, 0, v2_3.getWidth(), v2_3.getHeight());
                v0_0.draw(v2_3);
                android.graphics.Paint v0_1 = this.getRoundBitmap();
                this.a.reset();
                this.a.setFilterBitmap(0);
                this.a.setXfermode(com.yunke.view.ImageOverlapView.AbsRoundImageView.g);
                v2_3.drawBitmap(v0_1, 0, 0, this.a);
                this.a.setXfermode(0);
                p7.drawBitmap(v1_0, 0, 0, this.a);
            }
        } catch (Exception) {
        }
        return;
    }

    private void init()
    {
        this.a = new android.graphics.Paint(1);
        this.b = new android.graphics.Path();
        this.c = new android.graphics.Path();
        android.widget.ImageView$ScaleType v0_2 = new android.graphics.Paint(1);
        this.f = v0_2;
        v0_2.setStrokeWidth(this.d);
        this.setScaleType(android.widget.ImageView$ScaleType.CENTER_CROP);
        return;
    }

    protected void c(android.util.AttributeSet p3)
    {
        if (p3 != null) {
            android.content.res.TypedArray v3_1 = this.getContext().obtainStyledAttributes(p3, com.yunke.enterprise.R$styleable.AbsRoundImageView);
            this.d = v3_1.getDimension(com.yunke.enterprise.R$styleable.AbsRoundImageView_round_borderWidth, 0);
            this.e = v3_1.getColor(com.yunke.enterprise.R$styleable.AbsRoundImageView_round_borderColor, 0);
            v3_1.recycle();
        }
        return;
    }

    protected abstract void d();

    protected abstract void e();

    protected android.graphics.Bitmap getRoundBitmap()
    {
        android.graphics.Bitmap v0_1 = android.graphics.Bitmap.createBitmap(this.getWidth(), this.getHeight(), android.graphics.Bitmap$Config.ARGB_8888);
        android.graphics.Canvas v1_2 = new android.graphics.Canvas(v0_1);
        android.graphics.Paint v2_0 = new android.graphics.Paint(1);
        v2_0.setColor(-1);
        v1_2.drawPath(this.b, v2_0);
        return v0_1;
    }

    protected void onDraw(android.graphics.Canvas p1)
    {
        this.b(p1);
        this.a(p1);
        return;
    }

    protected void onLayout(boolean p1, int p2, int p3, int p4, int p5)
    {
        this = super.onLayout(p1, p2, p3, p4, p5);
        if (p1) {
            this.d();
            this.e();
        }
        return;
    }
}
