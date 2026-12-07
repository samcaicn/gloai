package com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider;
public final class GptChattingCustomerProFile extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static GptChattingCustomerProFile()
    {
        return;
    }

    public GptChattingCustomerProFile()
    {
        return;
    }

    public static synthetic void a(androidx.constraintlayout.widget.ConstraintLayout p0, androidx.constraintlayout.widget.ConstraintLayout p1, android.view.View p2)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider.GptChattingCustomerProFile.c(p0, p1, p2);
        return;
    }

    private static final void c(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$linearLayout");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$clFillBtn");
        androidx.constraintlayout.widget.ConstraintLayout$LayoutParams v3_2 = p1.getLayoutParams();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        androidx.constraintlayout.widget.ConstraintLayout$LayoutParams v3_3 = ((androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) v3_2);
        v3_3.height = -2;
        p1.setLayoutParams(v3_3);
        p2.setVisibility(8);
        return;
    }

    public void b(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.common.net.entity.gpt.GptChattingResultEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider.a v0_7 = ((android.widget.LinearLayout) p4.getView(2131363977));
        v0_7.removeAllViews();
        p4.setText(2131365517, "已经为你生成分析结果：");
        this.e(v0_7, p5.getReply());
        androidx.constraintlayout.widget.ConstraintLayout v4_2 = ((androidx.constraintlayout.widget.ConstraintLayout) p4.getView(2131362378));
        v4_2.setOnClickListener(new com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider.a(((androidx.constraintlayout.widget.ConstraintLayout) p4.getView(2131362377)), v4_2));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.b(p1, ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p2));
        return;
    }

    public final String d(String p8)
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

    public final void e(android.widget.LinearLayout p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "llItem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "json");
        new java.util.ArrayList();
        com.yunke.util.LogUtils v14_1 = new com.google.gson.Gson().fromJson(this.d(p14), new com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider.GptChattingCustomerProFile$setTextResult$1().getType());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_1, "Gson().fromJson<ArrayLis…}.type,\n                )");
        com.yunke.util.LogUtils v14_2 = ((java.util.ArrayList) v14_1);
        if (v14_2.isEmpty()) {
            return;
        } else {
            com.yunke.util.LogUtils v14_3 = v14_2.iterator();
            while (v14_3.hasNext()) {
                String v0_6 = ((com.yunke.helper.entity.AiCustomerProfileResultData) v14_3.next());
                com.yunke.helper.ui.materialHome.aiWork.view.AiCustomerProfileResultView v1_4 = new com.yunke.helper.ui.materialHome.aiWork.view.AiCustomerProfileResultView(this.getContext());
                String v2_1 = v0_6.getTitle();
                if (v2_1 == null) {
                    v2_1 = "";
                }
                v1_4.b(v2_1, kotlin.collections.CollectionsKt.joinToString$default(v0_6.getContent(), "\n", 0, 0, 0, 0, 0, 62, 0));
                p13.addView(v1_4);
            }
            return;
        }
    }

    public int getItemViewType()
    {
        return 3;
    }

    public int getLayoutId()
    {
        return 2131559589;
    }
}
