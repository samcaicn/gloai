package com.yunke.material.adapter.provider;
public final class MarketingMaterialImageProvider$convert$1 extends com.yunke.common.view.adapter.NineGridImageViewAdapter {
    final synthetic com.yunke.common.view.NineGridImageView a;
    final synthetic com.yunke.common.net.entity.material.MaterialEntity b;

    MarketingMaterialImageProvider$convert$1(com.yunke.common.view.NineGridImageView p1, com.yunke.common.net.entity.material.MaterialEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public bridge synthetic void b(android.content.Context p1, android.widget.ImageView p2, Object p3)
    {
        this.d(p1, p2, ((String) p3));
        return;
    }

    public void c(android.content.Context p3, int p4, java.util.List p5)
    {
        com.lxj.xpopup.core.ImageViewerPopupView v3_5 = new com.lxj.xpopup.XPopup$Builder(p3).e0(1);
        android.widget.ImageView v5_4 = androidx.core.view.ViewGroupKt.get(this.a, p4);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_4, "null cannot be cast to non-null type android.widget.ImageView");
        v3_5.u(((android.widget.ImageView) v5_4), this.b.getPics().get(p4), new com.lxj.xpopup.util.e(com.yunke.material.R$drawable.default_image)).b0(0).d0(android.graphics.Color.parseColor("#000000")).P();
        return;
    }

    public void d(android.content.Context p10, android.widget.ImageView p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "t");
        kotlin.jvm.internal.Intrinsics.checkNotNull(p10);
        kotlin.jvm.internal.Intrinsics.checkNotNull(p11);
        com.yunke.common.util.GlideUtils.z(com.yunke.common.util.GlideUtils.a, p10, p12, p11, 1084227584, 0, 16, 0);
        return;
    }
}
