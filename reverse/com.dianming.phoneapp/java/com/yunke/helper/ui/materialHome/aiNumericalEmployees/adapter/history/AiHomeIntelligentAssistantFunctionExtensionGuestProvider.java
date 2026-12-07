package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history;
public final class AiHomeIntelligentAssistantFunctionExtensionGuestProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static AiHomeIntelligentAssistantFunctionExtensionGuestProvider()
    {
        return;
    }

    public AiHomeIntelligentAssistantFunctionExtensionGuestProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p10, com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p11)
    {
        int v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "item");
        java.util.ArrayList v0_4 = com.yunke.helper.utils.DateTimeFormatterUtil.a;
        int v1_9 = v0_4.m(p11.getCreateTime());
        int v2_0 = v0_4.e();
        int v4 = 0;
        if (v1_9 == 0) {
            v2_1 = 1;
        } else {
            String v6_0 = v1_9.get(1);
            if (v6_0 != v2_0) {
                v2_1 = 0;
            } else {
                v2_1 = 1;
            }
            String v7 = v0_4.i(v1_9);
            String v8 = v0_4.f(v1_9);
            java.util.ArrayList v0_3 = v0_4.g(v1_9);
            p10.setText(2131366084, String.valueOf(v6_0));
            int v1_2 = new StringBuilder();
            v1_2.append(v7);
            v1_2.append("月");
            p10.setText(2131366083, v1_2.toString());
            p10.setText(2131366082, v8);
            p10.setText(2131366038, v0_3);
        }
        p10.setGone(2131366084, v2_1);
        java.util.ArrayList v0_7 = ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionTKHistoryModel) com.yunke.util.GsonUtils.a.a(p11.getContent(), com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionTKHistoryModel));
        if (v0_7 != null) {
            int v2_5;
            int v1_7 = p11.getNum();
            if (!android.text.TextUtils.isEmpty(p11.getThirdUserName())) {
                v2_5 = p11.getThirdUserName();
            } else {
                v2_5 = "";
            }
            int v11_7;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p11.getType(), "expansion_xhs")) {
                v11_7 = "抖音";
            } else {
                v11_7 = "小红书";
            }
            StringBuilder v3_3 = new StringBuilder();
            v3_3.append(v2_5);
            v3_3.append(v11_7);
            int v11_8 = v3_3.toString();
            int v2_7 = new StringBuilder();
            v2_7.append("拓展了");
            v2_7.append(v1_7);
            v2_7.append("位客户");
            int v2_8 = v2_7.toString();
            if (v1_7 == 0) {
                v2_8 = "执行了拓客，本次没有符合条件的客户";
            }
            StringBuilder v3_7 = new StringBuilder();
            v3_7.append("数智员工在<font color=\'#1677FF\'>");
            v3_7.append(v11_8);
            v3_7.append("</font>");
            v3_7.append(v2_8);
            p10.setText(2131365856, android.text.Html.fromHtml(v3_7.toString(), 0));
            ((com.yunke.view.avatarView.DiscussionAvatarView) p10.getView(2131363619)).e(v0_7.getAvatars());
            if (v1_7 == 0) {
                v4 = 1;
            }
            p10.setGone(2131364652, v4);
            return;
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
        return 6;
    }

    public int getLayoutId()
    {
        return 2131559525;
    }
}
