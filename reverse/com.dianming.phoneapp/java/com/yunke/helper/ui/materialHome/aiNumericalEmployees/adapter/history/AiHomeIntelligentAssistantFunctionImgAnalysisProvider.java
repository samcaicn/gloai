package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history;
public final class AiHomeIntelligentAssistantFunctionImgAnalysisProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static AiHomeIntelligentAssistantFunctionImgAnalysisProvider()
    {
        return;
    }

    public AiHomeIntelligentAssistantFunctionImgAnalysisProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p20, com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p21)
    {
        StringBuilder v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "items");
        String v0_36 = com.yunke.helper.utils.DateTimeFormatterUtil.a;
        String v3_0 = v0_36.m(p21.getCreateTime());
        StringBuilder v4_0 = v0_36.e();
        com.yunke.helper.ui.materialHome.aiWork.view.AiCustomerProfileResultView v8_5 = 1;
        if (v3_0 == null) {
            v4_1 = 1;
        } else {
            String v9_1 = v3_0.get(1);
            if (v9_1 != v4_0) {
                v4_1 = 0;
            } else {
                v4_1 = 1;
            }
            java.util.List v10_3 = v0_36.i(v3_0);
            String v11_1 = v0_36.f(v3_0);
            String v0_24 = v0_36.g(v3_0);
            p20.setText(2131366084, String.valueOf(v9_1));
            String v3_4 = new StringBuilder();
            v3_4.append(v10_3);
            v3_4.append("月");
            p20.setText(2131366083, v3_4.toString());
            p20.setText(2131366082, v11_1);
            p20.setText(2131366038, v0_24);
        }
        p20.setVisible(2131363614, p21.isShowFirst());
        p20.setGone(2131366084, v4_1);
        p20.setGone(2131365856, (p21.isShowFirst() ^ 1));
        p20.setGone(2131366038, (p21.isShowFirst() ^ 1));
        p20.setGone(2131364580, (p21.isShowEnd() ^ 1));
        if (!p21.isShowFirst()) {
            p20.setGone(2131362721, 1);
            p20.setGone(2131366255, 1);
        }
        String v0_46;
        if (!p21.getCustomerList().isEmpty()) {
            v0_46 = ((com.yunke.common.net.entity.CustomerProfileInfoEntity) p21.getCustomerList().get(0));
        } else {
            v0_46 = 0;
        }
        StringBuilder v4_5 = v0_46;
        if (v4_5 != null) {
            v8_5 = 0;
        }
        p20.setGone(2131362247, v8_5);
        if (v4_5 != null) {
            if (!android.text.TextUtils.isEmpty(p21.getThirdUserName())) {
                p21.getThirdUserName();
            }
            String v6_0;
            if (!android.text.TextUtils.isEmpty(p21.getTarget())) {
                v6_0 = p21.getTarget();
            } else {
                v6_0 = v4_5.getCusWxLabel();
            }
            String v0_5;
            com.yunke.helper.ui.materialHome.aiWork.view.AiCustomerProfileResultView v8_1 = (p21.getDuration() / ((long) 60));
            java.util.Iterator v2_2 = new StringBuilder();
            v2_2.append("标签发起了画像分析，用时");
            v2_2.append(v8_1);
            v2_2.append("分钟");
            java.util.Iterator v2_3 = v2_2.toString();
            com.yunke.helper.ui.materialHome.aiWork.view.AiCustomerProfileResultView v8_4 = new StringBuilder();
            v8_4.append("数智员工对<font color=\'#1677FF\'>");
            v8_4.append(v6_0);
            v8_4.append("</font>");
            v8_4.append(v2_3);
            p20.setText(2131365856, android.text.Html.fromHtml(v8_4.toString(), 0));
            if (!android.text.TextUtils.isEmpty(v4_5.getCusWxRegion())) {
                v0_5 = v4_5.getCusWxRegion();
            } else {
                v0_5 = "未知地区";
            }
            java.util.Iterator v2_4 = v4_5.getCusWxNickName();
            String v3_1 = "";
            if (v2_4 == null) {
                v2_4 = "";
            }
            p20.setText(2131365595, v2_4);
            p20.setText(2131365054, v0_5);
            String v0_7 = Integer.valueOf(v4_5.getProfileNum());
            java.util.Iterator v2_7 = new StringBuilder();
            v2_7.append("画像历史分析-");
            v2_7.append(v0_7);
            v2_7.append("次");
            p20.setText(2131365225, v2_7.toString());
            if (!android.text.TextUtils.isEmpty(v4_5.getCusWxLabel())) {
                StringBuilder v5_3 = v4_5.getCusWxLabel();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "item.cusWxLabel");
                String v0_13 = kotlin.text.StringsKt.replace$default(v5_3, "，", "；", 0, 4, 0);
                if (v0_13 == null) {
                    v0_13 = "";
                }
                StringBuilder v5_5 = new StringBuilder();
                v5_5.append("     ");
                v5_5.append(v0_13);
                p20.setText(2131365446, v5_5.toString());
            }
            p20.setGone(2131363605, android.text.TextUtils.isEmpty(v4_5.getCusWxLabel()));
            p20.setGone(2131365446, android.text.TextUtils.isEmpty(v4_5.getCusWxLabel()));
            String v0_21 = ((android.widget.LinearLayout) p20.getView(2131363998));
            v0_21.removeAllViews();
            if (android.text.TextUtils.isEmpty(v4_5.getCusWxProfile())) {
                com.chad.library.adapter.base.viewholder.BaseViewHolder vtmp90 = p20.setText(2131365790, "");
                return;
            } else {
                new java.util.ArrayList();
                try {
                    java.util.Iterator v2_14 = new com.google.gson.Gson();
                    String v6_4 = v4_5.getCusWxProfile();
                } catch (String v0_22) {
                    java.util.Iterator v2_18 = v0_22.getMessage();
                    String v6_13 = new StringBuilder();
                    v6_13.append("---00--");
                    v6_13.append(v2_18);
                    com.yunke.util.j.d(v6_13.toString());
                    com.yunke.util.LogUtils.a.c(v0_22.getMessage());
                    String v0_26 = v4_5.getCusWxProfile();
                    if (v0_26 != null) {
                        v3_1 = v0_26;
                    }
                    p20.setText(2131365790, v3_1);
                    return;
                }
                if (v6_4 == null) {
                    v6_4 = "";
                }
                java.util.Iterator v2_15 = v2_14.fromJson(this.b(v6_4), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionImgAnalysisProvider$convert$1().getType());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_15, "Gson().fromJson<ArrayLis…pe,\n                    )");
                java.util.Iterator v2_16 = ((java.util.ArrayList) v2_15);
                if (v2_16.isEmpty()) {
                    String v0_23 = v4_5.getCusWxProfile();
                    if (v0_23 == null) {
                        v0_23 = "";
                    }
                    p20.setText(2131365790, v0_23);
                    return;
                } else {
                    java.util.Iterator v2_17 = v2_16.iterator();
                    while (v2_17.hasNext()) {
                        String v6_10 = ((com.yunke.helper.entity.AiCustomerProfileResultData) v2_17.next());
                        com.yunke.helper.ui.materialHome.aiWork.view.AiCustomerProfileResultView v8_11 = new com.yunke.helper.ui.materialHome.aiWork.view.AiCustomerProfileResultView(this.getContext());
                        String v9_3 = v6_10.getTitle();
                        if (v9_3 == null) {
                            v9_3 = "";
                        }
                        v8_11.b(v9_3, kotlin.collections.CollectionsKt.joinToString$default(v6_10.getContent(), "\n", 0, 0, 0, 0, 0, 62, 0));
                        v0_21.addView(v8_11);
                    }
                    p20.setText(2131365790, "");
                    return;
                }
            }
        } else {
            java.util.Iterator v2_21 = p21.getTarget();
            StringBuilder v4_3 = new StringBuilder();
            v4_3.append("数智员工对<font color=\'#1677FF\'>");
            v4_3.append(v2_21);
            v4_3.append("</font>");
            v4_3.append("标签执行了客户画像分析，本次没有可分析内容");
            p20.setText(2131365856, android.text.Html.fromHtml(v4_3.toString(), 0));
            return;
        }
    }

    public final String b(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "json");
        String v8_3 = kotlin.text.StringsKt.indexOf$default(p8, 91, 0, 0, 6, 0);
        int v1_1 = kotlin.text.StringsKt.lastIndexOf$default(p8, 93, 0, 0, 6, 0);
        if ((v8_3 == -1) || ((v1_1 == -1) || (v8_3 >= v1_1))) {
            return "[]";
        } else {
            String v8_2 = p8.substring(v8_3, (v1_1 + 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "this as java.lang.String…ing(startIndex, endIndex)");
            return v8_2;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p2));
        return;
    }

    public int getItemViewType()
    {
        return 1;
    }

    public int getLayoutId()
    {
        return 2131559530;
    }
}
