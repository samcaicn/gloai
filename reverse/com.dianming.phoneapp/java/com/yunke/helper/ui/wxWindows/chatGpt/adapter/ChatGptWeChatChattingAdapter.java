package com.yunke.helper.ui.wxWindows.chatGpt.adapter;
public final class ChatGptWeChatChattingAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter {
    public static final int $stable = 0;
    public static final com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptWeChatChattingAdapter$Companion Companion = None;
    public static final int GPT_FRIEND_CHATTING = 1;
    public static final int GPT_MY_CHATTING = 2;

    static ChatGptWeChatChattingAdapter()
    {
        com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptWeChatChattingAdapter.Companion = new com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptWeChatChattingAdapter$Companion(0);
        return;
    }

    public ChatGptWeChatChattingAdapter()
    {
        super(0, 1, 0);
        super.addItemProvider(new com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider.GptWeChatMyChattingProvider());
        super.addItemProvider(new com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider.GptWeChatCustomChattingProvider());
        return;
    }

    protected int getItemType(java.util.List p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "data");
        com.yunke.util.LogUtils.a.c(com.yunke.util.GsonUtils.a.d(p4.get(p5)));
        if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.gpt.GptChatHistoryEntity) p4.get(p5)).getRole(), "user")) {
            return 1;
        } else {
            return 2;
        }
    }
}
