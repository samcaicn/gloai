package com.yunke.home.view;
public final class PlatformDownloadView extends androidx.constraintlayout.widget.ConstraintLayout {
    public final com.yunke.home.databinding.LayoutPlatformProgressBinding a;
    public com.yunke.home.view.MaterialState b;

    public PlatformDownloadView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public PlatformDownloadView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public PlatformDownloadView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        com.yunke.home.view.MaterialState v2_3 = com.yunke.home.databinding.LayoutPlatformProgressBinding.inflate(x.c.f(super), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "inflate(...)");
        super.a = v2_3;
        super.b = com.yunke.home.view.MaterialState.INIT;
        return;
    }

    public synthetic PlatformDownloadView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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
}
