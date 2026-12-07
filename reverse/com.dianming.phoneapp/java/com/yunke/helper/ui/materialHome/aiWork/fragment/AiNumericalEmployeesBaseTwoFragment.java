package com.yunke.helper.ui.materialHome.aiWork.fragment;
public final class AiNumericalEmployeesBaseTwoFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment$Companion g;
    public static final int h;
    private com.yunke.helper.ui.databinding.FragmentAiNumericalEmployeesItemBinding b;
    private boolean c;
    private String d;
    private boolean e;
    private com.yunke.repository.model.GetChooseEnterpriseBodyModel f;

    static AiNumericalEmployeesBaseTwoFragment()
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment.g = new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment$Companion(0);
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment.h = 8;
        return;
    }

    public AiNumericalEmployeesBaseTwoFragment()
    {
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment.u(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment.v(p0, p1);
        return;
    }

    public static final synthetic com.yunke.repository.model.GetChooseEnterpriseBodyModel o(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment p0)
    {
        return p0.f;
    }

    public static final synthetic boolean p(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment p0)
    {
        return p0.c;
    }

    public static final synthetic boolean q(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment p0)
    {
        return p0.t();
    }

    public static final synthetic void r(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment p0, int p1)
    {
        p0.w(p1);
        return;
    }

    private final void s()
    {
        androidx.viewpager2.widget.ViewPager2 v0_0 = this.b;
        com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment$initViewPager$2 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.vp.setAdapter(new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment$initViewPager$1(this));
        androidx.viewpager2.widget.ViewPager2 v0_1 = this.b;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.vp.registerOnPageChangeCallback(new com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment$initViewPager$2(this));
        return;
    }

    private final boolean t()
    {
        return android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId());
    }

    private static final void u(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        androidx.viewpager2.widget.ViewPager2 v0_2 = p0.w(0).b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.vp.setCurrentItem(0);
        return;
    }

    private static final void v(com.yunke.helper.ui.materialHome.aiWork.fragment.AiNumericalEmployeesBaseTwoFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        androidx.viewpager2.widget.ViewPager2 v0_2 = p0.w(1).b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.vp.setCurrentItem(1);
        return;
    }

    private final void w(int p8)
    {
        String v1_2 = new StringBuilder();
        v1_2.append("---left--");
        v1_2.append(p8);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        android.widget.ImageView v0_1 = this.b;
        com.yunke.helper.ui.databinding.FragmentAiNumericalEmployeesItemBinding v2_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v5_0;
        int v3 = 0;
        if (p8 != 0) {
            v5_0 = 0;
        } else {
            v5_0 = 1;
        }
        v0_1.tvEnterprise.setSelected(v5_0);
        android.widget.ImageView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        int v5_1;
        if (p8 != 1) {
            v5_1 = 0;
        } else {
            v5_1 = 1;
        }
        v0_3.tvMyTitle.setSelected(v5_1);
        android.widget.ImageView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        int v5_2;
        if (p8 != 0) {
            v5_2 = 0;
        } else {
            v5_2 = 1;
        }
        v0_5.tvEnterprise.setTypeface(0, v5_2);
        android.widget.ImageView v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        int v5_3;
        if (p8 != 1) {
            v5_3 = 0;
        } else {
            v5_3 = 1;
        }
        v0_7.tvMyTitle.setTypeface(0, v5_3);
        android.widget.ImageView v0_9 = this.b;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        int v6;
        if (p8 != 0) {
            v6 = 4;
        } else {
            v6 = 0;
        }
        v0_9.ivChooseEnterprise.setVisibility(v6);
        android.widget.ImageView v0_11 = this.b;
        if (v0_11 != null) {
            v2_0 = v0_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (p8 != 1) {
            v3 = 4;
        }
        v2_0.ivChooseMyTitle.setVisibility(v3);
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p2, android.view.ViewGroup p3, android.os.Bundle p4)
    {
        androidx.constraintlayout.widget.ConstraintLayout v2_13;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v2_6 = this.getArguments();
        String v3_1 = 0;
        if (v2_6 == null) {
            v2_13 = 0;
        } else {
            v2_13 = v2_6.getSerializable("chooseModel");
        }
        androidx.constraintlayout.widget.ConstraintLayout v2_1;
        if (!(v2_13 instanceof com.yunke.repository.model.GetChooseEnterpriseBodyModel)) {
            v2_1 = 0;
        } else {
            v2_1 = ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v2_13);
        }
        androidx.constraintlayout.widget.ConstraintLayout v2_3;
        this.f = v2_1;
        androidx.constraintlayout.widget.ConstraintLayout v2_2 = this.getArguments();
        if (v2_2 == null) {
            v2_3 = 0;
        } else {
            v2_3 = v2_2.getString("position");
        }
        androidx.constraintlayout.widget.ConstraintLayout v2_5;
        this.d = v2_3;
        androidx.constraintlayout.widget.ConstraintLayout v2_4 = this.getArguments();
        String v4_2 = 0;
        if (v2_4 == null) {
            v2_5 = 0;
        } else {
            v2_5 = v2_4.getBoolean("isFromGetDetails");
        }
        this.c = v2_5;
        androidx.constraintlayout.widget.ConstraintLayout v2_7 = this.getArguments();
        if (v2_7 != null) {
            v4_2 = v2_7.getBoolean("isOnlyOne");
        }
        this.e = v4_2;
        androidx.constraintlayout.widget.ConstraintLayout v2_10 = com.yunke.helper.ui.databinding.FragmentAiNumericalEmployeesItemBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "inflate(LayoutInflater.from(requireActivity()))");
        this.b = v2_10;
        if (v2_10 != null) {
            v3_1 = v2_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        return v3_1.getRoot();
    }

    public void onResume()
    {
        super.onResume();
        return;
    }

    public void onViewCreated(android.view.View p5, android.os.Bundle p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "view");
        super.onViewCreated(p5, p6);
        androidx.viewpager2.widget.ViewPager2 v5_5 = this.b;
        com.yunke.helper.ui.databinding.FragmentAiNumericalEmployeesItemBinding v6_1 = 0;
        if (v5_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_5 = 0;
        }
        int v1_1;
        if (!this.t()) {
            v1_1 = 0;
        } else {
            v1_1 = 8;
        }
        v5_5.clTable.setVisibility(v1_1);
        this.s();
        this.w(0);
        com.yunke.helper.jq.JQAiUtils.a.b();
        androidx.viewpager2.widget.ViewPager2 v5_2 = this.b;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        v5_2.clEnterprise.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.fragment.c(this));
        androidx.viewpager2.widget.ViewPager2 v5_4 = this.b;
        if (v5_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_4 = 0;
        }
        v5_4.clMyTitle.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.fragment.d(this));
        if (!this.t()) {
            if ((!this.c) || (!this.e)) {
                androidx.viewpager2.widget.ViewPager2 v5_11 = com.yunke.common.utils.b0.h("key_custody_time", "");
                if (!android.text.TextUtils.isEmpty(v5_11)) {
                    androidx.viewpager2.widget.ViewPager2 v5_13 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v5_11, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
                    if ((v5_13 != null) && (v5_13.i() != 1)) {
                        this.w(1);
                        androidx.viewpager2.widget.ViewPager2 v5_15 = this.b;
                        if (v5_15 != null) {
                            v6_1 = v5_15;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v6_1.vp.setCurrentItem(1);
                    }
                }
            } else {
                this.w(1);
                androidx.viewpager2.widget.ViewPager2 v5_17 = this.b;
                if (v5_17 != null) {
                    v6_1 = v5_17;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v6_1.vp.setCurrentItem(1);
                return;
            }
        }
        return;
    }
}
