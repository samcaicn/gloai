package com.yunke.helper.ui.materialHome.view;
public final class MaterialVideoGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ItemMaterialVideoBinding a;

    static MaterialVideoGroupView()
    {
        return;
    }

    public MaterialVideoGroupView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.initView();
        return;
    }

    public static synthetic void b(String p0, com.yunke.helper.ui.materialHome.view.MaterialVideoGroupView p1, android.view.View p2)
    {
        com.yunke.helper.ui.materialHome.view.MaterialVideoGroupView.c(p0, p1, p2);
        return;
    }

    private static final void c(String p2, com.yunke.helper.ui.materialHome.view.MaterialVideoGroupView p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$videoUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (!android.text.TextUtils.isEmpty(p2)) {
            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.l.b(1);
            android.content.Context v4_1 = p3.getContext();
            android.content.Intent v0_1 = new android.content.Intent();
            v0_1.putExtra("url", p2);
            v0_1.setClass(p3.getContext(), com.yunke.material.PlayVideoActivity);
            v4_1.startActivity(v0_1);
        }
        return;
    }

    private final void initView()
    {
        com.yunke.helper.ui.databinding.ItemMaterialVideoBinding v0_2 = com.yunke.helper.ui.databinding.ItemMaterialVideoBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_2;
        return;
    }

    public final void updateView(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "videoUrl");
        com.yunke.helper.ui.materialHome.view.d v1_2 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "context");
        android.widget.ImageView v2_0 = this.a;
        com.yunke.helper.ui.databinding.ItemMaterialVideoBinding v3 = 0;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        android.widget.ImageView v2_1 = v2_0.ivMaterialGroupMarketingVideo;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "binding.ivMaterialGroupMarketingVideo");
        com.yunke.common.util.GlideUtils.a.B(v1_2, p7, v2_1, 1082130432);
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.a;
        if (v0_1 != null) {
            v3 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.clGroupVideo.setOnClickListener(new com.yunke.helper.ui.materialHome.view.d(p7, this));
        return;
    }
}
