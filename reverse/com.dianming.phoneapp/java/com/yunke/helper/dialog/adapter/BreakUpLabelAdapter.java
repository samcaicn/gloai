package com.yunke.helper.dialog.adapter;
public final class BreakUpLabelAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static BreakUpLabelAdapter()
    {
        return;
    }

    public BreakUpLabelAdapter()
    {
        super(2131559564, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.helper.task.data.LabelEntity p5)
    {
        String v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        if (!android.text.TextUtils.isEmpty(p5.getLabelName())) {
            String v0_1 = p5.getLabelName();
            int v1_0 = p5.getLabelCount();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append(v0_1);
            v2_1.append(v1_0);
            v0_2 = v2_1.toString();
        } else {
            v0_2 = "";
        }
        p4.setText(2131364149, v0_2);
        android.widget.CheckBox v4_2 = ((android.widget.CheckBox) p4.getView(2131362078));
        if (android.text.TextUtils.isEmpty(p5.getLabelName())) {
            v4_2.setVisibility(4);
            return;
        } else {
            v4_2.setVisibility(0);
            int v5_2 = p5.getFlag();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "item.flag");
            v4_2.setChecked(v5_2.booleanValue());
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.helper.task.data.LabelEntity) p2));
        return;
    }
}
