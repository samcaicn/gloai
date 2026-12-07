package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class y0 {
    public static final com.yunke.home.ui.liveStream.quicklive.studio.dialog.y0 a;

    static y0()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.y0.a = new com.yunke.home.ui.liveStream.quicklive.studio.dialog.y0();
        return;
    }

    private y0()
    {
        return;
    }

    public static synthetic void a(android.widget.ImageView p0, String p1, String p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.y0.e(p0, p1, p2, p3);
        return;
    }

    public static final void c(android.widget.SeekBar p2, android.widget.TextView p3, int p4)
    {
        String v4_1 = kotlin.ranges.a.l(p4, 0, 1000);
        p2.setProgress(v4_1);
        String v2_3 = new StringBuilder();
        v2_3.append(v4_1);
        v2_3.append("ms");
        p3.setText(v2_3.toString());
        return;
    }

    public static final void e(android.widget.ImageView p8, String p9, String p10, android.view.View p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "$content");
        new y1.a$a(p8.getContext()).b(p9, p10, "", "知道了", 0, 0, 1).J();
        return;
    }

    public final void b(android.view.View p4, j4.a p5, j4.l p6, j4.a p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "rootView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "getDelayMs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "setDelayMs");
        android.widget.SeekBar v0_5 = ((android.widget.SeekBar) p4.findViewById(com.yunke.home.R$id.seekBarSpeakerDelay));
        if (v0_5 != null) {
            android.widget.TextView v1_2 = ((android.widget.TextView) p4.findViewById(com.yunke.home.R$id.tvSpeakerDelayValue));
            if (v1_2 != null) {
                com.yunke.home.ui.liveStream.quicklive.studio.dialog.y0.c(v0_5, v1_2, ((Number) p5.invoke()).intValue());
                this.d(((android.widget.ImageView) p4.findViewById(com.yunke.home.R$id.ivSpeakerDelayTip)), "音频延时", "延时输出音频，确保渲染时音画同步。仅渲染时生效，搭建时无效果。");
                com.yunke.home.ui.liveStream.quicklive.studio.dialog.y0$a v3_1 = new com.yunke.home.ui.liveStream.quicklive.studio.dialog.y0$a;
                v3_1(v1_2, p6, p7);
                v0_5.setOnSeekBarChangeListener(v3_1);
                return;
            }
        }
        return;
    }

    public final void d(android.widget.ImageView p1, String p2, String p3)
    {
        if (p1 != null) {
            this = new com.yunke.home.ui.liveStream.quicklive.studio.dialog.x0;
            this(p1, p2, p3);
            p1.setOnClickListener(this);
            return;
        } else {
            return;
        }
    }
}
