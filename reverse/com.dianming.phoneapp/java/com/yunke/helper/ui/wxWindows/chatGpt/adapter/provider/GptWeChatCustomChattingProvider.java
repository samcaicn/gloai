package com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider;
public final class GptWeChatCustomChattingProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static GptWeChatCustomChattingProvider()
    {
        return;
    }

    public GptWeChatCustomChattingProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.common.net.entity.gpt.GptChatHistoryEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        p2.setText(2131365606, p3.getContent());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.gpt.GptChatHistoryEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 1;
    }

    public int getLayoutId()
    {
        return 2131559668;
    }
}
