package com.yunke.helper.ui.materialHome.view;
public final class MaterialImageGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ItemMaterialImageBinding a;

    static MaterialImageGroupView()
    {
        return;
    }

    public MaterialImageGroupView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.initView();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ItemMaterialImageBinding b(com.yunke.helper.ui.materialHome.view.MaterialImageGroupView p0)
    {
        return p0.a;
    }

    private final void initView()
    {
        com.yunke.helper.ui.databinding.ItemMaterialImageBinding v0_2 = com.yunke.helper.ui.databinding.ItemMaterialImageBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_2;
        return;
    }

    public final void c(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "pics");
        com.yunke.helper.ui.databinding.ItemMaterialImageBinding v1_2 = new StringBuilder();
        v1_2.append("--pics--");
        v1_2.append(p5);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        com.yunke.common.view.NineGridImageView v0_1 = this.a;
        com.yunke.helper.ui.databinding.ItemMaterialImageBinding v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.image.setAdapter(new com.yunke.helper.ui.materialHome.view.MaterialImageGroupView$updateImageView$1(this, p5));
        com.yunke.common.view.NineGridImageView v0_4 = this.a;
        if (v0_4 != null) {
            v1_0 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.image.setImagesData(p5);
        return;
    }
}
