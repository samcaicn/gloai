package com.yunke.home.model.request;
public final class UpdateRoomInfoRequest {
    private final String name;
    private final String platform;
    private final String roomId;
    private final String thumbnail;

    public UpdateRoomInfoRequest(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "platform");
        this.roomId = p2;
        this.name = p3;
        this.platform = p4;
        this.thumbnail = p5;
        return;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }

    public final String getThumbnail()
    {
        return this.thumbnail;
    }
}
