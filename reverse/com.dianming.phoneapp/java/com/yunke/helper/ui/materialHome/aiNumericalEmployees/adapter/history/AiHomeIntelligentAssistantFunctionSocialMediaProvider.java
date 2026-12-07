package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history;
public final class AiHomeIntelligentAssistantFunctionSocialMediaProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static AiHomeIntelligentAssistantFunctionSocialMediaProvider()
    {
        return;
    }

    public AiHomeIntelligentAssistantFunctionSocialMediaProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p9, com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        String v0_3 = com.yunke.helper.utils.DateTimeFormatterUtil.a;
        String v1_14 = v0_3.m(p10.getCreateTime());
        String v2_0 = v0_3.e();
        int v5 = 1;
        if (v1_14 != null) {
            int v6 = v1_14.get(1);
            if (v6 != v2_0) {
                v5 = 0;
            }
            String v2_1 = v0_3.i(v1_14);
            String v7 = v0_3.f(v1_14);
            String v0_2 = v0_3.g(v1_14);
            p9.setText(2131366084, String.valueOf(v6));
            String v1_2 = new StringBuilder();
            v1_2.append(v2_1);
            v1_2.append("月");
            p9.setText(2131366083, v1_2.toString());
            p9.setText(2131366082, v7);
            p9.setText(2131366038, v0_2);
        }
        String v0_6;
        p9.setGone(2131366084, v5);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getType(), "task_water_army_xhs")) {
            v0_6 = "抖音";
        } else {
            v0_6 = "小红书";
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getType(), "task_water_army_bilibili")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getType(), "task_water_army_gongzhonghao")) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p10.getType(), "task_water_army_dazhong")) {
                    v0_6 = "大众点评";
                }
            } else {
                v0_6 = "公众号";
            }
        } else {
            v0_6 = "哔哩哔哩";
        }
        boolean v10_4 = new StringBuilder();
        v10_4.append("数智员工对<font color=\'#1677FF\'>");
        v10_4.append(v0_6);
        v10_4.append("</font>");
        v10_4.append("平台进行了社媒互动");
        p9.setText(2131365856, android.text.Html.fromHtml(v10_4.toString(), 0));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p2));
        return;
    }

    public int getItemViewType()
    {
        return 10;
    }

    public int getLayoutId()
    {
        return 2131559534;
    }
}
