package com.yunke.live.model.response;
final class ChatResponseKt$extractAssistantText$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.live.model.response.ChatResponseKt$extractAssistantText$3 INSTANCE;

    static ChatResponseKt$extractAssistantText$3()
    {
        com.yunke.live.model.response.ChatResponseKt$extractAssistantText$3.INSTANCE = new com.yunke.live.model.response.ChatResponseKt$extractAssistantText$3();
        return;
    }

    public ChatResponseKt$extractAssistantText$3()
    {
        super(1);
        return;
    }

    public final Boolean invoke(com.yunke.live.model.response.ChatOutputContent p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "it");
        return Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(p1.getType(), "output_text"));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.live.model.response.ChatOutputContent) p1));
    }
}
