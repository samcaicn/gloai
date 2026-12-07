package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class AiTaskQueueAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static AiTaskQueueAdapter()
    {
        return;
    }

    public AiTaskQueueAdapter()
    {
        super(2131559545, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.repository.model.GetEnterpriseHostingListModel p4)
    {
        String v1_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        p3.setText(2131365595, p4.getName());
        String v0_2 = ((android.widget.TextView) p3.getView(2131365296));
        if (!p4.isSelected()) {
            v1_1 = "添加";
        } else {
            v1_1 = "移除";
        }
        v0_2.setText(v1_1);
        v0_2.setSelected(p4.isSelected());
        p3.setText(2131365517, p4.getRemark());
        if (!android.text.TextUtils.isEmpty(p4.getIcon())) {
            com.bumptech.glide.b.F(this.getContext()).O(p4.getIcon()).p1(((android.widget.ImageView) p3.getView(2131363392)));
        }
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p4.getTaskType(), "186")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p4.getTaskType(), "187")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p4.getTaskType(), "188")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p4.getTaskType(), "101")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p4.getTaskType(), "102")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getTaskType(), "103"))))))) {
            int v4_3 = 0;
        } else {
            v4_3 = 1;
        }
        p3.setVisible(2131364642, v4_3);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.model.GetEnterpriseHostingListModel) p2));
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
