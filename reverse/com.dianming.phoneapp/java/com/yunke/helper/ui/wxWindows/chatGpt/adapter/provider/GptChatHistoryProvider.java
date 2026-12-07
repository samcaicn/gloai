package com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider;
public final class GptChatHistoryProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static GptChatHistoryProvider()
    {
        return;
    }

    public GptChatHistoryProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.common.net.entity.gpt.GptChattingResultEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        p3.setText(2131365517, p4.getCreateTime());
        p3.setImageResource(2131363459, 2131232222);
        p3.setText(2131365790, "点击查看聊天记录");
        p3.setTextColor(2131365790, androidx.core.content.ContextCompat.getColor(this.getContext(), 2131099766));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 2;
    }

    public int getLayoutId()
    {
        return 2131559590;
    }
}
