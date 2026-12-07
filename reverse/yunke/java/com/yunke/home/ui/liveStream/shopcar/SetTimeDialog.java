package com.yunke.home.ui.liveStream.shopcar;
public final class SetTimeDialog extends com.lxj.xpopup.core.BottomPopupView {
    public com.yunke.home.databinding.DialogChangeShowCarTimeBinding A;
    public final java.util.List w;
    public final Long x;
    public final Long y;
    public com.yunke.home.ui.liveStream.shopcar.SetTimeDialog$a z;

    public SetTimeDialog(android.content.Context p2, java.util.List p3, Long p4, Long p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "existingTimeRanges");
        super(p2);
        super.w = p3;
        super.x = p4;
        super.y = p5;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.shopcar.SetTimeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.shopcar.SetTimeDialog.T(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.shopcar.SetTimeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.shopcar.SetTimeDialog.S(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.shopcar.SetTimeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.shopcar.SetTimeDialog.R(p0, p1);
        return;
    }

    public static final void R(com.yunke.home.ui.liveStream.shopcar.SetTimeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void S(com.yunke.home.ui.liveStream.shopcar.SetTimeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void T(com.yunke.home.ui.liveStream.shopcar.SetTimeDialog p9, android.view.View p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "this$0");
        com.yunke.home.ui.liveStream.shopcar.SetTimeDialog$a v10_3 = p9.A;
        String v0_0 = 0;
        if (v10_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v10_3 = 0;
        }
        com.yunke.home.ui.liveStream.shopcar.SetTimeDialog$a v10_2 = (v10_3.npStartHour.getValue() * 3600);
        long v2_0 = p9.A;
        if (v2_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        com.yunke.home.ui.liveStream.shopcar.SetTimeDialog$a v10_4 = (v10_2 + (v2_0.npStartMinute.getValue() * 60));
        long v2_4 = p9.A;
        if (v2_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_4 = 0;
        }
        long v2_7 = ((long) (v10_4 + v2_4.npStartSec.getValue()));
        com.yunke.home.ui.liveStream.shopcar.SetTimeDialog$a v10_6 = p9.A;
        if (v10_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v10_6 = 0;
        }
        com.yunke.home.ui.liveStream.shopcar.SetTimeDialog$a v10_9 = (v10_6.npEndHour.getValue() * 3600);
        String v4_0 = p9.A;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        com.yunke.home.ui.liveStream.shopcar.SetTimeDialog$a v10_10 = (v10_9 + (v4_0.npEndMinute.getValue() * 60));
        String v4_4 = p9.A;
        if (v4_4 != null) {
            v0_0 = v4_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v0_3 = ((long) (v10_10 + v0_0.npEndSec.getValue()));
        if (v2_7 < v0_3) {
            if ((v0_3 - v2_7) >= 15) {
                if (!p9.Q(v2_7, v0_3)) {
                    com.yunke.home.ui.liveStream.shopcar.SetTimeDialog$a v10_15 = p9.z;
                    if (v10_15 != null) {
                        v10_15.a(v2_7, v0_3);
                    }
                    p9.p();
                    return;
                } else {
                    android.content.Context v9_1 = p9.getContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "getContext(...)");
                    com.android.lib.base.utils.l.a.d(v9_1, "该时段与已存在的时段重叠，请重新选择");
                    return;
                }
            } else {
                android.content.Context v9_2 = p9.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "getContext(...)");
                com.android.lib.base.utils.l.a.d(v9_2, "起始和结束时间至少相差15秒");
                return;
            }
        } else {
            android.content.Context v9_3 = p9.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v9_3, "结束时间需大于开始时间");
            return;
        }
    }

    public void D()
    {
        super.D();
        com.shawnlin.numberpicker.NumberPicker v0_20 = com.yunke.home.databinding.DialogChangeShowCarTimeBinding.bind(this.findViewById(com.yunke.home.R$id.bottomSheet));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_20, "bind(...)");
        this.A = v0_20;
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.ivClose)).setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.a(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_btn)).setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.b(this));
        com.shawnlin.numberpicker.NumberPicker v0_18 = new java.util.ArrayList();
        java.util.ArrayList v2_0 = 0;
        while (v2_0 < 37) {
            int v3_5 = String.format(java.util.Locale.ROOT, "%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v2_0)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "format(...)");
            v0_18.add(v3_5);
            v2_0++;
        }
        java.util.ArrayList v2_2 = new java.util.ArrayList();
        int v3_3 = 0;
        while (v3_3 < 60) {
            int v7_2 = String.format(java.util.Locale.ROOT, "%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v3_3)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "format(...)");
            v2_2.add(v7_2);
            v3_3++;
        }
        int v3_7 = new String[0];
        int v3_9 = ((String[]) v0_18.toArray(v3_7));
        com.shawnlin.numberpicker.NumberPicker v1_15 = new String[0];
        com.shawnlin.numberpicker.NumberPicker v1_17 = ((String[]) v2_2.toArray(v1_15));
        int v4_1 = this.A;
        int v5_0 = 0;
        if (v4_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        v4_1.npStartHour.setDisplayedValues(v3_9);
        int v4_3 = this.A;
        if (v4_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_3 = 0;
        }
        v4_3.npEndHour.setDisplayedValues(v3_9);
        int v3_10 = this.A;
        if (v3_10 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_10 = 0;
        }
        v3_10.npStartMinute.setDisplayedValues(v1_17);
        int v3_12 = this.A;
        if (v3_12 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_12 = 0;
        }
        v3_12.npStartSec.setDisplayedValues(v1_17);
        int v3_14 = this.A;
        if (v3_14 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_14 = 0;
        }
        v3_14.npEndMinute.setDisplayedValues(v1_17);
        int v3_16 = this.A;
        if (v3_16 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_16 = 0;
        }
        v3_16.npEndSec.setDisplayedValues(v1_17);
        com.shawnlin.numberpicker.NumberPicker v1_19 = this.x;
        if (v1_19 != null) {
            long v8_6 = v1_19.longValue();
            com.shawnlin.numberpicker.NumberPicker v1_20 = ((int) (v8_6 / ((long) 3600)));
            long v8_7 = (v8_6 % ((long) 3600));
            int v4_5 = ((int) (v8_7 / ((long) 60)));
            long v8_9 = ((int) (v8_7 % ((long) 60)));
            if ((v1_20 >= null) && (v1_20 < v0_18.size())) {
                com.shawnlin.numberpicker.NumberPicker v9_0 = this.A;
                if (v9_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_0 = 0;
                }
                v9_0.npStartHour.setValue(v1_20);
            }
            if ((v4_5 >= 0) && (v4_5 < v2_2.size())) {
                com.shawnlin.numberpicker.NumberPicker v1_1 = this.A;
                if (v1_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_1 = 0;
                }
                v1_1.npStartMinute.setValue(v4_5);
            }
            if ((v8_9 >= 0) && (v8_9 < v2_2.size())) {
                com.shawnlin.numberpicker.NumberPicker v1_4 = this.A;
                if (v1_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_4 = 0;
                }
                v1_4.npStartSec.setValue(v8_9);
            }
        }
        com.shawnlin.numberpicker.NumberPicker v1_6 = this.y;
        if (v1_6 != null) {
            long v8_0 = v1_6.longValue();
            com.shawnlin.numberpicker.NumberPicker v1_8 = ((int) (v8_0 / ((long) 3600)));
            long v8_1 = (v8_0 % ((long) 3600));
            int v7_0 = ((int) (v8_1 / ((long) 60)));
            int v3_2 = ((int) (v8_1 % ((long) 60)));
            if ((v1_8 >= null) && (v1_8 < v0_18.size())) {
                com.shawnlin.numberpicker.NumberPicker v0_4 = this.A;
                if (v0_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_4 = 0;
                }
                v0_4.npEndHour.setValue(v1_8);
            }
            if ((v7_0 >= 0) && (v7_0 < v2_2.size())) {
                com.shawnlin.numberpicker.NumberPicker v0_7 = this.A;
                if (v0_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_7 = 0;
                }
                v0_7.npEndMinute.setValue(v7_0);
            }
            if ((v3_2 >= 0) && (v3_2 < v2_2.size())) {
                com.shawnlin.numberpicker.NumberPicker v0_11 = this.A;
                if (v0_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_11 = 0;
                }
                v0_11.npEndSec.setValue(v3_2);
            }
        }
        com.shawnlin.numberpicker.NumberPicker v0_13 = this.A;
        if (v0_13 != null) {
            v5_0 = v0_13;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v5_0.slBtn.setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.c(this));
        return;
    }

    public final boolean Q(long p7, long p9)
    {
        int v6_1 = this.w;
        if ((v6_1 == 0) || (!v6_1.isEmpty())) {
            int v6_3 = v6_1.iterator();
            while (v6_3.hasNext()) {
                long v1_1 = ((kotlin.Pair) v6_3.next());
                long v2_2 = ((Number) v1_1.component1()).longValue();
                if ((p7 < ((Number) v1_1.component2()).longValue()) && (v2_2 < p9)) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final com.yunke.home.ui.liveStream.shopcar.SetTimeDialog U(com.yunke.home.ui.liveStream.shopcar.SetTimeDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.z = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_change_show_car_time;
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
