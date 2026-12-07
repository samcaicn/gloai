package com.yunke.home.view;
public final class CustomLinearProgressIndicator extends com.google.android.material.progressindicator.LinearProgressIndicator {
    public android.graphics.Bitmap a;

    public CustomLinearProgressIndicator(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "attrs");
        super(p2, p3);
        super.a = android.graphics.BitmapFactory.decodeResource(super.getResources(), com.yunke.home.R$drawable.icon_play);
        return;
    }

    public void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        int v0_0 = this.a;
        if (v0_0 != 0) {
            v0_0.recycle();
        }
        this.a = 0;
        return;
    }

    public void onDraw(android.graphics.Canvas p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "canvas");
        super.onDraw(p5);
        android.graphics.Bitmap v0_1 = this.a;
        if (v0_1 != null) {
            p5.drawBitmap(v0_1, (((float) ((this.getProgress() * this.getWidth()) / this.getMax())) - ((float) (v0_1.getWidth() / 2))), (((float) (this.getHeight() - v0_1.getHeight())) / 1073741824), 0);
        }
        return;
    }
}
