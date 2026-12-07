package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history;
public final class AiHomeIntelligentAssistantFunctionWakeUpProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static AiHomeIntelligentAssistantFunctionWakeUpProvider()
    {
        return;
    }

    public AiHomeIntelligentAssistantFunctionWakeUpProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p10, com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "item");
        String v1_9 = p11.getContent();
        com.yunke.helper.ui.materialHome.view.MaterialNewsFileRightGroupView v2_20 = new StringBuilder();
        v2_20.append("----唤醒UI: ");
        v2_20.append(v1_9);
        com.yunke.util.LogUtils.a.c(v2_20.toString());
        String v0_9 = com.yunke.helper.utils.DateTimeFormatterUtil.a;
        String v1_2 = v0_9.m(p11.getCreateTime());
        com.yunke.helper.ui.materialHome.view.MaterialNewsFileRightGroupView v2_13 = v0_9.e();
        String v5_2 = 1;
        if (v1_2 != null) {
            int v6_1 = v1_2.get(1);
            if (v6_1 != v2_13) {
                v5_2 = 0;
            }
            com.yunke.helper.ui.materialHome.view.MaterialNewsFileRightGroupView v2_14 = v0_9.i(v1_2);
            int v7_1 = v0_9.f(v1_2);
            String v0_22 = v0_9.g(v1_2);
            p10.setText(2131366084, String.valueOf(v6_1));
            String v1_5 = new StringBuilder();
            v1_5.append(v2_14);
            v1_5.append("月");
            p10.setText(2131366083, v1_5.toString());
            p10.setText(2131366082, v7_1);
            p10.setText(2131366038, v0_22);
        }
        p10.setGone(2131366084, v5_2);
        if (!android.text.TextUtils.isEmpty(p11.getContent())) {
            java.util.Iterator v11_5 = ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) new com.google.gson.Gson().fromJson(p11.getContent(), com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity));
            if (v11_5 != null) {
                String v0_28 = v11_5.getLabel();
                if (v0_28 == null) {
                    v0_28 = "";
                }
                String v0_29 = this.b(v0_28);
                com.yunke.helper.ui.materialHome.view.MaterialNewsFileRightGroupView v2_19 = ((String) v0_29.component1());
                String v0_31 = ((String) v0_29.component2());
                String v3_11 = new StringBuilder();
                v3_11.append("微信下，超过<span style=\'color:#1677FF;\'>");
                v3_11.append(v2_19);
                v3_11.append("</span>");
                v3_11.append(v0_31);
                v3_11.append("未回复的好友发送了客户唤醒消息");
                String v0_33 = v3_11.toString();
                com.yunke.helper.ui.materialHome.view.MaterialNewsFileRightGroupView v2_22 = v11_5.getFriendName();
                String v3_14 = new StringBuilder();
                v3_14.append("数智员工对<font color=\'#1677FF\'>");
                v3_14.append(v2_22);
                v3_14.append("</font>");
                v3_14.append(v0_33);
                p10.setText(2131365856, android.text.Html.fromHtml(v3_14.toString(), 0));
                android.widget.LinearLayout v10_2 = ((android.widget.LinearLayout) p10.getView(2131364175));
                com.yunke.util.j.a("model=======", String.valueOf(v11_5.getMsgList()));
                v10_2.removeAllViews();
                java.util.Iterator v11_2 = v11_5.getMsgList().iterator();
                while (v11_2.hasNext()) {
                    String v0_8 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v11_2.next());
                    com.yunke.helper.ui.materialHome.view.MaterialNewsFileRightGroupView v2_2 = v0_8.getType();
                    if (v2_2 != null) {
                        switch (v2_2.hashCode()) {
                            case 49:
                                if (v2_2.equals("1")) {
                                    com.yunke.helper.ui.materialHome.view.MaterialNewsFileRightGroupView v2_12 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                                    String v0_21 = v0_8.getContent();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_21, "text.content");
                                    v2_12.updateView("", v0_21);
                                    v10_2.addView(v2_12);
                                }
                                break;
                            case 50:
                                if (v2_2.equals("2")) {
                                    String v0_19 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                                    v0_19.updateView("", "图片内容，已微信实际发送为准");
                                    v10_2.addView(v0_19);
                                }
                                break;
                            case 51:
                                if (v2_2.equals("3")) {
                                    String v0_15 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                                    v0_15.updateView("", "视频内容，已微信实际发送为准");
                                    v10_2.addView(v0_15);
                                }
                                break;
                            case 52:
                            default:
                                break;
                            case 53:
                                if (v2_2.equals("5")) {
                                    com.yunke.helper.ui.materialHome.view.MaterialNewsFileRightGroupView v2_5 = new com.yunke.helper.ui.materialHome.view.MaterialNewsFileRightGroupView(this.getContext());
                                    String v3_3 = v0_8.getContent();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "text.content");
                                    if (!kotlin.text.StringsKt.contains$default(v3_3, "http", 0, 2, 0)) {
                                        String v0_10 = v0_8.getFileName();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "text.fileName");
                                        v2_5.setFileView(v0_10);
                                    } else {
                                        String v3_6 = v0_8.getContent();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "text.content");
                                        String v0_11 = v0_8.getDesc();
                                        if (v0_11 != null) {
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "text.desc ?: \"\"");
                                        } else {
                                            v0_11 = "";
                                        }
                                        v2_5.setNetworkFiles(v3_6, v0_11);
                                    }
                                    v10_2.addView(v2_5);
                                }
                                break;
                        }
                    }
                }
            }
        }
        return;
    }

    public final kotlin.Pair b(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "condition");
        Object v0_3 = new kotlin.jvm.internal.Ref$ObjectRef();
        String v1_2 = "";
        v0_3.element = "";
        String v2_1 = com.blankj.utilcode.util.n0.w(p5, "value");
        if (v2_1 != null) {
            boolean v5_1 = com.blankj.utilcode.util.n0.w(p5, "unit");
            String v1_1 = "个小时";
            if (v5_1) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "getString(condition, \"unit\")");
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_1, "1")) {
                    v1_1 = "天";
                }
            }
            v0_3.element = v1_1;
            v1_2 = v2_1;
        }
        return new kotlin.Pair(v1_2, v0_3.element);
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p2));
        return;
    }

    public int getItemViewType()
    {
        return 8;
    }

    public int getLayoutId()
    {
        return 2131559533;
    }
}
