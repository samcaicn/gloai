package com.yunke.home.model.request;
public final class UpdateRoomStatusRequest {
    private final String roomId;
    private final int status;

    public UpdateRoomStatusRequest(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomId");
        this.roomId = p2;
        this.status = p3;
        return;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }

    public final int getStatus()
    {
        return this.status;
    }
}
