package com.yunke.helper.ui.materialHome.aiWork.adapter;
public final class AiSnsSettingAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static AiSnsSettingAdapter()
    {
        return;
    }

    public AiSnsSettingAdapter()
    {
        super(2131559544, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.common.net.entity.StringIdNameEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        p2.setText(2131365595, p3.getName());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.StringIdNameEntity) p2));
        return;
    }
}
