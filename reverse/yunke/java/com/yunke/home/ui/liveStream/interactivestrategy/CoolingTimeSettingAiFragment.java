package com.yunke.home.ui.liveStream.interactivestrategy;
public final class CoolingTimeSettingAiFragment extends com.google.android.material.bottomsheet.BottomSheetDialogFragment {
    public static final com.yunke.home.ui.liveStream.interactivestrategy.CoolingTimeSettingAiFragment$Companion Companion;
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final int e;
    public final j4.l f;
    public com.yunke.home.databinding.FragmentCoolTimeSettingTwoBinding g;

    static CoolingTimeSettingAiFragment()
    {
        com.yunke.home.ui.liveStream.interactivestrategy.CoolingTimeSettingAiFragment.Companion = new com.yunke.home.ui.liveStream.interactivestrategy.CoolingTimeSettingAiFragment$Companion(0);
        return;
    }

    public CoolingTimeSettingAiFragment()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public CoolingTimeSettingAiFragment(int p1, int p2, int p3, boolean p4, int p5, j4.l p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        return;
    }

    public synthetic CoolingTimeSettingAiFragment(int p2, int p3, int p4, boolean p5, int p6, j4.l p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 10;
        }
        if ((p8 & 2) != 0) {
            p3 = 1;
        }
        if ((p8 & 4) != 0) {
            p4 = 40;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 10;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.liveStream.interactivestrategy.CoolingTimeSettingAiFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.interactivestrategy.CoolingTimeSettingAiFragment.x(p0, p1);
        return;
    }

    public static final void x(com.yunke.home.ui.liveStream.interactivestrategy.CoolingTimeSettingAiFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        j4.l v2_1 = p1.f;
        if (v2_1 != null) {
            Integer v0_2 = p1.g;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v2_1.invoke(Integer.valueOf(v0_2.np.getValue()));
        }
        p1.dismiss();
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setStyle(1, com.yunke.home.R$style.BottomDialog);
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        String v1_1 = com.yunke.home.databinding.FragmentCoolTimeSettingTwoBinding.inflate(p1, p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "inflate(...)");
        this.g = v1_1;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        androidx.appcompat.widget.LinearLayoutCompat v0_1 = v1_1.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getRoot(...)");
        return v0_1;
    }

    public void onViewCreated(android.view.View p5, android.os.Bundle p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "view");
        super.onViewCreated(p5, p6);
        try {
            com.lihang.ShadowLayout v5_7 = this.g;
            com.yunke.home.ui.liveStream.interactivestrategy.a v6_1 = 0;
        } catch (Exception) {
            return;
        }
        if (v5_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_7 = 0;
        }
        v5_7.np.setMinValue(this.b);
        com.lihang.ShadowLayout v5_1 = this.g;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        v5_1.np.setMaxValue(this.c);
        com.lihang.ShadowLayout v5_3 = this.g;
        if (v5_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_3 = 0;
        }
        v5_3.np.setValue(this.a);
        com.lihang.ShadowLayout v5_6 = new java.util.ArrayList();
        int v1_3 = this.b;
        String[] v2_0 = this.c;
        if (v1_3 <= v2_0) {
            while(true) {
                if ((v1_3 != this.b) || (!this.d)) {
                    v5_6.add(String.valueOf((this.e * v1_3)));
                } else {
                    v5_6.add("关闭");
                }
                if (v1_3 == v2_0) {
                    break;
                }
                v1_3++;
            }
        }
        int v1_4 = this.g;
        if (v1_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        String[] v2_2 = new String[0];
        v1_4.np.setDisplayedValues(((String[]) v5_6.toArray(v2_2)));
        com.lihang.ShadowLayout v5_10 = this.g;
        if (v5_10 != null) {
            v6_1 = v5_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v6_1.slBtn.setOnClickListener(new com.yunke.home.ui.liveStream.interactivestrategy.a(this));
        return;
    }
}
