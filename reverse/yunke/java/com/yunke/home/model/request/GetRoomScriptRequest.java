package com.yunke.home.model.request;
public final class GetRoomScriptRequest {
    private final int page;
    private final String roomId;

    public GetRoomScriptRequest(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomId");
        this.roomId = p2;
        this.page = p3;
        return;
    }

    public final int getPage()
    {
        return this.page;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }
}
