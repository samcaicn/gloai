package com.yunke.helper.ui.materialHome.aiWork.adapter;
public final class AiCustomerProfileHistoryAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AiCustomerProfileHistoryAdapter()
    {
        return;
    }

    public AiCustomerProfileHistoryAdapter()
    {
        super(2131559520, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p20, com.yunke.common.net.entity.CustomerProfileHistoryEntity p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "item");
        p20.setGone(2131366034, android.text.TextUtils.isEmpty(p21.getCreateTime()));
        String v0_1 = p21.getCreateTime();
        if (v0_1 == null) {
            v0_1 = "";
        }
        p20.setText(2131366034, v0_1);
        String v0_4 = ((android.widget.LinearLayout) p20.getView(2131363998));
        v0_4.removeAllViews();
        if (android.text.TextUtils.isEmpty(p21.getReply())) {
            com.chad.library.adapter.base.viewholder.BaseViewHolder vtmp9 = p20.setText(2131365790, "");
            return;
        } else {
            new java.util.ArrayList();
            try {
                java.util.Iterator v3_5 = new com.google.gson.Gson();
                String v6_0 = p21.getReply();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_0, "item.reply");
            } catch (String v0_6) {
                com.yunke.util.LogUtils.a.c(v0_6.getMessage());
                p20.setText(2131365790, p21.getReply());
                return;
            }
            java.util.Iterator v3_6 = v3_5.fromJson(this.correctionJson(v6_0), new com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileHistoryAdapter$convert$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "Gson().fromJson<ArrayLis…{}.type\n                )");
            java.util.Iterator v3_7 = ((java.util.ArrayList) v3_6);
            if (v3_7.isEmpty()) {
                p20.setText(2131365790, p21.getReply());
                return;
            } else {
                java.util.Iterator v3_8 = v3_7.iterator();
                while (v3_8.hasNext()) {
                    String v6_6 = ((com.yunke.helper.entity.AiCustomerProfileResultData) v3_8.next());
                    com.yunke.helper.ui.materialHome.aiWork.view.AiCustomerProfileResultView v8_4 = new com.yunke.helper.ui.materialHome.aiWork.view.AiCustomerProfileResultView(this.getContext());
                    String v9_1 = v6_6.getTitle();
                    if (v9_1 == null) {
                        v9_1 = "";
                    }
                    v8_4.b(v9_1, kotlin.collections.CollectionsKt.joinToString$default(v6_6.getContent(), "\n", 0, 0, 0, 0, 0, 62, 0));
                    v0_4.addView(v8_4);
                }
                p20.setText(2131365790, "");
                return;
            }
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.CustomerProfileHistoryEntity) p2));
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
