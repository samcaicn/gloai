package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history;
public final class AiHomeIntelligentAssistantFunctionWechatManagementProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static AiHomeIntelligentAssistantFunctionWechatManagementProvider()
    {
        return;
    }

    public AiHomeIntelligentAssistantFunctionWechatManagementProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p10, com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "item");
        int v0_6 = com.yunke.helper.utils.DateTimeFormatterUtil.a;
        String v1_12 = v0_6.m(p11.getCreateTime());
        StringBuilder v2_0 = v0_6.e();
        int v5_0 = 1;
        if (v1_12 != null) {
            String v6_0 = v1_12.get(1);
            if (v6_0 != v2_0) {
                v5_0 = 0;
            }
            StringBuilder v2_3 = v0_6.i(v1_12);
            String v7_0 = v0_6.f(v1_12);
            int v0_5 = v0_6.g(v1_12);
            p10.setText(2131366084, String.valueOf(v6_0));
            String v1_4 = new StringBuilder();
            v1_4.append(v2_3);
            v1_4.append("月");
            p10.setText(2131366083, v1_4.toString());
            p10.setText(2131366082, v7_0);
            p10.setText(2131366038, v0_5);
        }
        p10.setGone(2131366084, v5_0);
        int v0_9 = ((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) com.yunke.util.GsonUtils.a.a(p11.getContent(), com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity));
        if (v0_9 != 0) {
            String v1_10 = (p11.getDuration() / ((long) 60));
            if (!android.text.TextUtils.isEmpty(p11.getThirdUserName())) {
                p11.getThirdUserName();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(p11.getType(), "wxyh_send_tag_msg")) {
                String v11_7 = v0_9.getCusWxLabel();
                int v0_11 = new StringBuilder();
                v0_11.append("标签的客户发送消息,用时");
                v0_11.append(v1_10);
                v0_11.append("分钟");
                int v0_12 = v0_11.toString();
                String v1_14 = new StringBuilder();
                v1_14.append("数智员工微信日常给包含<font color=\'#1677FF\'>");
                v1_14.append(v11_7);
                v1_14.append("</font> ,");
                v1_14.append(v0_12);
                p10.setText(2131365856, android.text.Html.fromHtml(v1_14.toString(), 0));
                return;
            } else {
                String v11_1;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p11.getType(), "wxyh_browse_moments")) {
                    v11_1 = "视频号";
                } else {
                    v11_1 = "朋友圈";
                }
                String v3_1 = new StringBuilder();
                v3_1.append("用时");
                v3_1.append(v1_10);
                v3_1.append("分钟");
                String v1_0 = v3_1.toString();
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append("数智员工微信日常浏览了<font color=\'#1677FF\'>");
                v2_2.append(v11_1);
                v2_2.append("</font> ,");
                v2_2.append(v1_0);
                p10.setText(2131365856, android.text.Html.fromHtml(v2_2.toString(), 0));
                String v11_4 = v0_9.getLookNumber();
                int v0_2 = new StringBuilder();
                v0_2.append("浏览了");
                v0_2.append(v11_4);
                v0_2.append("条");
                p10.setText(2131365846, v0_2.toString());
                return;
            }
        } else {
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p2));
        return;
    }

    public int getItemViewType()
    {
        return 5;
    }

    public int getLayoutId()
    {
        return 2131559529;
    }
}
