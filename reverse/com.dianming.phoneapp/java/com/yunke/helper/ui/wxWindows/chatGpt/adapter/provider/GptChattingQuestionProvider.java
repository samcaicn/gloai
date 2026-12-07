package com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider;
public final class GptChattingQuestionProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static GptChattingQuestionProvider()
    {
        return;
    }

    public GptChattingQuestionProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.common.net.entity.gpt.GptChattingResultEntity p5)
    {
        String v0_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        p4.setText(2131365517, p5.getQuestion());
        p4.setGone(2131362588, android.text.TextUtils.isEmpty(p5.getReply()));
        String v1_1 = "";
        if (!android.text.TextUtils.isEmpty(p5.getReply())) {
            v0_5 = "已经为您生成回复：";
        } else {
            v0_5 = "";
        }
        p4.setText(2131365784, v0_5);
        int v5_1 = p5.getReply();
        if (v5_1 != 0) {
            v1_1 = v5_1;
        }
        p4.setText(2131365783, v1_1);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 1;
    }

    public int getLayoutId()
    {
        return 2131559592;
    }
}
