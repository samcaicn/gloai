package com.yunke.helper.ui.materialHome.newTask.adapter;
public final class NewTaskWechatLabelAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static NewTaskWechatLabelAdapter()
    {
        return;
    }

    public NewTaskWechatLabelAdapter()
    {
        super(2131559684, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.helper.task.data.LabelEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        int v0_5 = ((android.widget.CheckBox) p4.getView(2131362078));
        boolean v1_1 = p5.getFlag();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "item.flag");
        v0_5.setChecked(v1_1.booleanValue());
        p4.setText(2131365595, p5.getLabelName());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.helper.task.data.LabelEntity) p2));
        return;
    }
}
