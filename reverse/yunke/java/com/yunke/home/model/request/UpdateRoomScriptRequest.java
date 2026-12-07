package com.yunke.home.model.request;
public final class UpdateRoomScriptRequest {
    private final String content;
    private final int page;
    private final String roomId;
    private final String speakerId;

    public UpdateRoomScriptRequest(String p2, int p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        this.roomId = p2;
        this.page = p3;
        this.content = p4;
        this.speakerId = p5;
        return;
    }

    public synthetic UpdateRoomScriptRequest(String p1, int p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 8) != 0) {
            p4 = "test";
        }
        this(p1, p2, p3, p4);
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
