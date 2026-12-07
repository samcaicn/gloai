package com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider;
public final class GptChattingResultProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static GptChattingResultProvider()
    {
        return;
    }

    public GptChattingResultProvider()
    {
        return;
    }

    public final void a(android.widget.LinearLayout p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "llItem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        if (!android.text.TextUtils.isEmpty(p4)) {
            com.yunke.helper.ui.wxWindows.chatGpt.view.ChatGptCardItemView v0_1 = new com.yunke.helper.ui.wxWindows.chatGpt.view.ChatGptCardItemView(this.getContext(), p4);
            v0_1.setOnCardItemClickListener(new com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider.GptChattingResultProvider$addCardItemViewToLayout$1(this));
            p3.addView(v0_1);
        }
        return;
    }

    public void b(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.common.net.entity.gpt.GptChattingResultEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        android.widget.LinearLayout v0_4 = ((android.widget.LinearLayout) p5.getView(2131363977));
        v0_4.removeAllViews();
        if (p6.getQuestionType() != 17) {
            p5.setText(2131365517, "已经为你生成分析结果：");
            v0_4.addView(new com.yunke.helper.ui.wxWindows.chatGpt.view.ChatGptContentItemView(this.getContext(), p6.getReply()));
            return;
        } else {
            p5.setText(2131365517, "为了帮助您更好的跟客户沟通，我根据这段聊天对话帮您写了3条沟通话术，点击复制即可将文本复制到对话输入框哦：");
            if (!android.text.TextUtils.isEmpty(p6.getReply())) {
                String v5_6 = new org.json.JSONObject(p6.getReply());
                String v6_4 = v5_6.getString("content1");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "jsonObject.getString(\"content1\")");
                this.a(v0_4, v6_4);
                String v6_6 = v5_6.getString("content2");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "jsonObject.getString(\"content2\")");
                this.a(v0_4, v6_6);
                String v5_7 = v5_6.getString("content3");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "jsonObject.getString(\"content3\")");
                this.a(v0_4, v5_7);
            }
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.b(p1, ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 0;
    }

    public int getLayoutId()
    {
        return 2131559593;
    }
}
