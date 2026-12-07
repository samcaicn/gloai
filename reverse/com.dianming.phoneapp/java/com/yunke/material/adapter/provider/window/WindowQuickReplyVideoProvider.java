package com.yunke.material.adapter.provider.window;
public final class WindowQuickReplyVideoProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {

    public WindowQuickReplyVideoProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p10, com.yunke.common.net.entity.material.MaterialEntity p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "item");
        android.content.Context v2 = this.getContext();
        int v11_1 = p11.getVideoUrl();
        if (v11_1 == 0) {
            v11_1 = "";
        }
        com.yunke.common.util.GlideUtils.z(com.yunke.common.util.GlideUtils.a, v2, v11_1, ((android.widget.ImageView) p10.getView(com.yunke.material.R$id.iv_video)), 1084227584, 0, 16, 0);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.material.MaterialEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO.getType();
    }

    public int getLayoutId()
    {
        return com.yunke.material.R$layout.item_window_quick_reply_video_provider;
    }
}
