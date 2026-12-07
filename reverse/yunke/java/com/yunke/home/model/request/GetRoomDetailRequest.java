package com.yunke.home.model.request;
public final class GetRoomDetailRequest {
    private final String roomId;

    public GetRoomDetailRequest(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomId");
        this.roomId = p2;
        return;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }
}
