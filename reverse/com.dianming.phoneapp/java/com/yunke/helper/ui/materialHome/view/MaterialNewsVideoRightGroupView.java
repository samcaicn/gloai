package com.yunke.helper.ui.materialHome.view;
public final class MaterialNewsVideoRightGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int $stable = 8;
    private com.yunke.helper.ui.databinding.ItemMaterialNewsVideoRightBinding binding;
    private final boolean isShow;

    static MaterialNewsVideoRightGroupView()
    {
        return;
    }

    public MaterialNewsVideoRightGroupView(android.content.Context p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.isShow = p3;
        super.initView();
        return;
    }

    public synthetic MaterialNewsVideoRightGroupView(android.content.Context p1, boolean p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.materialHome.view.MaterialNewsVideoRightGroupView p0, String p1, android.view.View p2)
    {
        com.yunke.helper.ui.materialHome.view.MaterialNewsVideoRightGroupView.updateView$lambda$1(p0, p1, p2);
        return;
    }

    private final void initView()
    {
        android.widget.ImageView v0_2 = com.yunke.helper.ui.databinding.ItemMaterialNewsVideoRightBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = v0_2;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.ivVideo.setScaleType(android.widget.ImageView$ScaleType.CENTER_CROP);
        return;
    }

    private static final void updateView$lambda$1(com.yunke.helper.ui.materialHome.view.MaterialNewsVideoRightGroupView p2, String p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$url");
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.l.b(1);
        android.content.Context v4_3 = p2.getContext();
        android.content.Intent v0_0 = new android.content.Intent();
        v0_0.putExtra("url", p3);
        v0_0.setClass(p2.getContext(), com.yunke.material.PlayVideoActivity);
        v4_3.startActivity(v0_0);
        return;
    }

    public final android.view.View getItemView()
    {
        com.lihang.ShadowLayout v0_0 = this.binding;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.lihang.ShadowLayout v0_2 = v0_0.item;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "binding.item");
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
        com.yunke.helper.ui.databinding.ItemMaterialNewsVideoRightBinding v4_1 = this.binding;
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

    public final void updateView(String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "headUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "url");
        android.widget.ImageView v5_6 = com.yunke.common.h.a();
        com.yunke.helper.ui.materialHome.view.c v0_3 = this.getContext();
        android.widget.ImageView v1_0 = this.binding;
        com.yunke.helper.ui.databinding.ItemMaterialNewsVideoRightBinding v2 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        v5_6.i(v0_3, p6, v1_0.ivVideo);
        if ((this.isShow) && (!android.text.TextUtils.isEmpty(p6))) {
            android.widget.ImageView v5_4 = this.binding;
            if (v5_4 != null) {
                v2 = v5_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.ivVideo.setOnClickListener(new com.yunke.helper.ui.materialHome.view.c(this, p6));
        }
        return;
    }
}
