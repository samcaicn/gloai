package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history;
public final class AiHomeIntelligentAssistantFunctionMomentsInteractionProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static AiHomeIntelligentAssistantFunctionMomentsInteractionProvider()
    {
        return;
    }

    public AiHomeIntelligentAssistantFunctionMomentsInteractionProvider()
    {
        return;
    }

    private final void b(String p9, android.widget.TextView p10)
    {
        android.text.style.ForegroundColorSpan v0_1 = android.graphics.Color.parseColor("#914EFF");
        int v1_2 = android.graphics.Color.parseColor("#333333");
        int v9_1 = kotlin.text.StringsKt.indexOf$default(p9, "：", 0, 0, 6, 0);
        if (v9_1 == -1) {
            p10.setText(p9);
            return;
        } else {
            android.text.SpannableStringBuilder v3_2 = new android.text.SpannableStringBuilder(p9);
            int v9_2 = (v9_1 + 1);
            v3_2.setSpan(new android.text.style.ForegroundColorSpan(v0_1), 0, v9_2, 33);
            v3_2.setSpan(new android.text.style.StyleSpan(1), 0, v9_2, 33);
            v3_2.setSpan(new android.text.style.ForegroundColorSpan(v1_2), v9_2, p9.length(), 33);
            p10.setText(v3_2);
            return;
        }
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p11, com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p12)
    {
        String v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "items");
        StringBuilder v0_8 = com.yunke.helper.utils.DateTimeFormatterUtil.a;
        String v1_12 = v0_8.m(p12.getCreateTime());
        String v2_0 = v0_8.e();
        String v6_1 = 1;
        if (v1_12 == null) {
            v2_2 = 1;
        } else {
            int v7_0 = v1_12.get(1);
            if (v7_0 != v2_0) {
                v2_2 = 0;
            } else {
                v2_2 = 1;
            }
            String v8 = v0_8.i(v1_12);
            String v9 = v0_8.f(v1_12);
            StringBuilder v0_7 = v0_8.g(v1_12);
            p11.setText(2131366084, String.valueOf(v7_0));
            String v1_7 = new StringBuilder();
            v1_7.append(v8);
            v1_7.append("月");
            p11.setText(2131366083, v1_7.toString());
            p11.setText(2131366082, v9);
            p11.setText(2131366038, v0_7);
        }
        p11.setGone(2131366084, v2_2);
        p11.setGone(2131365856, (p12.isShowFirst() ^ 1));
        p11.setGone(2131364644, (p12.isShowEnd() ^ 1));
        p11.setVisible(2131363614, p12.isShowFirst());
        p11.setGone(2131366038, (p12.isShowFirst() ^ 1));
        if (!p12.isShowFirst()) {
            p11.setGone(2131362721, 1);
            p11.setGone(2131366255, 1);
        }
        StringBuilder v0_23;
        if (!p12.getSnsList().isEmpty()) {
            v0_23 = ((com.yunke.common.net.entity.SnsInteractionHistoryEntity) p12.getSnsList().get(0));
        } else {
            v0_23 = 0;
        }
        if (v0_23 != null) {
            v6_1 = 0;
        }
        p11.setGone(2131362635, v6_1);
        if (v0_23 != null) {
            if (!android.text.TextUtils.isEmpty(p12.getThirdUserName())) {
                p12.getThirdUserName();
            }
            String v2_8 = p12.getFriendNumber();
            StringBuilder v3_5 = (p12.getDuration() / ((long) 60));
            String v12_20 = new StringBuilder();
            v12_20.append("条朋友圈进行了互动，用时");
            v12_20.append(v3_5);
            v12_20.append("分钟");
            String v12_1 = v12_20.toString();
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("数智员工对<font color=\'#1677FF\'>");
            v3_2.append(v2_8);
            v3_2.append("</font>");
            v3_2.append(v12_1);
            p11.setText(2131365856, android.text.Html.fromHtml(v3_2.toString(), 0));
            p11.setGone(2131363924, kotlin.jvm.internal.Intrinsics.areEqual(v0_23.getIsLike(), "0"));
            p11.setText(2131365595, v0_23.getWxNickName());
            p11.setText(2131365914, v0_23.getContent());
            android.widget.TextView v11_2 = ((android.widget.TextView) p11.getView(2131365148));
            if (android.text.TextUtils.isEmpty(v0_23.getReply())) {
                v11_2.setText("");
                return;
            } else {
                String v12_12 = v0_23.getReply();
                StringBuilder v0_2 = new StringBuilder();
                v0_2.append("     AI智能回复：");
                v0_2.append(v12_12);
                this.b(v0_2.toString(), v11_2);
                return;
            }
        } else {
            String v12_15 = new StringBuilder();
            v12_15.append("数智员工在<font color=\'#1677FF\'>");
            v12_15.append("微信");
            v12_15.append("</font>执行了朋友圈互动，本次没有符合条件的互动内容");
            p11.setText(2131365856, android.text.Html.fromHtml(v12_15.toString(), 0));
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
        return 2;
    }

    public int getLayoutId()
    {
        return 2131559526;
    }
}
