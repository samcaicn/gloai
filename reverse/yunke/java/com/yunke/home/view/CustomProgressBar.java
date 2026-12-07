package com.yunke.home.view;
public final class CustomProgressBar extends android.view.View {
    public int a;
    public int b;
    public android.graphics.Bitmap c;
    public int d;
    public final android.graphics.Paint e;
    public final android.graphics.Paint f;
    public final android.graphics.RectF g;
    public final android.graphics.RectF h;
    public final float i;
    public final float j;
    public final float k;

    public CustomProgressBar(android.content.Context p3, android.util.AttributeSet p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "attrs");
        super(p3, p4);
        super.a = androidx.core.content.ContextCompat.getColor(p3, com.yunke.home.R$color.color_white);
        super.b = androidx.core.content.ContextCompat.getColor(p3, com.yunke.home.R$color.color_0375ff);
        super.c = android.graphics.BitmapFactory.decodeResource(super.getResources(), com.yunke.home.R$drawable.icon_jd_icon);
        int v4_5 = new android.graphics.Paint();
        v4_5.setColor(super.a);
        float v0_4 = android.graphics.Paint$Style.FILL;
        v4_5.setStyle(v0_4);
        super.e = v4_5;
        int v4_7 = new android.graphics.Paint();
        v4_7.setColor(super.b);
        v4_7.setStyle(v0_4);
        super.f = v4_7;
        super.g = new android.graphics.RectF();
        super.h = new android.graphics.RectF();
        super.i = super.a(7, p3);
        super.j = super.a(7, p3);
        super.k = super.a(3, p3);
        return;
    }

    public final float a(int p1, android.content.Context p2)
    {
        return (((float) p1) * p2.getResources().getDisplayMetrics().density);
    }

    public void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        int v0_0 = this.c;
        if (v0_0 != 0) {
            v0_0.recycle();
        }
        this.c = 0;
        return;
    }

    public void onDraw(android.graphics.Canvas p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "canvas");
        super.onDraw(p10);
        float v0_4 = ((float) this.getWidth());
        float v1_4 = ((float) this.getHeight());
        float v2_10 = this.k;
        android.graphics.Bitmap v4_0 = (v2_10 / ((float) 2));
        this.g.set(0, ((v1_4 - v2_10) / ((float) 2)), v0_4, ((v2_10 + v1_4) / ((float) 2)));
        p10.drawRoundRect(this.g, v4_0, v4_0, this.e);
        float v2_6 = ((((float) this.d) * v0_4) / ((float) 100));
        float v6_2 = this.k;
        this.h.set(0, ((v1_4 - v6_2) / ((float) 2)), v2_6, ((v6_2 + v1_4) / ((float) 2)));
        p10.drawRoundRect(this.h, v4_0, v4_0, this.f);
        android.graphics.Bitmap v4_1 = this.c;
        if (v4_1 != null) {
            float v5_6 = this.j;
            p10.drawBitmap(v4_1, kotlin.ranges.a.k((v2_6 - (v5_6 / ((float) 2))), 0, (v0_4 - v5_6)), (((v1_4 - this.i) / ((float) 2)) + ((this.i - ((float) v4_1.getHeight())) / ((float) 2))), 0);
        }
        return;
    }

    public final void setProgress(int p3)
    {
        this.d = kotlin.ranges.a.l(p3, 0, 100);
        this.invalidate();
        return;
    }
}
