package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history;
public final class AiHomeIntelligentAssistantFunctionSendPrivateMsgProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static AiHomeIntelligentAssistantFunctionSendPrivateMsgProvider()
    {
        return;
    }

    public AiHomeIntelligentAssistantFunctionSendPrivateMsgProvider()
    {
        return;
    }

    private final void b(String p9, android.widget.TextView p10)
    {
        android.text.style.ForegroundColorSpan v0_1 = android.graphics.Color.parseColor("#1677FF");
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

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p9, com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        int v0_7 = com.yunke.helper.utils.DateTimeFormatterUtil.a;
        String v1_25 = v0_7.m(p10.getCreateTime());
        String v2_0 = v0_7.e();
        StringBuilder v5_0 = 1;
        if (v1_25 != null) {
            String v6_0 = v1_25.get(1);
            if (v6_0 != v2_0) {
                v5_0 = 0;
            }
            String v2_2 = v0_7.i(v1_25);
            String v7 = v0_7.f(v1_25);
            int v0_6 = v0_7.g(v1_25);
            p9.setText(2131366084, String.valueOf(v6_0));
            String v1_16 = new StringBuilder();
            v1_16.append(v2_2);
            v1_16.append("月");
            p9.setText(2131366083, v1_16.toString());
            p9.setText(2131366082, v7);
            p9.setText(2131366038, v0_6);
        }
        p9.setGone(2131366084, v5_0);
        if (!android.text.TextUtils.isEmpty(p10.getContent())) {
            int v0_12 = ((com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity) com.yunke.util.GsonUtils.a.a(p10.getContent(), com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity));
            if (v0_12 != 0) {
                String v1_21 = v0_12.getReply();
                if (v1_21.length() == 0) {
                    v1_21 = v0_12.getText();
                }
                String v1_24 = ((java.util.List) com.blankj.utilcode.util.k0.i(v1_21, com.blankj.utilcode.util.k0.n(com.yunke.repository.db.model.MsgContent)));
                String v2_1 = "";
                if (v1_24 != null) {
                    String v3_5 = ((android.widget.TextView) p9.getView(2131365849));
                    if (android.text.TextUtils.isEmpty(((com.yunke.repository.db.model.MsgContent) v1_24.get(0)).getAnswer())) {
                        v3_5.setText("");
                    } else {
                        String v1_28 = ((com.yunke.repository.db.model.MsgContent) v1_24.get(0)).getAnswer();
                        StringBuilder v5_6 = new StringBuilder();
                        v5_6.append("     AI智能回复：");
                        v5_6.append(v1_28);
                        this.b(v5_6.toString(), v3_5);
                    }
                }
                if (!android.text.TextUtils.isEmpty(p10.getThirdUserName())) {
                    v2_1 = p10.getThirdUserName();
                }
                int v0_1 = v0_12.getThirdFriendNickName();
                String v1_1 = new StringBuilder();
                v1_1.append("给<span style=\'color:#1677FF;\'>");
                v1_1.append(v0_1);
                v1_1.append("</span>发送了消息");
                int v0_3 = v1_1.toString();
                android.text.Spanned v10_1 = p10.getType();
                String v3_2 = "小红书";
                switch (v10_1.hashCode()) {
                    case -1816285702:
                        if (v10_1.equals("message_reply_kuaishou")) {
                            v3_2 = "快手";
                        } else {
                        }
                        break;
                    case -1413100249:
                        if (v10_1.equals("message_reply_tiktok")) {
                            v3_2 = "抖音";
                        } else {
                        }
                        break;
                    case -1331157165:
                        if (v10_1.equals("message_reply_wechat")) {
                            v3_2 = "微信";
                        } else {
                        }
                        break;
                    case -1019892097:
                        if (v10_1.equals("message_reply_whatsapp")) {
                            v3_2 = "WhatsApp";
                        } else {
                        }
                        break;
                    case -538411658:
                        if (v10_1.equals("message_reply_tiktok_international")) {
                            v3_2 = "TikTok";
                        } else {
                        }
                        break;
                    case -332761416:
                        if (v10_1.equals("message_reply_ajkm")) {
                            v3_2 = "安居客";
                        } else {
                        }
                        break;
                    case -287806858:
                        v10_1.equals("message_reply_xhs");
                        break;
                    case 960547027:
                        if (v10_1.equals("message_reply_qw")) {
                            v3_2 = "企业微信";
                        } else {
                        }
                        break;
                    case 1965069455:
                        if (v10_1.equals("message_reply_wechat_video")) {
                            v3_2 = "微信视频号";
                        } else {
                        }
                        break;
                    default:
                }
                android.text.Spanned v10_11 = new StringBuilder();
                v10_11.append("数智员工在<font color=\'#1677FF\'>");
                v10_11.append(v2_1);
                v10_11.append(v3_2);
                v10_11.append("</font>");
                v10_11.append(v0_3);
                p9.setText(2131365856, android.text.Html.fromHtml(v10_11.toString(), 0));
                return;
            }
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p2));
        return;
    }

    public int getItemViewType()
    {
        return 7;
    }

    public int getLayoutId()
    {
        return 2131559532;
    }
}
