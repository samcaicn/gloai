package com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider;
public final class GptChattingErrorProFile extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static GptChattingErrorProFile()
    {
        return;
    }

    public GptChattingErrorProFile()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.common.net.entity.gpt.GptChattingResultEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        p3.setText(2131365517, "分析失败：");
        p3.setText(2131365790, "服务器繁忙，请重新提问");
        p3.setTextColor(2131365790, this.getContext().getResources().getColor(2131099807));
        p3.setImageResource(2131363459, 2131232227);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 4;
    }

    public int getLayoutId()
    {
        return 2131559590;
    }
}
