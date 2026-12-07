package com.yunke.helper.ui.materialHome.view;
public final class MaterialNewsPicRightGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int $stable = 8;
    private com.yunke.helper.ui.databinding.ItemMaterialNewsPicRightBinding binding;
    private final boolean isShow;

    static MaterialNewsPicRightGroupView()
    {
        return;
    }

    public MaterialNewsPicRightGroupView(android.content.Context p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.isShow = p3;
        super.initView();
        return;
    }

    public synthetic MaterialNewsPicRightGroupView(android.content.Context p1, boolean p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.materialHome.view.MaterialNewsPicRightGroupView p0, String p1, android.view.View p2)
    {
        com.yunke.helper.ui.materialHome.view.MaterialNewsPicRightGroupView.updateView$lambda$0(p0, p1, p2);
        return;
    }

    private final void initView()
    {
        com.yunke.helper.ui.databinding.ItemMaterialNewsPicRightBinding v0_2 = com.yunke.helper.ui.databinding.ItemMaterialNewsPicRightBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = v0_2;
        return;
    }

    private static final void updateView$lambda$0(com.yunke.helper.ui.materialHome.view.MaterialNewsPicRightGroupView p1, String p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$url");
        com.lxj.xpopup.XPopup$Builder v3_3 = new com.lxj.xpopup.XPopup$Builder(p1.getContext());
        com.lxj.xpopup.core.ImageViewerPopupView v1_2 = p1.binding;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        v3_3.u(v1_2.ivPic, p2, new com.lxj.xpopup.util.e()).P();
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
        com.yunke.helper.ui.databinding.ItemMaterialNewsPicRightBinding v4_1 = this.binding;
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

    public final void updateView(String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "headUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "url");
        com.yunke.helper.ui.materialHome.view.b v0_3 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "context");
        android.widget.ImageView v1_0 = this.binding;
        com.yunke.helper.ui.databinding.ItemMaterialNewsPicRightBinding v2 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        android.widget.ImageView v1_1 = v1_0.ivPic;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "binding.ivPic");
        com.yunke.common.util.GlideUtils.a.m(v0_3, p7, v1_1);
        if (this.isShow) {
            android.widget.ImageView v6_3 = this.binding;
            if (v6_3 != null) {
                v2 = v6_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.ivPic.setOnClickListener(new com.yunke.helper.ui.materialHome.view.b(this, p7));
        }
        return;
    }
}
