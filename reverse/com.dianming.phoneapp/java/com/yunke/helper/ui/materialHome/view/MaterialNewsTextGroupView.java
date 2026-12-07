package com.yunke.helper.ui.materialHome.view;
public final class MaterialNewsTextGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int $stable = 8;
    private com.yunke.helper.ui.databinding.ItemMaterialNewsTextBinding a;

    static MaterialNewsTextGroupView()
    {
        return;
    }

    public MaterialNewsTextGroupView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.initView();
        return;
    }

    private final void initView()
    {
        com.yunke.helper.ui.databinding.ItemMaterialNewsTextBinding v0_2 = com.yunke.helper.ui.databinding.ItemMaterialNewsTextBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_2;
        return;
    }

    public final android.view.View getItemView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = v0_0.item;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "binding.item");
        return v0_2;
    }

    public final void hidePhoto()
    {
        android.widget.ImageView v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivHead.setVisibility(8);
        return;
    }

    public final void updateView(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "headUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        android.widget.TextView v2_2 = this.a;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        v2_2.tvNewsText.setText(p3);
        return;
    }
}
