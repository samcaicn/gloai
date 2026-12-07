package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history;
public final class AiHomeIntelligentAssistantFunctionSayAutomaticallyProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static AiHomeIntelligentAssistantFunctionSayAutomaticallyProvider()
    {
        return;
    }

    public AiHomeIntelligentAssistantFunctionSayAutomaticallyProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p13, com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p14)
    {
        android.content.Context v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "item");
        com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_40 = com.yunke.helper.utils.DateTimeFormatterUtil.a;
        String v1_24 = v0_40.m(p14.getCreateTime());
        android.content.Context v2_0 = v0_40.e();
        if (v1_24 == null) {
            v2_1 = 1;
        } else {
            String v6_0 = v1_24.get(1);
            if (v6_0 != v2_0) {
                v2_1 = 0;
            } else {
                v2_1 = 1;
            }
            String v7_1 = v0_40.i(v1_24);
            StringBuilder v8_13 = v0_40.f(v1_24);
            com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_24 = v0_40.g(v1_24);
            p13.setText(2131366084, String.valueOf(v6_0));
            String v1_19 = new StringBuilder();
            v1_19.append(v7_1);
            v1_19.append("月");
            p13.setText(2131366083, v1_19.toString());
            p13.setText(2131366082, v8_13);
            p13.setText(2131366038, v0_24);
        }
        p13.setGone(2131366084, v2_1);
        java.util.Iterator v14_3 = p14.getAIWeChatFriendVerificationLocalityEntity();
        if (v14_3 != null) {
            if ((v14_3.getContents() == null) || (v14_3.getContents().isEmpty())) {
                com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_44 = 0;
            } else {
                v0_44 = 1;
            }
            String v1_0 = v14_3.getThirdFriendNameOrigin();
            if (android.text.TextUtils.isEmpty(v1_0)) {
                v1_0 = v14_3.getThirdFriendName();
            }
            android.content.Context v2_13;
            p13.setGone(2131364611, (v0_44 ^ 1));
            if (android.text.TextUtils.isEmpty(v14_3.getRemark())) {
                v2_13 = "";
            } else {
                android.content.Context v2_14 = v14_3.getThirdFriendName();
                String v7_3 = new StringBuilder();
                v7_3.append("，并修改备注为<font color=\'#1677FF\'>");
                v7_3.append(v2_14);
                v7_3.append("</font>");
                v2_13 = v7_3.toString();
            }
            String v7_0;
            if (android.text.TextUtils.isEmpty(v14_3.getLabel())) {
                v7_0 = "";
            } else {
                String v7_6 = v14_3.getLabel();
                StringBuilder v8_16 = new StringBuilder();
                v8_16.append("，设置标签为<font color=\'#1677FF\'>");
                v8_16.append(v7_6);
                v8_16.append("</font>");
                v7_0 = v8_16.toString();
            }
            if ((v14_3.getWecoms() == null) || (v14_3.getWecoms().isEmpty())) {
                String v5_0 = "";
            } else {
                StringBuilder v8_5 = ((com.yunke.common.net.WecomModel) v14_3.getWecoms().get(0));
                if (v8_5.getStatus() != 1) {
                    String v5_1 = v8_5.getNickname();
                    StringBuilder v8_6 = v8_5.getCompanyName();
                    StringBuilder v9_2 = new StringBuilder();
                    v9_2.append("，给<font color=\'#1677FF\'>");
                    v9_2.append(v5_1);
                    v9_2.append("（");
                    v9_2.append(v8_6);
                    v9_2.append("）</font>推送名片失败");
                    v5_0 = v9_2.toString();
                } else {
                    String v5_4 = v8_5.getNickname();
                    StringBuilder v8_7 = v8_5.getCompanyName();
                    StringBuilder v9_4 = new StringBuilder();
                    v9_4.append("，给<font color=\'#1677FF\'>");
                    v9_4.append(v5_4);
                    v9_4.append("（");
                    v9_4.append(v8_7);
                    v9_4.append("）</font>推送名片成功");
                    v5_0 = v9_4.toString();
                }
            }
            String v11_1 = "，发送了打招呼消息";
            if (v14_3.getFriendType() != 2) {
                StringBuilder v8_10 = new StringBuilder();
                v8_10.append(v2_13);
                v8_10.append(v7_0);
                v8_10.append(v5_0);
                android.content.Context v2_2 = v8_10.toString();
                if (v0_44 == null) {
                    v11_1 = "";
                }
                com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_2 = new StringBuilder();
                v0_2.append("数智员工对已通过微信申请的好友<font color=\'#1677FF\'>");
                v0_2.append(v1_0);
                v0_2.append("</font>");
                v0_2.append(v11_1);
                v0_2.append(v2_2);
                p13.setText(2131365856, android.text.Html.fromHtml(v0_2.toString(), 0));
            } else {
                StringBuilder v8_12 = new StringBuilder();
                v8_12.append(v2_13);
                v8_12.append(v7_0);
                v8_12.append(v5_0);
                android.content.Context v2_3 = v8_12.toString();
                if (v0_44 == null) {
                    v11_1 = "";
                }
                com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_6 = new StringBuilder();
                v0_6.append("数智员工对<font color=\'#1677FF\'>");
                v0_6.append(v1_0);
                v0_6.append("</font>");
                v0_6.append("好友申请进行了通过");
                v0_6.append(v11_1);
                v0_6.append(v2_3);
                p13.setText(2131365856, android.text.Html.fromHtml(v0_6.toString(), 0));
            }
            if (v14_3.getRemark().length() > 0) {
                v1_0 = v14_3.getThirdFriendName();
            }
            p13.setText(2131365595, v1_0);
            android.widget.LinearLayout v13_2 = ((android.widget.LinearLayout) p13.getView(2131364175));
            com.yunke.util.j.a("model=======", String.valueOf(v14_3.getContents()));
            v13_2.removeAllViews();
            java.util.Iterator v14_2 = v14_3.getContents().iterator();
            while (v14_2.hasNext()) {
                com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_18 = ((com.yunke.common.net.entity.ContentModel) v14_2.next());
                String v1_2 = v0_18.getType();
                android.content.Context v2_4 = v1_2.hashCode();
                if (v2_4 == 1568) {
                    if (v1_2.equals("11")) {
                        String v1_5 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                        v1_5.updateView("", v0_18.getContent());
                        v13_2.addView(v1_5);
                    }
                } else {
                    switch (v2_4) {
                        case 49:
                            if (v1_2.equals("1")) {
                                String v1_18 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                                v1_18.updateView("", v0_18.getContent());
                                v13_2.addView(v1_18);
                            }
                            break;
                        case 50:
                            if (v1_2.equals("2")) {
                                com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_38 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                                v0_38.updateView("", "图片内容，已微信实际发送为准");
                                v13_2.addView(v0_38);
                            }
                            break;
                        case 51:
                            if (v1_2.equals("3")) {
                                com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_34 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                                v0_34.updateView("", "视频内容，已微信实际发送为准");
                                v13_2.addView(v0_34);
                            }
                            break;
                        case 52:
                            if (v1_2.equals("4")) {
                            }
                            break;
                        case 53:
                            if (v1_2.equals("5")) {
                            }
                            break;
                        case 54:
                            if (v1_2.equals("6")) {
                                com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_23 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                                v0_23.updateView("", "语音内容，已微信实际发送为准");
                                v13_2.addView(v0_23);
                            }
                            break;
                        default:
                    }
                    com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_30 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                    v0_30.updateView("", "文件内容，已微信实际发送为准");
                    v13_2.addView(v0_30);
                }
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
        return 3;
    }

    public int getLayoutId()
    {
        return 2131559527;
    }
}
