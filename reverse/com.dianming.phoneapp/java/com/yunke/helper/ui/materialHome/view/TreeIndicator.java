package com.yunke.helper.ui.materialHome.view;
public final class TreeIndicator extends android.view.View {
    public static final int l = 8;
    private final android.graphics.Paint a;
    private final android.graphics.RectF b;
    private float c;
    private final android.graphics.Paint d;
    private android.graphics.RectF e;
    private int f;
    private int g;
    private int h;
    private int i;
    private float j;
    private float k;

    static TreeIndicator()
    {
        return;
    }

    public TreeIndicator(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public TreeIndicator(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public TreeIndicator(android.content.Context p11, android.util.AttributeSet p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "context");
        super(p11, p12, p13);
        android.graphics.Paint v13_2 = new android.graphics.Paint(1);
        super.a = v13_2;
        super.b = new android.graphics.RectF();
        android.graphics.Paint v1_1 = new android.graphics.Paint(1);
        super.d = v1_1;
        super.e = new android.graphics.RectF();
        super.g = android.graphics.Color.parseColor("#e5e5e5");
        super.h = android.graphics.Color.parseColor("#00E6FF");
        super.i = android.graphics.Color.parseColor("#0047FF");
        super.j = 1056964608;
        int v11_1 = p11.obtainStyledAttributes(p12, com.yunke.helper.ui.R$styleable.TreeIndicator);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_1, "context.obtainStyledAttr….styleable.TreeIndicator)");
        super.g = v11_1.getColor(0, super.g);
        super.h = v11_1.getColor(2, super.h);
        super.i = v11_1.getColor(1, super.i);
        v11_1.recycle();
        v13_2.setColor(super.g);
        int v11_3 = android.graphics.Paint$Style.FILL;
        v13_2.setStyle(v11_3);
        v1_1.setStyle(v11_3);
        v1_1.setShader(new android.graphics.LinearGradient(0, 0, ((float) super.f), 0, super.h, super.i, android.graphics.Shader$TileMode.CLAMP));
        return;
    }

    public synthetic TreeIndicator(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic void a(androidx.recyclerview.widget.RecyclerView p0, com.yunke.helper.ui.materialHome.view.TreeIndicator p1, android.view.View p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10)
    {
        com.yunke.helper.ui.materialHome.view.TreeIndicator.c(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    private static final void c(androidx.recyclerview.widget.RecyclerView p0, com.yunke.helper.ui.materialHome.view.TreeIndicator p1, android.view.View p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$recyclerView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.setRatio(((((float) p0.computeHorizontalScrollExtent()) * 1065353216) / ((float) p0.computeHorizontalScrollRange())));
        return;
    }

    private final void setRatio(float p1)
    {
        this.j = p1;
        this.invalidate();
        return;
    }

    public final void b(androidx.recyclerview.widget.RecyclerView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "recyclerView");
        p2.addOnScrollListener(new com.yunke.helper.ui.materialHome.view.TreeIndicator$bindRecyclerView$1(this));
        p2.addOnLayoutChangeListener(new com.yunke.helper.ui.materialHome.view.o(p2, this));
        return;
    }

    public final void d(int p9, int p10)
    {
        this.h = p9;
        this.i = p10;
        this.d.setShader(new android.graphics.LinearGradient(0, 0, ((float) this.f), 0, this.h, this.i, android.graphics.Shader$TileMode.CLAMP));
        this.invalidate();
        return;
    }

    public final float getProgress()
    {
        return this.k;
    }

    protected void onDraw(android.graphics.Canvas p14)
    {
        super.onDraw(p14);
        try {
            if (p14 == null) {
                android.graphics.RectF v0_6 = this.f;
                android.graphics.Paint v2_3 = this.j;
                android.graphics.RectF v3_2 = this.b;
                float v6 = (v3_2.left + ((((float) v0_6) * (1065353216 - v2_3)) * this.k));
                float v8 = (v6 + (((float) v0_6) * v2_3));
                this.e.set(v6, v3_2.top, v8, v3_2.bottom);
                this.d.setShader(new android.graphics.LinearGradient(v6, 0, v8, 0, this.h, this.i, android.graphics.Shader$TileMode.CLAMP));
                if (p14 != null) {
                    p14.drawRoundRect(this.e, this.c, this.c, this.d);
                }
            } else {
                p14.drawRoundRect(this.b, this.c, this.c, this.a);
            }
        } catch (Exception) {
        }
        return;
    }

    protected void onSizeChanged(int p1, int p2, int p3, int p4)
    {
        super.onSizeChanged(p1, p2, p3, p4);
        this.f = p1;
        this.b.set(0, 0, ((float) p1), ((float) p2));
        this.c = (((float) p2) / 1073741824);
        return;
    }

    public final void setBgColor(int p2)
    {
        this.a.setColor(p2);
        this.invalidate();
        return;
    }

    public final void setProgress(float p1)
    {
        this.k = p1;
        this.invalidate();
        return;
    }
}
