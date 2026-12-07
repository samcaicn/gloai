package com.yunke.live.model.response;
final class ChatResponseKt$extractAssistantText$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.live.model.response.ChatResponseKt$extractAssistantText$1 INSTANCE;

    static ChatResponseKt$extractAssistantText$1()
    {
        com.yunke.live.model.response.ChatResponseKt$extractAssistantText$1.INSTANCE = new com.yunke.live.model.response.ChatResponseKt$extractAssistantText$1();
        return;
    }

    public ChatResponseKt$extractAssistantText$1()
    {
        super(1);
        return;
    }

    public final Boolean invoke(com.yunke.live.model.response.ChatOutputItem p2)
    {
        Boolean v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p2.getType(), "message")) || (!kotlin.jvm.internal.Intrinsics.areEqual(p2.getRole(), "assistant"))) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        return Boolean.valueOf(v1_2);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.live.model.response.ChatOutputItem) p1));
    }
}
