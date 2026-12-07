package com.yunke.helper.ui.materialHome.aiWork.adapter;
public final class AutoAnswerSchemeAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AutoAnswerSchemeAdapter()
    {
        return;
    }

    public AutoAnswerSchemeAdapter()
    {
        super(2131559559, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.repository.db.table.AutoReplySchemeModel p7)
    {
        int v0_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        p6.setText(2131365595, p7.getGroupName());
        p6.setText(2131365225, String.valueOf(p7.getCount()));
        ((android.widget.ImageView) p6.getView(2131363773)).setSelected(p7.getMessageSwitch());
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p7.getGroupName(), "默认应答")) {
            v0_8 = "应答方案";
        } else {
            v0_8 = "默认回复";
        }
        int v7_1;
        p6.setText(2131365944, v0_8);
        int v2_2 = com.yunke.common.utils.e.N(p7.getStartTime(), "HH:mm");
        int v0_10 = com.yunke.common.utils.e.N(p7.getEndTime(), "HH:mm");
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append(v2_2);
        v3_2.append("-");
        v3_2.append(v0_10);
        p6.setText(2131365267, v3_2.toString());
        if (!p7.getMessageSwitch()) {
            v7_1 = 2131231361;
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p7.getGroupName(), "默认应答")) {
                v7_1 = 2131231360;
            } else {
                v7_1 = 2131232086;
            }
        }
        p6.setImageResource(2131363392, v7_1);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.db.table.AutoReplySchemeModel) p2));
        return;
    }
}
