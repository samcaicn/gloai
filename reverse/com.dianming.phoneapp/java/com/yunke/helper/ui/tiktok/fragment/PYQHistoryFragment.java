package com.yunke.helper.ui.tiktok.fragment;
public final class PYQHistoryFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.FragmentPyqHistoryBinding b;

    static PYQHistoryFragment()
    {
        return;
    }

    public PYQHistoryFragment()
    {
        return;
    }

    private final void m()
    {
        return;
    }

    public final void n()
    {
        return;
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentPyqHistoryBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireContext()))");
        this.b = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }

    public void onResume()
    {
        super.onResume();
        try {
            this.requireActivity().getWindow().addFlags(-2080374784);
            this.requireActivity().getWindow().setNavigationBarColor(this.getResources().getColor(2131099695, 0));
            this.requireActivity().getWindow().getDecorView().setSystemUiVisibility(8192);
        } catch (Exception) {
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.n();
        this.m();
        return;
    }
}
