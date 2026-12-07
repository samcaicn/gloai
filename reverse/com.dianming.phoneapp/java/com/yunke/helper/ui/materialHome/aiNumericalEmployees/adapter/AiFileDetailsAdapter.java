package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class AiFileDetailsAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AiFileDetailsAdapter()
    {
        return;
    }

    public AiFileDetailsAdapter()
    {
        super(2131559522, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.repository.model.GetAiFileDetails p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        p2.setText(2131365207, p3.getText());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.model.GetAiFileDetails) p2));
        return;
    }
}
