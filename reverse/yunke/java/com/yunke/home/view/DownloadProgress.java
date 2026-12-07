package com.yunke.home.view;
public final class DownloadProgress extends androidx.constraintlayout.widget.ConstraintLayout {
    public final com.yunke.home.databinding.LayoutDownloadProgressBinding a;
    public int b;

    public DownloadProgress(android.content.Context p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, 0, 0, 0, 14, 0);
        return;
    }

    public DownloadProgress(android.content.Context p9, android.util.AttributeSet p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, 0, 0, 12, 0);
        return;
    }

    public DownloadProgress(android.content.Context p9, android.util.AttributeSet p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, p11, 0, 8, 0);
        return;
    }

    public DownloadProgress(android.content.Context p2, android.util.AttributeSet p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4, p5);
        com.yunke.home.databinding.LayoutDownloadProgressBinding v2_2 = com.yunke.home.databinding.LayoutDownloadProgressBinding.inflate(x.c.f(super), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "inflate(...)");
        super.a = v2_2;
        return;
    }

    public synthetic DownloadProgress(android.content.Context p2, android.util.AttributeSet p3, int p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic void a(com.yunke.home.view.DownloadProgress p0, int p1)
    {
        com.yunke.home.view.DownloadProgress.b(p0, p1);
        return;
    }

    public static final void b(com.yunke.home.view.DownloadProgress p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "this$0");
        p9.a.pbDownload.setProgress(p10);
        int v0_12 = p9.a.tvProgress;
        android.widget.TextView v1_5 = new StringBuilder();
        v1_5.append("素材下载");
        v1_5.append(p10);
        v1_5.append("%");
        v0_12.setText(v1_5.toString());
        int v2_0 = Math.min(((int) (((float) (p9.a.pbDownload.getWidth() * p9.a.pbDownload.getProgress())) / 1120403456)), (p9.a.pbDownload.getWidth() - p9.a.tvProgress.getWidth()));
        android.widget.TextView v1_3 = p9.a.tvProgress;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "tvProgress");
        x.c.l(v1_3, v2_0, 0, 0, 0, 0, 16, 0);
        return;
    }

    public final void setProgress(int p2)
    {
        this.b = p2;
        this.post(new com.yunke.home.view.g(this, p2));
        return;
    }
}
