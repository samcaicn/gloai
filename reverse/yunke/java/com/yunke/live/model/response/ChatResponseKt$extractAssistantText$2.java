package com.yunke.live.model.response;
final class ChatResponseKt$extractAssistantText$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.live.model.response.ChatResponseKt$extractAssistantText$2 INSTANCE;

    static ChatResponseKt$extractAssistantText$2()
    {
        com.yunke.live.model.response.ChatResponseKt$extractAssistantText$2.INSTANCE = new com.yunke.live.model.response.ChatResponseKt$extractAssistantText$2();
        return;
    }

    public ChatResponseKt$extractAssistantText$2()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.live.model.response.ChatOutputItem) p1));
    }

    public final kotlin.sequences.h invoke(com.yunke.live.model.response.ChatOutputItem p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "it");
        kotlin.sequences.h v0_1 = p1.getContent();
        if (v0_1 == null) {
            v0_1 = kotlin.collections.o.j();
        }
        return kotlin.collections.CollectionsKt___CollectionsKt.R(v0_1);
    }
}
