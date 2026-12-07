package com.yunke.helper.ui.window.frag;
public final class EnterpriseInformationFragment extends com.yunke.view.YunkeBaseFragment {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.TestFloat2Binding e;

    static EnterpriseInformationFragment()
    {
        return;
    }

    public EnterpriseInformationFragment()
    {
        return;
    }

    public void n()
    {
        return;
    }

    public android.view.View o()
    {
        android.widget.FrameLayout v0_2 = com.yunke.helper.ui.databinding.TestFloat2Binding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.e = v0_2;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        android.widget.FrameLayout v0_3 = v0_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "binding.root");
        return v0_3;
    }
}
