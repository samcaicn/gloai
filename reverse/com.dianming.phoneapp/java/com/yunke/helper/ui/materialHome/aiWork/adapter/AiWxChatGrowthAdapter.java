package com.yunke.helper.ui.materialHome.aiWork.adapter;
public final class AiWxChatGrowthAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AiWxChatGrowthAdapter()
    {
        return;
    }

    public AiWxChatGrowthAdapter()
    {
        super(2131559551, 0, 2, 0);
        return;
    }

    private final String millisToDateTimeString(long p4)
    {
        String v4_1 = new java.text.SimpleDateFormat("MM/dd HH:mm", java.util.Locale.getDefault()).format(new java.util.Date(p4));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "sdf.format(date)");
        return v4_1;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p9, com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity p10)
    {
        StringBuilder v1_10;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        int v0_4 = this.millisToDateTimeString(p10.getStartTime());
        StringBuilder v1_7 = ((p10.getEndTime() - p10.getStartTime()) / ((long) 1000));
        if (v1_7 >= 60) {
            StringBuilder v1_8 = (v1_7 / ((long) 60));
            int v3_7 = new StringBuilder();
            v3_7.append("用时");
            v3_7.append(v1_8);
            v3_7.append("分钟");
            v1_10 = v3_7.toString();
        } else {
            int v3_9 = new StringBuilder();
            v3_9.append("用时");
            v3_9.append(v1_7);
            v3_9.append("秒");
            v1_10 = v3_9.toString();
        }
        if (android.text.TextUtils.isEmpty(p10.getFriendMsg())) {
            String v2_4 = p10.getLookTypeName();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("进行<font color=\'#2AC68D\'>");
            v6_1.append(v2_4);
            v6_1.append("</font> ,");
            v6_1.append(v1_10);
            p9.setText(2131365595, android.text.Html.fromHtml(v6_1.toString(), 0));
        } else {
            StringBuilder v1_14 = p10.getLookTypeName();
            String v2_6 = p10.getFriendNumber();
            StringBuilder v6_2 = p10.getFriendNumber();
            StringBuilder v7_1 = new StringBuilder();
            v7_1.append("进行<font color=\'#2AC68D\'>");
            v7_1.append(v1_14);
            v7_1.append("</font> ,发送");
            v7_1.append(v2_6);
            v7_1.append("个好友，共");
            v7_1.append(v6_2);
            v7_1.append("条消息");
            p9.setText(2131365595, android.text.Html.fromHtml(v7_1.toString(), 0));
        }
        String v10_1;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("AI好友互动", p10.getLookTypeName())) {
            String v10_3 = p10.getLookNumber();
            StringBuilder v1_24 = new StringBuilder();
            v1_24.append("共计浏览");
            v1_24.append(v10_3);
            v1_24.append("条");
            v10_1 = v1_24.toString();
        } else {
            String v10_2;
            if (!android.text.TextUtils.isEmpty(p10.getCusWxLabel())) {
                v10_2 = p10.getCusWxLabel();
            } else {
                v10_2 = "全部好友";
            }
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("发送对象：");
            v1_3.append(v10_2);
            v10_1 = v1_3.toString();
        }
        p9.setVisible(2131364611, 1);
        p9.setText(2131366034, v0_4);
        p9.setText(2131365207, v10_1);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) p2));
        return;
    }
}
