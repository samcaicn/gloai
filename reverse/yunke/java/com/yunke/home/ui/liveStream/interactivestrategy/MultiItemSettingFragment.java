package com.yunke.home.ui.liveStream.interactivestrategy;
public final class MultiItemSettingFragment extends com.google.android.material.bottomsheet.BottomSheetDialogFragment {
    public static final com.yunke.home.ui.liveStream.interactivestrategy.MultiItemSettingFragment$Companion Companion;
    public final int a;
    public final String[] b;
    public final j4.l c;
    public com.yunke.home.databinding.FragmentMultiTypeSettingBinding d;

    static MultiItemSettingFragment()
    {
        com.yunke.home.ui.liveStream.interactivestrategy.MultiItemSettingFragment.Companion = new com.yunke.home.ui.liveStream.interactivestrategy.MultiItemSettingFragment$Companion(0);
        return;
    }

    public MultiItemSettingFragment(int p2, String[] p3, j4.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "displayedValues");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public static synthetic void w(com.yunke.home.ui.liveStream.interactivestrategy.MultiItemSettingFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.interactivestrategy.MultiItemSettingFragment.x(p0, p1);
        return;
    }

    public static final void x(com.yunke.home.ui.liveStream.interactivestrategy.MultiItemSettingFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        j4.l v2_1 = p1.c;
        if (v2_1 != null) {
            Integer v0_2 = p1.d;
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
        this.d = v1_1;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        androidx.appcompat.widget.LinearLayoutCompat v0_1 = v1_1.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getRoot(...)");
        return v0_1;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        com.lihang.ShadowLayout v3_6 = this.d;
        com.yunke.home.ui.liveStream.interactivestrategy.i v4_1 = 0;
        if (v3_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_6 = 0;
        }
        v3_6.np.setValue(this.a);
        com.lihang.ShadowLayout v3_1 = this.d;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        v3_1.np.setDisplayedValues(this.b);
        com.lihang.ShadowLayout v3_3 = this.d;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        v3_3.np.setMaxValue((this.b.length - 1));
        com.lihang.ShadowLayout v3_5 = this.d;
        if (v3_5 != null) {
            v4_1 = v3_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v4_1.slBtn.setOnClickListener(new com.yunke.home.ui.liveStream.interactivestrategy.i(this));
        return;
    }
}
