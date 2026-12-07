package com.yunke.helper.ui.materialHome.aiWork.adapter;
public final class AiCustomerProfileAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AiCustomerProfileAdapter()
    {
        return;
    }

    public AiCustomerProfileAdapter()
    {
        super(2131559519, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p20, com.yunke.common.net.entity.CustomerProfileInfoEntity p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "item");
        String v0_1 = p21.getCusWxNickName();
        String v3 = "";
        if (v0_1 == null) {
            v0_1 = "";
        }
        p20.setText(2131365595, v0_1);
        String v0_4 = p21.getCusWxRegion();
        if (v0_4 == null) {
            v0_4 = "";
        }
        p20.setText(2131365054, v0_4);
        String v0_7 = p21.getProfileTime();
        if (v0_7 == null) {
            v0_7 = "";
        }
        p20.setText(2131366034, v0_7);
        String v0_9 = Integer.valueOf(p21.getProfileNum());
        java.util.Iterator v4_8 = new StringBuilder();
        v4_8.append("画像历史分析-");
        v4_8.append(v0_9);
        v4_8.append("次");
        p20.setText(2131365225, v4_8.toString());
        int v5_1 = p21.getCusWxLabel();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "item.cusWxLabel");
        String v0_14 = kotlin.text.StringsKt.replace$default(v5_1, "，", "；", 0, 4, 0);
        if (v0_14 == null) {
            v0_14 = "";
        }
        java.util.Iterator v4_11 = new StringBuilder();
        v4_11.append("     ");
        v4_11.append(v0_14);
        p20.setText(2131365446, v4_11.toString());
        String v0_18 = ((android.widget.LinearLayout) p20.getView(2131363998));
        v0_18.removeAllViews();
        if (android.text.TextUtils.isEmpty(p21.getCusWxProfile())) {
            com.chad.library.adapter.base.viewholder.BaseViewHolder vtmp23 = p20.setText(2131365790, "");
            return;
        } else {
            new java.util.ArrayList();
            try {
                java.util.Iterator v4_17 = new com.google.gson.Gson();
                String v6_7 = p21.getCusWxProfile();
            } catch (String v0_3) {
                java.util.Iterator v4_2 = v0_3.getMessage();
                String v6_5 = new StringBuilder();
                v6_5.append("---00--");
                v6_5.append(v4_2);
                com.yunke.util.j.d(v6_5.toString());
                com.yunke.util.LogUtils.a.c(v0_3.getMessage());
                String v0_6 = p21.getCusWxProfile();
                if (v0_6 != null) {
                    v3 = v0_6;
                }
                p20.setText(2131365790, v3);
                return;
            }
            if (v6_7 == null) {
                v6_7 = "";
            }
            java.util.Iterator v4_18 = v4_17.fromJson(this.correctionJson(v6_7), new com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileAdapter$convert$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_18, "Gson().fromJson<ArrayLis…{}.type\n                )");
            java.util.Iterator v4_19 = ((java.util.ArrayList) v4_18);
            if (v4_19.isEmpty()) {
                String v0_2 = p21.getCusWxProfile();
                if (v0_2 == null) {
                    v0_2 = "";
                }
                p20.setText(2131365790, v0_2);
                return;
            } else {
                java.util.Iterator v4_0 = v4_19.iterator();
                while (v4_0.hasNext()) {
                    String v6_2 = ((com.yunke.helper.entity.AiCustomerProfileResultData) v4_0.next());
                    com.yunke.helper.ui.materialHome.aiWork.view.AiCustomerProfileResultView v8_1 = new com.yunke.helper.ui.materialHome.aiWork.view.AiCustomerProfileResultView(this.getContext());
                    String v9_1 = v6_2.getTitle();
                    if (v9_1 == null) {
                        v9_1 = "";
                    }
                    v8_1.b(v9_1, kotlin.collections.CollectionsKt.joinToString$default(v6_2.getContent(), "\n", 0, 0, 0, 0, 0, 62, 0));
                    v0_18.addView(v8_1);
                }
                p20.setText(2131365790, "");
                return;
            }
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.CustomerProfileInfoEntity) p2));
        return;
    }

    public final String correctionJson(String p8)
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
}
