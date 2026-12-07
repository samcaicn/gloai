package com.yunke.helper.ui.inputAdd;
public final class InputAddedAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static InputAddedAdapter()
    {
        return;
    }

    public InputAddedAdapter()
    {
        super(2131559633, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.repository.db.table.InputAddPersonModel p5)
    {
        int v0_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        p4.setText(2131365642, p5.getFriendKey());
        int v0_13 = p5.getCreateTime();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_13);
        p4.setText(2131366034, com.yunke.common.utils.e.L(v0_13.getTime()));
        ((android.widget.CheckBox) p4.getView(2131362078)).setChecked(p5.getSelect());
        if (p5.getState() != 0) {
            v0_8 = 0;
        } else {
            v0_8 = 1;
        }
        String v5_2;
        p4.setGone(2131365941, v0_8);
        if (p5.getState() != 0) {
            if (p5.getState() != 1) {
                if (p5.getState() != 3) {
                    v5_2 = "无效微信号";
                } else {
                    v5_2 = "已添加";
                }
            } else {
                v5_2 = "已发送好友申请";
            }
        } else {
            v5_2 = "";
        }
        p4.setText(2131365941, v5_2);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.db.table.InputAddPersonModel) p2));
        return;
    }
}
