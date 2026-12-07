package com.yunke.helper.ui.materialHome.view;
public final class MaterialNewsVoiceRightGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int $stable = 8;
    private com.yunke.helper.ui.databinding.ItemMaterialNewsVoiceRightBinding binding;

    static MaterialNewsVoiceRightGroupView()
    {
        return;
    }

    public MaterialNewsVoiceRightGroupView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.initView();
        return;
    }

    private final void initView()
    {
        com.yunke.helper.ui.databinding.ItemMaterialNewsVoiceRightBinding v0_2 = com.yunke.helper.ui.databinding.ItemMaterialNewsVoiceRightBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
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
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_0.item;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "binding.item");
        return v0_2;
    }

    public final void setVoiceView(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "length");
        android.widget.TextView v0_1 = this.binding;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        android.widget.TextView v0_3 = v0_1.tvVoice;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p3);
        v1_1.append("\"");
        v0_3.setText(v1_1.toString());
        return;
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
        com.yunke.helper.ui.databinding.ItemMaterialNewsVoiceRightBinding v4_1 = this.binding;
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
}
