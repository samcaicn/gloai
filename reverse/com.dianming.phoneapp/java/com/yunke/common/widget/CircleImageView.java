package com.yunke.common.widget;
public class CircleImageView extends androidx.appcompat.widget.AppCompatImageView {
    private static final android.widget.ImageView$ScaleType t = None;
    private static final android.graphics.Bitmap$Config u = None;
    private static final int v = 2;
    private static final int w = 0;
    private static final int x = 4278190080;
    private static final int y = 0;
    private static final boolean z = False;
    private final android.graphics.RectF a;
    private final android.graphics.RectF b;
    private final android.graphics.Matrix c;
    private final android.graphics.Paint d;
    private final android.graphics.Paint e;
    private final android.graphics.Paint f;
    private int g;
    private int h;
    private int i;
    private android.graphics.Bitmap j;
    private android.graphics.BitmapShader k;
    private int l;
    private int m;
    private float n;
    private float o;
    private android.graphics.ColorFilter p;
    private boolean q;
    private boolean r;
    private boolean s;

    static CircleImageView()
    {
        com.yunke.common.widget.CircleImageView.t = android.widget.ImageView$ScaleType.CENTER_CROP;
        com.yunke.common.widget.CircleImageView.u = android.graphics.Bitmap$Config.ARGB_8888;
        return;
    }

    public CircleImageView(android.content.Context p1)
    {
        super(p1);
        super.a = new android.graphics.RectF();
        super.b = new android.graphics.RectF();
        super.c = new android.graphics.Matrix();
        super.d = new android.graphics.Paint();
        super.e = new android.graphics.Paint();
        super.f = new android.graphics.Paint();
        super.g = -16777216;
        super.h = 0;
        super.i = 0;
        super.init();
        return;
    }

    public CircleImageView(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public CircleImageView(android.content.Context p4, android.util.AttributeSet p5, int p6)
    {
        super(p4, p5, p6);
        super.a = new android.graphics.RectF();
        super.b = new android.graphics.RectF();
        super.c = new android.graphics.Matrix();
        super.d = new android.graphics.Paint();
        super.e = new android.graphics.Paint();
        super.f = new android.graphics.Paint();
        super.g = -16777216;
        super.h = 0;
        super.i = 0;
        android.content.res.TypedArray v4_1 = p4.obtainStyledAttributes(p5, com.yunke.enterprise.R$styleable.CircleImageView, p6, 0);
        super.h = v4_1.getDimensionPixelSize(com.yunke.enterprise.R$styleable.CircleImageView_civ_border_width, 0);
        super.g = v4_1.getColor(com.yunke.enterprise.R$styleable.CircleImageView_civ_border_color, -16777216);
        super.s = v4_1.getBoolean(com.yunke.enterprise.R$styleable.CircleImageView_civ_border_overlay, 0);
        super.i = v4_1.getColor(com.yunke.enterprise.R$styleable.CircleImageView_civ_fill_color, 0);
        v4_1.recycle();
        super.init();
        return;
    }

    private android.graphics.Bitmap a(android.graphics.drawable.Drawable p7)
    {
        if (p7 != null) {
            if (!(p7 instanceof android.graphics.drawable.BitmapDrawable)) {
                try {
                    android.graphics.Bitmap v1_0;
                    if (!(p7 instanceof android.graphics.drawable.ColorDrawable)) {
                        v1_0 = android.graphics.Bitmap.createBitmap(p7.getIntrinsicWidth(), p7.getIntrinsicHeight(), com.yunke.common.widget.CircleImageView.u);
                    } else {
                        v1_0 = android.graphics.Bitmap.createBitmap(2, 2, com.yunke.common.widget.CircleImageView.u);
                    }
                } catch (Exception) {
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

    private void c()
    {
        if (this.q) {
            if ((this.getWidth() != 0) || (this.getHeight() != 0)) {
                if (this.j != null) {
                    this.k = new android.graphics.BitmapShader(this.j, android.graphics.Shader$TileMode.CLAMP, android.graphics.Shader$TileMode.CLAMP);
                    this.d.setAntiAlias(1);
                    this.d.setShader(this.k);
                    this.e.setStyle(android.graphics.Paint$Style.STROKE);
                    this.e.setAntiAlias(1);
                    this.e.setColor(this.g);
                    this.e.setStrokeWidth(((float) this.h));
                    this.f.setStyle(android.graphics.Paint$Style.FILL);
                    this.f.setAntiAlias(1);
                    this.f.setColor(this.i);
                    this.m = this.j.getHeight();
                    this.l = this.j.getWidth();
                    this.b.set(0, 0, ((float) this.getWidth()), ((float) this.getHeight()));
                    this.o = Math.min(((this.b.height() - ((float) this.h)) / 1073741824), ((this.b.width() - ((float) this.h)) / 1073741824));
                    this.a.set(this.b);
                    if (!this.s) {
                        float v2_14 = this.h;
                        this.a.inset(((float) v2_14), ((float) v2_14));
                    }
                    this.n = Math.min((this.a.height() / 1073741824), (this.a.width() / 1073741824));
                    this.d();
                    this.invalidate();
                    return;
                } else {
                    this.invalidate();
                    return;
                }
            } else {
                return;
            }
        } else {
            this.r = 1;
            return;
        }
    }

    private void d()
    {
        android.graphics.BitmapShader v0_4;
        float v3_5;
        this.c.set(0);
        float v2_2 = 0;
        if ((((float) this.l) * this.a.height()) <= (this.a.width() * ((float) this.m))) {
            v0_4 = (this.a.width() / ((float) this.l));
            v3_5 = ((this.a.height() - (((float) this.m) * v0_4)) * 1056964608);
        } else {
            v0_4 = (this.a.height() / ((float) this.m));
            v3_5 = 0;
            v2_2 = ((this.a.width() - (((float) this.l) * v0_4)) * 1056964608);
        }
        this.c.setScale(v0_4, v0_4);
        android.graphics.RectF v4_7 = this.a;
        this.c.postTranslate((((float) ((int) (v2_2 + 1056964608))) + v4_7.left), (((float) ((int) (v3_5 + 1056964608))) + v4_7.top));
        this.k.setLocalMatrix(this.c);
        return;
    }

    private void init()
    {
        super.setScaleType(com.yunke.common.widget.CircleImageView.t);
        this.q = 1;
        if (this.r) {
            this.c();
            this.r = 0;
        }
        return;
    }

    public boolean b()
    {
        return this.s;
    }

    public int getBorderColor()
    {
        return this.g;
    }

    public int getBorderWidth()
    {
        return this.h;
    }

    public int getFillColor()
    {
        return this.i;
    }

    public android.widget.ImageView$ScaleType getScaleType()
    {
        return com.yunke.common.widget.CircleImageView.t;
    }

    protected void onDraw(android.graphics.Canvas p6)
    {
        if (this.j != null) {
            if (this.i != 0) {
                p6.drawCircle((((float) this.getWidth()) / 1073741824), (((float) this.getHeight()) / 1073741824), this.n, this.f);
            }
            p6.drawCircle((((float) this.getWidth()) / 1073741824), (((float) this.getHeight()) / 1073741824), this.n, this.d);
            if (this.h != 0) {
                p6.drawCircle((((float) this.getWidth()) / 1073741824), (((float) this.getHeight()) / 1073741824), this.o, this.e);
            }
        }
        return;
    }

    protected void onSizeChanged(int p1, int p2, int p3, int p4)
    {
        super.onSizeChanged(p1, p2, p3, p4);
        this.c();
        return;
    }

    public void setAdjustViewBounds(boolean p2)
    {
        if (p2 != null) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        } else {
            return;
        }
    }

    public void setBorderColor(int p2)
    {
        if (p2 != this.g) {
            this.g = p2;
            this.e.setColor(p2);
            this.invalidate();
            return;
        } else {
            return;
        }
    }

    public void setBorderColorResource(int p2)
    {
        this.setBorderColor(this.getContext().getResources().getColor(p2));
        return;
    }

    public void setBorderOverlay(boolean p2)
    {
        if (p2 != this.s) {
            this.s = p2;
            this.c();
            return;
        } else {
            return;
        }
    }

    public void setBorderWidth(int p2)
    {
        if (p2 != this.h) {
            this.h = p2;
            this.c();
            return;
        } else {
            return;
        }
    }

    public void setColorFilter(android.graphics.ColorFilter p2)
    {
        if (p2 != this.p) {
            this.p = p2;
            this.d.setColorFilter(p2);
            this.invalidate();
            return;
        } else {
            return;
        }
    }

    public void setFillColor(int p2)
    {
        if (p2 != this.i) {
            this.i = p2;
            this.f.setColor(p2);
            this.invalidate();
            return;
        } else {
            return;
        }
    }

    public void setFillColorResource(int p2)
    {
        this.setFillColor(this.getContext().getResources().getColor(p2));
        return;
    }

    public void setImageBitmap(android.graphics.Bitmap p1)
    {
        super.setImageBitmap(p1);
        this.j = p1;
        this.c();
        return;
    }

    public void setImageDrawable(android.graphics.drawable.Drawable p1)
    {
        super.setImageDrawable(p1);
        this.j = this.a(p1);
        this.c();
        return;
    }

    public void setImageResource(int p1)
    {
        super.setImageResource(p1);
        this.j = this.a(this.getDrawable());
        this.c();
        return;
    }

    public void setImageURI(android.net.Uri p1)
    {
        int v1_1;
        super.setImageURI(p1);
        if (p1 == 0) {
            v1_1 = 0;
        } else {
            v1_1 = this.a(this.getDrawable());
        }
        this.j = v1_1;
        this.c();
        return;
    }

    public void setScaleType(android.widget.ImageView$ScaleType p3)
    {
        if (p3 != com.yunke.common.widget.CircleImageView.t) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", new Object[] {p3})));
        } else {
            return;
        }
    }
}
