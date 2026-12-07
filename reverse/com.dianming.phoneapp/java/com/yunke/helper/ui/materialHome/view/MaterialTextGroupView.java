package com.yunke.helper.ui.materialHome.view;
public final class MaterialTextGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ItemMaterialTextBinding a;

    static MaterialTextGroupView()
    {
        return;
    }

    public MaterialTextGroupView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.initView();
        return;
    }

    private final void initView()
    {
        com.yunke.helper.ui.databinding.ItemMaterialTextBinding v0_2 = com.yunke.helper.ui.databinding.ItemMaterialTextBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_2;
        return;
    }

    public final void b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvText.setText(p2);
        return;
    }
}
