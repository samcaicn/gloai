package com.yunke.helper.ui.materialHome.view;
public final class MaterialLinkGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ItemMaterialLinkBinding a;

    static MaterialLinkGroupView()
    {
        return;
    }

    public MaterialLinkGroupView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.initView();
        return;
    }

    private final void initView()
    {
        com.yunke.helper.ui.databinding.ItemMaterialLinkBinding v0_2 = com.yunke.helper.ui.databinding.ItemMaterialLinkBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_2;
        return;
    }

    public final void updateView(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "videoUrl");
        return;
    }
}
