package com.yunke.helper.dialog.adapter;
public final class GroupLabelAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static GroupLabelAdapter()
    {
        return;
    }

    public GroupLabelAdapter()
    {
        super(2131559596, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.helper.task.data.LabelEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        p3.setText(2131364149, p4.getLabelName());
        p3.setVisible(2131363389, (android.text.TextUtils.isEmpty(p4.getLabelName()) ^ 1));
        android.widget.CheckBox v3_2 = ((android.widget.CheckBox) p3.getView(2131362078));
        boolean v4_1 = p4.getFlag();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "item.flag");
        v3_2.setChecked(v4_1.booleanValue());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.helper.task.data.LabelEntity) p2));
        return;
    }
}
