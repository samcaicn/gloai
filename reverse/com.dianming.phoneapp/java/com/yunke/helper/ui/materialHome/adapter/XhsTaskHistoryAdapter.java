package com.yunke.helper.ui.materialHome.adapter;
public final class XhsTaskHistoryAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static XhsTaskHistoryAdapter()
    {
        return;
    }

    public XhsTaskHistoryAdapter()
    {
        super(2131559754, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.common.net.entity.XhsSmartEntity p5)
    {
        int v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        int v1_0 = "";
        if (android.text.TextUtils.isEmpty(p5.getRemark())) {
            v0_1 = p5.getTitle();
            if (v0_1 == 0) {
                v0_1 = "";
            }
        } else {
            v0_1 = p5.getRemark();
        }
        p4.setText(2131365014, v0_1);
        int v0_2 = p5.getCreateTime();
        if (v0_2 == 0) {
            v0_2 = "";
        }
        p4.setText(2131365267, v0_2);
        int v0_4 = p5.getGimmick();
        if (v0_4 == 0) {
            v0_4 = "";
        }
        p4.setText(2131365030, v0_4);
        int v0_5 = p5.getContent();
        if (v0_5 == 0) {
            v0_5 = "";
        }
        p4.setText(2131365021, v0_5);
        int v0_6 = p5.getTopic();
        if (v0_6 == 0) {
            v0_6 = "";
        }
        p4.setText(2131365031, v0_6);
        int v0_7 = p5.getUserName();
        if (v0_7 != 0) {
            v1_0 = v0_7;
        }
        int v0_11;
        p4.setText(2131365595, v1_0);
        if (p5.getAiGenerateStatus() != 2) {
            v0_11 = 2131232596;
        } else {
            v0_11 = 2131232595;
        }
        int v5_2;
        p4.setImageResource(2131363808, v0_11);
        if (p5.getAiGenerateStatus() != 2) {
            v5_2 = 0;
        } else {
            v5_2 = 1;
        }
        p4.setGone(2131364601, v5_2);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.XhsSmartEntity) p2));
        return;
    }
}
