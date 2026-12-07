package com.yunke.live.model.response;
final class ChatResponseKt$extractAssistantText$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.live.model.response.ChatResponseKt$extractAssistantText$4 INSTANCE;

    static ChatResponseKt$extractAssistantText$4()
    {
        com.yunke.live.model.response.ChatResponseKt$extractAssistantText$4.INSTANCE = new com.yunke.live.model.response.ChatResponseKt$extractAssistantText$4();
        return;
    }

    public ChatResponseKt$extractAssistantText$4()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.live.model.response.ChatOutputContent) p1));
    }

    public final String invoke(com.yunke.live.model.response.ChatOutputContent p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "it");
        return p1.getText();
    }
}
