package com.yunke.helper.ui.materialHome.view;
public final class MaterialNewsVideoGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int $stable = 8;
    private com.yunke.helper.ui.databinding.ItemMaterialNewsVideoBinding a;

    static MaterialNewsVideoGroupView()
    {
        return;
    }

    public MaterialNewsVideoGroupView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.initView();
        return;
    }

    private final void initView()
    {
        com.yunke.helper.ui.databinding.ItemMaterialNewsVideoBinding v0_2 = com.yunke.helper.ui.databinding.ItemMaterialNewsVideoBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_2;
        return;
    }

    public final android.view.View getItemView()
    {
        com.lihang.ShadowLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.lihang.ShadowLayout v0_2 = v0_0.item;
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

    public final void updateView(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "headUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        com.yunke.common.h v3_2 = com.yunke.common.h.a();
        android.content.Context v0_1 = this.getContext();
        android.widget.ImageView v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v3_2.i(v0_1, p4, v1_1.ivVideo);
        return;
    }

    public final void updateViewCenter(String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "headUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "url");
        android.content.Context v1 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "context");
        String v9_2 = this.a;
        if (v9_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_2 = 0;
        }
        android.widget.ImageView v3 = v9_2.ivVideo;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "binding.ivVideo");
        com.yunke.common.util.GlideUtils.z(com.yunke.common.util.GlideUtils.a, v1, p10, v3, 1084227584, 0, 16, 0);
        return;
    }
}
