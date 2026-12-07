package com.yunke.helper.dialog.adapter;
public final class AiCustomerProfileContentAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AiCustomerProfileContentAdapter()
    {
        return;
    }

    public AiCustomerProfileContentAdapter()
    {
        super(2131559579, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.common.net.entity.CustomerProfileSnsContentEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        String v1_4 = com.yunke.util.GsonUtils.a.d(p6);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("---item--");
        v2_1.append(v1_4);
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        p5.setText(2131365595, p6.getWxNickName());
        p5.setText(2131366034, p6.getSendTime());
        p5.setText(2131365207, p6.getContent());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.CustomerProfileSnsContentEntity) p2));
        return;
    }
}
