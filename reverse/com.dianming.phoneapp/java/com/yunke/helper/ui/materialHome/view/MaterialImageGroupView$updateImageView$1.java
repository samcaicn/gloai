package com.yunke.helper.ui.materialHome.view;
public final class MaterialImageGroupView$updateImageView$1 extends com.yunke.common.view.adapter.NineGridImageViewAdapter {
    final synthetic com.yunke.helper.ui.materialHome.view.MaterialImageGroupView a;
    final synthetic java.util.List b;

    MaterialImageGroupView$updateImageView$1(com.yunke.helper.ui.materialHome.view.MaterialImageGroupView p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.materialHome.view.MaterialImageGroupView p0, com.lxj.xpopup.core.ImageViewerPopupView p1, int p2)
    {
        com.yunke.helper.ui.materialHome.view.MaterialImageGroupView$updateImageView$1.f(p0, p1, p2);
        return;
    }

    private static final void f(com.yunke.helper.ui.materialHome.view.MaterialImageGroupView p1, com.lxj.xpopup.core.ImageViewerPopupView p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "popupView");
        android.widget.ImageView v1_4 = com.yunke.helper.ui.materialHome.view.MaterialImageGroupView.b(p1);
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        android.widget.ImageView v1_1 = v1_4.image;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "binding.image");
        android.widget.ImageView v1_2 = androidx.core.view.ViewGroupKt.get(v1_1, p3);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2, "null cannot be cast to non-null type android.widget.ImageView");
        p2.p0(((android.widget.ImageView) v1_2));
        return;
    }

    public bridge synthetic void b(android.content.Context p1, android.widget.ImageView p2, Object p3)
    {
        this.e(p1, p2, ((String) p3));
        return;
    }

    public void c(android.content.Context p7, int p8, java.util.List p9)
    {
        com.lxj.xpopup.XPopup$Builder v0_1 = new com.lxj.xpopup.XPopup$Builder(p7);
        com.lxj.xpopup.core.ImageViewerPopupView v7_5 = com.yunke.helper.ui.materialHome.view.MaterialImageGroupView.b(this.a);
        if (v7_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_5 = 0;
        }
        com.lxj.xpopup.core.ImageViewerPopupView v7_7 = v7_5.image;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_7, "binding.image");
        com.lxj.xpopup.core.ImageViewerPopupView v7_1 = androidx.core.view.ViewGroupKt.get(v7_7, p8);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v7_1, "null cannot be cast to non-null type android.widget.ImageView");
        v0_1.s(((android.widget.ImageView) v7_1), p8, this.b, new com.yunke.helper.ui.materialHome.view.a(this.a), new com.lxj.xpopup.util.e()).P();
        return;
    }

    public void e(android.content.Context p10, android.widget.ImageView p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "t");
        kotlin.jvm.internal.Intrinsics.checkNotNull(p10);
        kotlin.jvm.internal.Intrinsics.checkNotNull(p11);
        com.yunke.common.util.GlideUtils.z(com.yunke.common.util.GlideUtils.a, p10, p12, p11, 1084227584, 0, 16, 0);
        return;
    }
}
