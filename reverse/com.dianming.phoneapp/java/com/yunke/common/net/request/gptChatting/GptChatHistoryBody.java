package com.yunke.common.net.request.gptChatting;
public final class GptChatHistoryBody implements com.yunke.common.net.request.Body {
    private final String yxzChatRecordId;

    public GptChatHistoryBody(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "yxzChatRecordId");
        this.yxzChatRecordId = p2;
        return;
    }

    public final String getYxzChatRecordId()
    {
        return this.yxzChatRecordId;
    }
}
