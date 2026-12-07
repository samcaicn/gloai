package com.yunke.material.adapter.provider.window;
public final class WindowQuickReplyImageProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {

    public WindowQuickReplyImageProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p9, com.yunke.common.net.entity.material.MaterialEntity p10)
    {
        int v10_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        if ((p10.getPics() == null) || (p10.getPics().size() <= 0)) {
            v10_1 = "";
        } else {
            v10_1 = ((String) p10.getPics().get(0));
        }
        com.yunke.common.util.GlideUtils.z(com.yunke.common.util.GlideUtils.a, this.getContext(), v10_1, ((android.widget.ImageView) p9.getView(com.yunke.material.R$id.iv_image)), 1084227584, 0, 16, 0);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.material.MaterialEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.getType();
    }

    public int getLayoutId()
    {
        return com.yunke.material.R$layout.item_window_quick_reply_image_provider;
    }
}
