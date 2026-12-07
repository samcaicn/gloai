package com.yunke.home.ui.liveStream.quicklive;
public final class ChooseTimerDialog extends com.lxj.xpopup.core.BottomPopupView {
    public com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog$a w;
    public com.yunke.home.databinding.DialogChooseStartTimeBinding x;

    public ChooseTimerDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog.Q(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog.P(p0, p1);
        return;
    }

    public static final void P(com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void Q(com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog p8, android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        String v9_2 = p8.x;
        String v0_0 = 0;
        if (v9_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_2 = 0;
        }
        String v9_1 = v9_2.npStartDate.getValue();
        Object[] v2_0 = java.util.Calendar.getInstance();
        timber.log.Timber$a v3 = timber.log.Timber.a;
        String v4_1 = new StringBuilder();
        v4_1.append("dateIndex：");
        v4_1.append(v9_1);
        long v6_0 = new Object[0];
        v3.a(v4_1.toString(), v6_0);
        v2_0.add(6, v9_1);
        String v9_3 = p8.x;
        if (v9_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_3 = 0;
        }
        v2_0.set(11, v9_3.npStartHour.getValue());
        String v9_6 = p8.x;
        if (v9_6 != null) {
            v0_0 = v9_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_0.set(12, v0_0.npStartMinute.getValue());
        v2_0.set(13, 0);
        v2_0.set(14, 0);
        String v0_2 = v2_0.getTimeInMillis();
        if (v0_2 >= System.currentTimeMillis()) {
            String v9_14 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.ROOT).format(new java.util.Date(v2_0.getTimeInMillis()));
            Object[] v2_2 = new StringBuilder();
            v2_2.append("save: ");
            v2_2.append(v9_14);
            Object[] v2_3 = new Object[0];
            v3.a(v2_2.toString(), v2_3);
            com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog$a v8_1 = p8.w;
            if (v8_1 != null) {
                v8_1.a(v0_2);
            }
            return;
        } else {
            com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog$a v8_2 = p8.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v8_2, "选择的时间需大于当前时间");
            return;
        }
    }

    public void D()
    {
        super.D();
        android.widget.Button v0_7 = com.yunke.home.databinding.DialogChooseStartTimeBinding.bind(this.findViewById(com.yunke.home.R$id.bottomSheet));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "bind(...)");
        this.x = v0_7;
        com.yunke.home.ui.liveStream.quicklive.y v1_0 = 0;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.x(this));
        android.widget.Button v0_9 = this.x;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        String[] v3_2 = v0_9.tvMyTask;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "tvMyTask");
        x.c.n(v3_2, 0, new com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog$onCreate$2(this), 1, 0);
        android.widget.Button v0_13 = new java.util.ArrayList();
        String[] v3_4 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.ROOT);
        String[] v4_2 = java.util.Calendar.getInstance();
        com.shawnlin.numberpicker.NumberPicker v6_0 = 0;
        while (v6_0 < 30) {
            String[] v7_3 = v3_4.format(v4_2.getTime());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "format(...)");
            v0_13.add(v7_3);
            v4_2.add(6, 1);
            v6_0++;
        }
        String[] v3_6 = v4_2.get(11);
        String[] v4_3 = v4_2.get(12);
        com.shawnlin.numberpicker.NumberPicker v6_5 = new java.util.ArrayList();
        String[] v7_1 = 0;
        int v10 = 0;
        while (v7_1 < 24) {
            int v11_2 = String.format(java.util.Locale.ROOT, "%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v7_1)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_2, "format(...)");
            v6_5.add(v11_2);
            if (v3_6 == v7_1) {
                v10 = v7_1;
            }
            v7_1++;
        }
        String[] v3_8 = new java.util.ArrayList();
        String[] v7_0 = 0;
        int v11_0 = 0;
        while (v7_0 < 60) {
            String v13_1 = String.format(java.util.Locale.ROOT, "%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v7_0)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_1, "format(...)");
            v3_8.add(v13_1);
            if (v4_3 == v7_0) {
                v11_0 = v7_0;
            }
            v7_0++;
        }
        String[] v4_4 = new String[0];
        String[] v4_6 = ((String[]) v6_5.toArray(v4_4));
        com.shawnlin.numberpicker.NumberPicker v6_6 = new String[0];
        String[] v3_10 = ((String[]) v3_8.toArray(v6_6));
        com.shawnlin.numberpicker.NumberPicker v6_7 = this.x;
        if (v6_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_7 = 0;
        }
        String[] v7_7 = new String[0];
        v6_7.npStartDate.setDisplayedValues(((String[]) v0_13.toArray(v7_7)));
        android.widget.Button v0_16 = this.x;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.npStartHour.setDisplayedValues(v4_6);
        android.widget.Button v0_18 = this.x;
        if (v0_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        v0_18.npStartMinute.setDisplayedValues(v3_10);
        android.widget.Button v0_20 = this.x;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.npStartHour.setValue(v10);
        android.widget.Button v0_1 = this.x;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.npStartMinute.setValue(v11_0);
        android.widget.Button v0_3 = this.x;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.npStartDate.setValue(0);
        android.widget.Button v0_5 = this.x;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.btnCommit.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.y(this));
        return;
    }

    public final com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog R(com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_choose_start_time;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
