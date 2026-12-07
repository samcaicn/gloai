package com.yunke.home.ui.liveStream.interactivestrategy;
public final class MultiTypeSettingFragment extends com.google.android.material.bottomsheet.BottomSheetDialogFragment {
    public static final com.yunke.home.ui.liveStream.interactivestrategy.MultiTypeSettingFragment$Companion Companion;
    public final int a;
    public final j4.l b;
    public com.yunke.home.databinding.FragmentMultiTypeSettingBinding c;

    static MultiTypeSettingFragment()
    {
        com.yunke.home.ui.liveStream.interactivestrategy.MultiTypeSettingFragment.Companion = new com.yunke.home.ui.liveStream.interactivestrategy.MultiTypeSettingFragment$Companion(0);
        return;
    }

    public MultiTypeSettingFragment()
    {
        this(0, 0, 3, 0);
        return;
    }

    public MultiTypeSettingFragment(int p1, j4.l p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public synthetic MultiTypeSettingFragment(int p1, j4.l p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.liveStream.interactivestrategy.MultiTypeSettingFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.interactivestrategy.MultiTypeSettingFragment.x(p0, p1);
        return;
    }

    public static final void x(com.yunke.home.ui.liveStream.interactivestrategy.MultiTypeSettingFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        j4.l v2_1 = p1.b;
        if (v2_1 != null) {
            Integer v0_2 = p1.c;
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
        String v1_1 = com.yunke.home.databinding.FragmentMultiTypeSettingBinding.inflate(p1, p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "inflate(...)");
        this.c = v1_1;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        androidx.appcompat.widget.LinearLayoutCompat v0_1 = v1_1.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getRoot(...)");
        return v0_1;
    }

    public void onViewCreated(android.view.View p4, android.os.Bundle p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        super.onViewCreated(p4, p5);
        com.lihang.ShadowLayout v4_4 = this.c;
        com.yunke.home.ui.liveStream.interactivestrategy.j v5_1 = 0;
        if (v4_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        v4_4.np.setValue(this.a);
        com.lihang.ShadowLayout v4_1 = this.c;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        v4_1.np.setDisplayedValues(new String[] {this.getString(com.yunke.home.R$string.cool_time_multi_random), this.getString(com.yunke.home.R$string.cool_time_multi_sequence)}));
        com.lihang.ShadowLayout v4_3 = this.c;
        if (v4_3 != null) {
            v5_1 = v4_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v5_1.slBtn.setOnClickListener(new com.yunke.home.ui.liveStream.interactivestrategy.j(this));
        return;
    }
}
