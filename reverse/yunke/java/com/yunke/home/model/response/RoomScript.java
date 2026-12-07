package com.yunke.home.model.response;
public final class RoomScript {
    private final String content;
    private final int page;
    private final String roomId;
    private final String speakerId;

    public RoomScript(String p2, String p3, String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        this.roomId = p2;
        this.speakerId = p3;
        this.content = p4;
        this.page = p5;
        return;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final int getPage()
    {
        return this.page;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }

    public final String getSpeakerId()
    {
        return this.speakerId;
    }
}
