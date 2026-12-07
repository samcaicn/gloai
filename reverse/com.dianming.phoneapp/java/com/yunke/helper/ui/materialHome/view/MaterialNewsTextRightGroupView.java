package com.yunke.helper.ui.materialHome.view;
public final class MaterialNewsTextRightGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int $stable = 8;
    private com.yunke.helper.ui.databinding.ItemMaterialNewsTextRightBinding binding;

    static MaterialNewsTextRightGroupView()
    {
        return;
    }

    public MaterialNewsTextRightGroupView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.initView();
        return;
    }

    private final void initView()
    {
        com.yunke.helper.ui.databinding.ItemMaterialNewsTextRightBinding v0_2 = com.yunke.helper.ui.databinding.ItemMaterialNewsTextRightBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = v0_2;
        return;
    }

    public final android.view.View getItemView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.binding;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_0.clTextBase;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "binding.clTextBase");
        return v0_2;
    }

    public final void showMsgType(boolean p6)
    {
        com.yunke.common.util.GlideUtils v0_0 = this.binding;
        android.widget.ImageView v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v6_1;
        v0_0.ivType.setVisibility(0);
        android.app.Application v3_0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "mContext");
        if (p6 == 0) {
            v6_1 = 2131232365;
        } else {
            v6_1 = 2131232367;
        }
        com.yunke.helper.ui.databinding.ItemMaterialNewsTextRightBinding v4_1 = this.binding;
        if (v4_1 != null) {
            v1_0 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.ImageView v1_1 = v1_0.ivType;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "binding.ivType");
        com.yunke.common.util.GlideUtils.a.q(v3_0, v6_1, v1_1);
        return;
    }

    public final void updateView(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "headUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        android.widget.TextView v2_2 = this.binding;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        v2_2.tvNewsText.setText(p3);
        return;
    }
}
