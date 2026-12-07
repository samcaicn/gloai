package com.yunke.helper.ui.logsummary.adapter;
public final class DataGroupAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static DataGroupAdapter()
    {
        return;
    }

    public DataGroupAdapter()
    {
        super(2131559581, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.common.net.entity.AiAutoLogHistoryModel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        p5.setText(2131365390, p6.getName());
        java.util.List v5_2 = ((androidx.recyclerview.widget.RecyclerView) p5.getView(2131364325));
        com.yunke.helper.ui.logsummary.adapter.DataItemAdapter v0_2 = new com.yunke.helper.ui.logsummary.adapter.DataItemAdapter();
        v5_2.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 3));
        v5_2.setAdapter(v0_2);
        v0_2.setGroupName(p6.getName());
        v0_2.setNewInstance(kotlin.collections.CollectionsKt.toMutableList(p6.getValue()));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.AiAutoLogHistoryModel) p2));
        return;
    }
}
