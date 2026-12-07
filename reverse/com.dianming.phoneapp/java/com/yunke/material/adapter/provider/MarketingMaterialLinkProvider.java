package com.yunke.material.adapter.provider;
public final class MarketingMaterialLinkProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {

    public MarketingMaterialLinkProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.common.net.entity.material.MaterialEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        int v0_5 = ((android.widget.ImageView) p5.getView(com.yunke.material.R$id.iv_link_thumb));
        com.yunke.common.h v1 = com.yunke.common.h.a();
        android.content.Context v2 = this.getContext();
        String v3 = p6.getImagePath();
        if (v3 == null) {
            v3 = "";
        }
        v1.i(v2, v3, v0_5);
        p5.setText(com.yunke.material.R$id.tv_content_link, p6.getTitle());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.material.MaterialEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK.getType();
    }

    public int getLayoutId()
    {
        return com.yunke.material.R$layout.item_material_link_provider;
    }
}
