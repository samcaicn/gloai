package com.yunke.helper.ui.wxWindows.chatGpt.adapter;
public final class ChatGptWindowChattingAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable = 0;
    public static final int CHATTING_CHAT_HISTORY = 2;
    public static final int CHATTING_CUSTOMER_PROFILE = 3;
    public static final int CHATTING_ERROR = 4;
    public static final int CHATTING_QUESTION = 1;
    public static final int CHATTING_RESULT;
    public static final com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptWindowChattingAdapter$Companion Companion;

    static ChatGptWindowChattingAdapter()
    {
        com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptWindowChattingAdapter.Companion = new com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptWindowChattingAdapter$Companion(0);
        return;
    }

    public ChatGptWindowChattingAdapter()
    {
        super(0, 1, 0);
        super.addItemProvider(new com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider.GptChattingResultProvider());
        super.addItemProvider(new com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider.GptChattingQuestionProvider());
        super.addItemProvider(new com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider.GptChatHistoryProvider());
        super.addItemProvider(new com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider.GptChattingCustomerProFile());
        super.addItemProvider(new com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider.GptChattingErrorProFile());
        return;
    }

    protected int getItemType(java.util.List p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        if (((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p3.get(p4)).getStatus() != 2) {
            switch (((com.yunke.common.net.entity.gpt.GptChattingResultEntity) p3.get(p4)).getQuestionType()) {
                case 16:
                case 17:
                case 18:
                    return 0;
                case 19:
                    return 3;
                case 20:
                    return 1;
                default:
                    return 2;
            }
        } else {
            return 4;
        }
    }
}
