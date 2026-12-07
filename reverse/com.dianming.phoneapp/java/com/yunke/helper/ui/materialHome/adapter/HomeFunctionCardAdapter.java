package com.yunke.helper.ui.materialHome.adapter;
public final class HomeFunctionCardAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static HomeFunctionCardAdapter()
    {
        return;
    }

    public HomeFunctionCardAdapter()
    {
        super(2131559604, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.helper.ui.ActivityIntentEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        p5.setText(2131365595, p6.c());
        String v1_0 = p6.c();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(".tv_name: ");
        v2_1.append(v1_0);
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        p5.setImageResource(2131363392, p6.b());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.helper.ui.ActivityIntentEntity) p2));
        return;
    }
}
