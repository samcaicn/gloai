package com.yunke.helper.ui.materialHome.adapter;
public final class HomeAiHistoryAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static HomeAiHistoryAdapter()
    {
        return;
    }

    public HomeAiHistoryAdapter()
    {
        super(2131559600, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p12, com.yunke.common.net.entity.AiHistoryEntity p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "item");
        double v0_7 = p13.getBusinessName();
        String v1_0 = "";
        if (v0_7 == 0) {
            v0_7 = "";
        }
        p12.setText(2131365595, v0_7);
        double v0_1 = p13.getCreateTime();
        if (v0_1 != 0) {
            v1_0 = v0_1;
        }
        p12.setText(2131365266, v1_0);
        double v0_5 = Double.valueOf(p13.getPoint());
        String v1_2 = new StringBuilder();
        v1_2.append("-");
        v1_2.append(v0_5);
        double v0_6 = v1_2.toString();
        if (p13.getBalance() != -4511741180261695488) {
            String v1_6 = com.yunke.helper.script.Script.a.n();
            String v7_0 = p13.getBalance();
            StringBuilder v9_1 = new StringBuilder();
            v9_1.append("HomeAiHistoryAdapter33334444item.balance=");
            v9_1.append(v7_0);
            com.yunke.util.j.c(v1_6, v9_1.toString());
            p12.setGone(2131365079, 0);
            p12.setGone(2131365225, 0);
            p12.setGone(2131365231, 1);
            p12.setText(2131365225, v0_6);
            double v0_8 = p13.getBalance();
            String v13_2 = new StringBuilder();
            v13_2.append("剩余点数");
            v13_2.append(v0_8);
            p12.setText(2131365079, v13_2.toString());
            return;
        } else {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "HomeAiHistoryAdapter11111222");
            p12.setGone(2131365225, 1);
            p12.setGone(2131365231, 0);
            p12.setGone(2131365079, 1);
            p12.setText(2131365231, v0_6);
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.AiHistoryEntity) p2));
        return;
    }
}
