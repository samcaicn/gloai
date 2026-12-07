package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class SetDurationDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final long w;
    public com.yunke.home.databinding.DialogStudioSetDurationBinding x;

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.studio.dialog.SetDurationDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.SetDurationDialog.Q(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.studio.dialog.SetDurationDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.SetDurationDialog.P(p0, p1);
        return;
    }

    public static final void P(com.yunke.home.ui.liveStream.quicklive.studio.dialog.SetDurationDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void Q(com.yunke.home.ui.liveStream.quicklive.studio.dialog.SetDurationDialog p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        com.android.lib.base.utils.l v5_3 = p4.x;
        String v0_0 = 0;
        if (v5_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_3 = 0;
        }
        com.android.lib.base.utils.l v5_2 = (v5_3.npStartHour.getValue() * 3600);
        long v2_0 = p4.x;
        if (v2_0 != 0) {
            v0_0 = v2_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (((long) (v5_2 + (v0_0.npStartMinute.getValue() * 60))) >= 300) {
            p4.p();
            return;
        } else {
            android.content.Context v4_1 = p4.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v4_1, "直播时长至少需要5分钟");
            return;
        }
    }

    public void D()
    {
        super.D();
        android.widget.Button v0_9 = com.yunke.home.databinding.DialogStudioSetDurationBinding.bind(this.findViewById(com.yunke.home.R$id.bottomSheet));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "bind(...)");
        this.x = v0_9;
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.ivClose)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.d1(this));
        android.widget.Button v0_4 = new java.util.ArrayList();
        int v2_0 = 0;
        while (v2_0 < 48) {
            int v3_1 = String.format(java.util.Locale.ROOT, "%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v2_0)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "format(...)");
            v0_4.add(v3_1);
            v2_0++;
        }
        int v2_2 = new java.util.ArrayList();
        int v3_3 = 0;
        while (v3_3 < 60) {
            String v7_4 = String.format(java.util.Locale.ROOT, "%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v3_3)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "format(...)");
            v2_2.add(v7_4);
            v3_3++;
        }
        int v3_4 = new String[0];
        android.widget.Button v0_7 = ((String[]) v0_4.toArray(v3_4));
        int v3_5 = new String[0];
        int v2_4 = ((String[]) v2_2.toArray(v3_5));
        int v3_6 = this.x;
        com.yunke.home.databinding.DialogStudioSetDurationBinding v4_1 = 0;
        if (v3_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_6 = 0;
        }
        v3_6.npStartHour.setDisplayedValues(v0_7);
        android.widget.Button v0_8 = this.x;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.npStartMinute.setDisplayedValues(v2_4);
        int v2_5 = this.w;
        android.widget.Button v0_12 = ((int) (v2_5 / ((long) 3600)));
        int v2_8 = (((int) (v2_5 % ((long) 3600))) / 60);
        int v3_8 = this.x;
        if (v3_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_8 = 0;
        }
        v3_8.npStartHour.setValue(kotlin.ranges.a.l(v0_12, 0, 47));
        android.widget.Button v0_14 = this.x;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.npStartMinute.setValue(kotlin.ranges.a.l(v2_8, 0, 59));
        android.widget.Button v0_16 = this.x;
        if (v0_16 != null) {
            v4_1 = v0_16;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v4_1.btnCommit.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.e1(this));
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_studio_set_duration;
    }

    public int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
