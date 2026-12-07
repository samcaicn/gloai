package com.yunke.home.model.request;
public final class RenameRoomInfoRequest {
    private final String name;
    private final String roomId;

    public RenameRoomInfoRequest(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.roomId = p2;
        this.name = p3;
        return;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }
}
