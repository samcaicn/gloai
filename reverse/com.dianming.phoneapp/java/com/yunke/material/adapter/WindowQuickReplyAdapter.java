package com.yunke.material.adapter;
public final class WindowQuickReplyAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {

    public WindowQuickReplyAdapter()
    {
        super(0, 1, 0);
        super.addItemProvider(new com.yunke.material.adapter.provider.window.WindowQuickReplyTextProvider());
        super.addItemProvider(new com.yunke.material.adapter.provider.window.WindowQuickReplyImageProvider());
        super.addItemProvider(new com.yunke.material.adapter.provider.window.WindowQuickReplyVideoProvider());
        super.addItemProvider(new com.yunke.material.adapter.provider.window.WindowQuickReplyLinkProvider());
        super.addItemProvider(new com.yunke.material.adapter.provider.window.WindowQuickReplyFileProvider());
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.common.net.entity.material.MaterialEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        super.convert(p3, p4);
        p3.setGone(com.yunke.material.R$id.cl_title, android.text.TextUtils.isEmpty(p4.getReplyTitle()));
        String v4_1 = p4.getReplyTitle();
        if (v4_1 == null) {
            v4_1 = "";
        }
        p3.setText(com.yunke.material.R$id.tv_title, v4_1);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.material.MaterialEntity) p2));
        return;
    }

    protected int getItemType(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        return ((com.yunke.common.net.entity.material.MaterialEntity) p2.get(p3)).getType();
    }
}
