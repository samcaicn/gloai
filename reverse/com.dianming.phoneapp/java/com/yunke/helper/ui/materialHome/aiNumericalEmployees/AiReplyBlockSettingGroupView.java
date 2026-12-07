package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiReplyBlockSettingGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.ViewAiReplyBlockChooseItemBinding a;
    private int b;

    static AiReplyBlockSettingGroupView()
    {
        return;
    }

    public AiReplyBlockSettingGroupView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        super.b = 1;
        super.initView();
        return;
    }

    public synthetic AiReplyBlockSettingGroupView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplyBlockSettingGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplyBlockSettingGroupView.f(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplyBlockSettingGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplyBlockSettingGroupView.e(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplyBlockSettingGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplyBlockSettingGroupView.g(p0, p1);
        return;
    }

    private static final void e(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplyBlockSettingGroupView p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "it");
        p1.h(p2);
        return;
    }

    private static final void f(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplyBlockSettingGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.a;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.setChooseNumber(v1_1.clBlockYes.getId());
        return;
    }

    private static final void g(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiReplyBlockSettingGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.a;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.setChooseNumber(v1_1.clBlockNo.getId());
        return;
    }

    private final void h(android.view.View p4)
    {
        com.lxj.xpopup.core.BasePopupView v4_3 = new com.lxj.xpopup.XPopup$Builder(this.getContext()).F(p4).S(Boolean.FALSE).Z(1).q0(j2.d.d).m0((p4.getWidth() / 2));
        android.content.Context v1_2 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "context");
        v4_3.r(new com.yunke.helper.dialog.MaterialAtViewDialog(v1_2, "状态蒙层显示是否生效必须满足以下条件：\n 1. 微信或企业微信开启对应能力\n 2. 托管没有选择任务\n 3. 回复平台只能是微信或企业微信，\n   需和已配置平台保持一致")).P();
        return;
    }

    private final void initView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = com.yunke.helper.ui.databinding.ViewAiReplyBlockChooseItemBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_1;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.n0 v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvBlockTitle.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.l0(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clBlockYes.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.m0(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.clBlockNo.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.n0(this));
        return;
    }

    private final void setChooseNumber(int p10)
    {
        java.util.List v0_0 = this.a;
        java.util.List v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        java.util.List v0_3 = v0_0.clBlockYes;
        java.util.List v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        java.util.List v0_2 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v0_3, v3_0.clBlockNo}));
        java.util.List v3_2 = this.a;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        java.util.List v3_3 = v3_2.tvBlockYes;
        int v4_0 = this.a;
        if (v4_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        java.util.List v3_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v3_3, v4_0.tvBlockNo}));
        int v4_2 = this.a;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        int v4_3 = v4_2.ivBlockYes;
        int v5_0 = this.a;
        if (v5_0 != 0) {
            v1_0 = v5_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v1_3 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v4_3, v1_0.ivBlockNo}));
        int v2_1 = v0_2.size();
        int v5_1 = 0;
        while (v5_1 < v2_1) {
            int v6_3;
            if (((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v5_1)).getId() != p10) {
                v6_3 = 0;
            } else {
                v6_3 = 1;
            }
            int v8;
            ((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v5_1)).setSelected(v6_3);
            ((android.widget.TextView) v3_5.get(v5_1)).setSelected(v6_3);
            android.widget.ImageView v7_4 = v1_3.get(v5_1);
            if (v6_3 == 0) {
                v8 = 8;
            } else {
                v8 = 0;
            }
            ((android.widget.ImageView) v7_4).setVisibility(v8);
            if (v6_3 != 0) {
                this.b = v5_1;
            }
            v5_1++;
        }
        return;
    }

    public final boolean getIsBlock()
    {
        if (this.b != 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void settingBean(boolean p3)
    {
        com.yunke.helper.ui.databinding.ViewAiReplyBlockChooseItemBinding v0 = 0;
        if (p3 == 0) {
            int v3_4 = this.a;
            if (v3_4 != 0) {
                v0 = v3_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            this.setChooseNumber(v0.clBlockNo.getId());
            return;
        } else {
            int v3_1 = this.a;
            if (v3_1 != 0) {
                v0 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            this.setChooseNumber(v0.clBlockYes.getId());
            return;
        }
    }
}
