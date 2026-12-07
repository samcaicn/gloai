package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class AiNumericalEmployeesTaskAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable = 8;
    private boolean isShowView;

    static AiNumericalEmployeesTaskAdapter()
    {
        return;
    }

    public AiNumericalEmployeesTaskAdapter()
    {
        super(2131559539, 0, 2, 0);
        super.isShowView = 1;
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.repository.model.GetEnterpriseHostingListModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        p2.setText(2131365595, p3.getName());
        if (!this.isShowView) {
            p2.setGone(2131363723, 1);
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.model.GetEnterpriseHostingListModel) p2));
        return;
    }

    public final boolean isDragEnabled()
    {
        return this.isShowView;
    }

    public final void refreshShowView(boolean p1)
    {
        this.isShowView = p1;
        return;
    }

    public final void swapItems(int p2, int p3)
    {
        if ((p2 >= 0) && ((p3 >= 0) && ((p2 < this.getData().size()) && (p3 < this.getData().size())))) {
            java.util.Collections.swap(this.getData(), p2, p3);
            this.notifyItemMoved(p2, p3);
        }
        return;
    }
}
