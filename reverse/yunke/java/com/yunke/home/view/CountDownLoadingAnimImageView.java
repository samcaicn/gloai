package com.yunke.home.view;
public final class CountDownLoadingAnimImageView extends androidx.appcompat.widget.AppCompatImageView {
    public final kotlin.c a;

    public CountDownLoadingAnimImageView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public CountDownLoadingAnimImageView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public CountDownLoadingAnimImageView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        super.a = kotlin.d.a(new com.yunke.home.view.CountDownLoadingAnimImageView$animator$2(super));
        return;
    }

    public synthetic CountDownLoadingAnimImageView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    private final android.animation.ValueAnimator getAnimator()
    {
        android.animation.ValueAnimator v1_2 = this.a.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getValue(...)");
        return ((android.animation.ValueAnimator) v1_2);
    }

    public void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        return;
    }

    public void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        this.getAnimator().cancel();
        return;
    }

    public void onVisibilityChanged(android.view.View p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "changedView");
        super.onVisibilityChanged(p2, p3);
        if (p3 != 0) {
            this.getAnimator().cancel();
            return;
        } else {
            this.getAnimator().start();
            return;
        }
    }
}
