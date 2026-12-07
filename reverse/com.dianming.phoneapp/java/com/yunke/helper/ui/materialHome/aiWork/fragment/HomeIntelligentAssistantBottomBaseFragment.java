package com.yunke.helper.ui.materialHome.aiWork.fragment;
public final class HomeIntelligentAssistantBottomBaseFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomBaseBinding b;

    static HomeIntelligentAssistantBottomBaseFragment()
    {
        return;
    }

    public HomeIntelligentAssistantBottomBaseFragment()
    {
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomBaseFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomBaseFragment.r(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomBaseFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomBaseFragment.q(p0, p1);
        return;
    }

    public static final synthetic void o(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomBaseFragment p0, int p1)
    {
        p0.s(p1);
        return;
    }

    private final void p()
    {
        androidx.viewpager2.widget.ViewPager2 v0_0 = this.b;
        com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomBaseFragment$initViewPager$2 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.vp.setAdapter(new com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomBaseFragment$initViewPager$1(this));
        androidx.viewpager2.widget.ViewPager2 v0_1 = this.b;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.vp.registerOnPageChangeCallback(new com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomBaseFragment$initViewPager$2(this));
        return;
    }

    private static final void q(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomBaseFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        androidx.viewpager2.widget.ViewPager2 v0_2 = p0.s(0).b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.vp.setCurrentItem(0);
        return;
    }

    private static final void r(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomBaseFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        androidx.viewpager2.widget.ViewPager2 v0_2 = p0.s(1).b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.vp.setCurrentItem(1);
        return;
    }

    private final void s(int p8)
    {
        android.widget.ImageView v0_0 = this.b;
        com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomBaseBinding v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v5_0;
        int v3 = 0;
        if (p8 != 0) {
            v5_0 = 0;
        } else {
            v5_0 = 1;
        }
        v0_0.tvTab1.setSelected(v5_0);
        android.widget.ImageView v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v5_1;
        if (p8 != 1) {
            v5_1 = 0;
        } else {
            v5_1 = 1;
        }
        v0_1.tvTab2.setSelected(v5_1);
        android.widget.ImageView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        int v5_2;
        if (p8 != 0) {
            v5_2 = 0;
        } else {
            v5_2 = 1;
        }
        v0_3.tvTab1.setTypeface(0, v5_2);
        android.widget.ImageView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        int v5_3;
        if (p8 != 1) {
            v5_3 = 0;
        } else {
            v5_3 = 1;
        }
        v0_5.tvTab2.setTypeface(0, v5_3);
        android.widget.ImageView v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        int v6;
        if (p8 != 0) {
            v6 = 4;
        } else {
            v6 = 0;
        }
        v0_7.ivChooseTab1.setVisibility(v6);
        android.widget.ImageView v0_9 = this.b;
        if (v0_9 != null) {
            v2 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (p8 != 1) {
            v3 = 4;
        }
        v2.ivChooseTab2.setVisibility(v3);
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_1 = com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomBaseBinding.inflate(p1, p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "inflate(inflater, container, false)");
        this.b = v1_1;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = v1_1.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.root");
        return v1_2;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        this.p();
        this.s(0);
        androidx.constraintlayout.widget.ConstraintLayout v3_1 = this.b;
        com.yunke.helper.ui.materialHome.aiWork.fragment.o v4_1 = 0;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        v3_1.clTable.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.fragment.n(this));
        androidx.constraintlayout.widget.ConstraintLayout v3_3 = this.b;
        if (v3_3 != null) {
            v4_1 = v3_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v4_1.clTab2.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.fragment.o(this));
        return;
    }
}
