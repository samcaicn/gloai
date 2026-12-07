package com.yunke.material.adapter.provider.window;
public final class WindowQuickReplyLinkProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {

    public WindowQuickReplyLinkProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p12, com.yunke.common.net.entity.material.MaterialEntity p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "item");
        int v1_1 = p13.getRemark();
        if (v1_1 == 0) {
            v1_1 = "";
        }
        int v0_3;
        p12.setText(com.yunke.material.R$id.tv_link_desc, v1_1);
        if (android.text.TextUtils.isEmpty(p13.getTitle())) {
            v0_3 = p13.getLinkUrl();
        } else {
            v0_3 = p13.getTitle();
        }
        p12.setText(com.yunke.material.R$id.tv_link_title, v0_3);
        android.widget.ImageView v6_1 = ((android.widget.ImageView) p12.getView(com.yunke.material.R$id.iv_link));
        if (android.text.TextUtils.isEmpty(p13.getImagePath())) {
            v6_1.setImageResource(com.yunke.helper.material.R$drawable.icon_link);
            return;
        } else {
            int v5;
            android.content.Context v4 = this.getContext();
            int v12_5 = p13.getImagePath();
            if (v12_5 != 0) {
                v5 = v12_5;
            } else {
                v5 = "";
            }
            com.yunke.common.util.GlideUtils.z(com.yunke.common.util.GlideUtils.a, v4, v5, v6_1, 1084227584, 0, 16, 0);
            return;
        }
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
        return com.yunke.material.R$layout.item_window_quick_reply_link_provider;
    }
}
