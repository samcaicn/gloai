package com.yunke.helper.widget;
public class CircleBorderImageView extends android.widget.ImageView {
    private static final int p = 0;
    private static final int q = 0;
    private static final android.widget.ImageView$ScaleType r = None;
    private static final android.graphics.Bitmap$Config s = None;
    private static final int t = 1;
    private final android.graphics.RectF a;
    private final android.graphics.RectF b;
    private final android.graphics.Matrix c;
    private final android.graphics.Paint d;
    private final android.graphics.Paint e;
    private int f;
    private int g;
    private android.graphics.Bitmap h;
    private android.graphics.BitmapShader i;
    private int j;
    private int k;
    private float l;
    private float m;
    private boolean n;
    private boolean o;

    static CircleBorderImageView()
    {
        com.yunke.helper.widget.CircleBorderImageView.r = android.widget.ImageView$ScaleType.CENTER_CROP;
        com.yunke.helper.widget.CircleBorderImageView.s = android.graphics.Bitmap$Config.ARGB_8888;
        return;
    }

    public CircleBorderImageView(android.content.Context p1)
    {
        super(p1);
        super.a = new android.graphics.RectF();
        super.b = new android.graphics.RectF();
        super.c = new android.graphics.Matrix();
        super.d = new android.graphics.Paint();
        super.e = new android.graphics.Paint();
        super.f = 0;
        super.g = 0;
        return;
    }

    public CircleBorderImageView(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public CircleBorderImageView(android.content.Context p3, android.util.AttributeSet p4, int p5)
    {
        super(p3, p4, p5);
        super.a = new android.graphics.RectF();
        super.b = new android.graphics.RectF();
        super.c = new android.graphics.Matrix();
        super.d = new android.graphics.Paint();
        super.e = new android.graphics.Paint();
        super.f = 0;
        super.g = 0;
        super.setScaleType(com.yunke.helper.widget.CircleBorderImageView.r);
        boolean v3_1 = p3.obtainStyledAttributes(p4, com.yunke.helper.ui.R$styleable.CircleBorderImageView, p5, 0);
        super.g = v3_1.getDimensionPixelSize(1, 0);
        super.f = v3_1.getColor(0, 0);
        v3_1.recycle();
        super.n = 1;
        if (super.o) {
            super.b();
            super.o = 0;
        }
        return;
    }

    private android.graphics.Bitmap a(android.graphics.drawable.Drawable p7)
    {
        if (p7 != null) {
            if (!(p7 instanceof android.graphics.drawable.BitmapDrawable)) {
                try {
                    android.graphics.Bitmap v1_0;
                    if (!(p7 instanceof android.graphics.drawable.ColorDrawable)) {
                        v1_0 = android.graphics.Bitmap.createBitmap(p7.getIntrinsicWidth(), p7.getIntrinsicHeight(), com.yunke.helper.widget.CircleBorderImageView.s);
                    } else {
                        v1_0 = android.graphics.Bitmap.createBitmap(1, 1, com.yunke.helper.widget.CircleBorderImageView.s);
                    }
                } catch (OutOfMemoryError) {
                    return 0;
                }
                android.graphics.Canvas v2_2 = new android.graphics.Canvas(v1_0);
                p7.setBounds(0, 0, v2_2.getWidth(), v2_2.getHeight());
                p7.draw(v2_2);
                return v1_0;
            } else {
                return ((android.graphics.drawable.BitmapDrawable) p7).getBitmap();
            }
        } else {
            return 0;
        }
    }

    private void b()
    {
        if (this.n) {
            if (this.h != null) {
                this.i = new android.graphics.BitmapShader(this.h, android.graphics.Shader$TileMode.CLAMP, android.graphics.Shader$TileMode.CLAMP);
                this.d.setAntiAlias(1);
                this.d.setShader(this.i);
                this.e.setStyle(android.graphics.Paint$Style.STROKE);
                this.e.setAntiAlias(1);
                this.e.setColor(this.f);
                this.e.setStrokeWidth(((float) this.g));
                this.k = this.h.getHeight();
                this.j = this.h.getWidth();
                this.b.set(0, 0, ((float) this.getWidth()), ((float) this.getHeight()));
                this.m = Math.min(((this.b.height() - ((float) this.g)) / 1073741824), ((this.b.width() - ((float) this.g)) / 1073741824));
                float v2_9 = this.g;
                this.a.set(((float) v2_9), ((float) v2_9), (this.b.width() - ((float) this.g)), (this.b.height() - ((float) this.g)));
                this.l = Math.min((this.a.height() / 1073741824), (this.a.width() / 1073741824));
                this.c();
                this.invalidate();
                return;
            } else {
                return;
            }
        } else {
            this.o = 1;
            return;
        }
    }

    private void c()
    {
        android.graphics.BitmapShader v0_4;
        float v3_5;
        this.c.set(0);
        float v2_2 = 0;
        if ((((float) this.j) * this.a.height()) <= (this.a.width() * ((float) this.k))) {
            v0_4 = (this.a.width() / ((float) this.j));
            v3_5 = ((this.a.height() - (((float) this.k) * v0_4)) * 1056964608);
        } else {
            v0_4 = (this.a.height() / ((float) this.k));
            v3_5 = 0;
            v2_2 = ((this.a.width() - (((float) this.j) * v0_4)) * 1056964608);
        }
        this.c.setScale(v0_4, v0_4);
        int v4_7 = this.g;
        this.c.postTranslate(((float) (((int) (v2_2 + 1056964608)) + v4_7)), ((float) (((int) (v3_5 + 1056964608)) + v4_7)));
        this.i.setLocalMatrix(this.c);
        return;
    }

    public int getBorderColor()
    {
        return this.f;
    }

    public int getBorderWidth()
    {
        return this.g;
    }

    public android.widget.ImageView$ScaleType getScaleType()
    {
        return com.yunke.helper.widget.CircleBorderImageView.r;
    }

    protected void onDraw(android.graphics.Canvas p5)
    {
        if (this.getDrawable() != null) {
            p5.drawCircle(((float) (this.getWidth() / 2)), ((float) (this.getHeight() / 2)), this.l, this.d);
            p5.drawCircle(((float) (this.getWidth() / 2)), ((float) (this.getHeight() / 2)), this.m, this.e);
            return;
        } else {
            return;
        }
    }

    protected void onSizeChanged(int p1, int p2, int p3, int p4)
    {
        super.onSizeChanged(p1, p2, p3, p4);
        this.b();
        return;
    }

    public void setBorderColor(int p2)
    {
        if (p2 != this.f) {
            this.f = p2;
            this.e.setColor(p2);
            this.invalidate();
            return;
        } else {
            return;
        }
    }

    public void setBorderWidth(int p2)
    {
        if (p2 != this.g) {
            this.g = p2;
            this.b();
            return;
        } else {
            return;
        }
    }

    public void setImageBitmap(android.graphics.Bitmap p1)
    {
        super.setImageBitmap(p1);
        this.h = p1;
        this.b();
        return;
    }

    public void setImageDrawable(android.graphics.drawable.Drawable p1)
    {
        super.setImageDrawable(p1);
        this.h = this.a(p1);
        this.b();
        return;
    }

    public void setImageResource(int p1)
    {
        super.setImageResource(p1);
        this.h = this.a(this.getDrawable());
        this.b();
        return;
    }

    public void setScaleType(android.widget.ImageView$ScaleType p3)
    {
        if (p3 != com.yunke.helper.widget.CircleBorderImageView.r) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", new Object[] {p3})));
        } else {
            return;
        }
    }
}
