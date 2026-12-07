package com.yunke.helper.ui.home.adapter;
public final class TaskSystemMsgAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static TaskSystemMsgAdapter()
    {
        return;
    }

    public TaskSystemMsgAdapter()
    {
        super(2131559722, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.common.net.entity.TaskSystemMsgEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        int v0_7 = p4.getCreateTime();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "item.createTime");
        p3.setText(2131366034, com.yunke.common.utils.e.L(v0_7.longValue()));
        p3.setText(2131366050, p4.getTitle());
        int v1_2 = 1;
        if (p4.getType() == 1) {
            v1_2 = 0;
        }
        p3.setGone(2131363285, v1_2);
        p3.setText(2131365517, p4.getContent());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.TaskSystemMsgEntity) p2));
        return;
    }
}
