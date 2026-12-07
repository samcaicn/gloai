package com.yunke.api.live.model;
public final class NewRoomInfo {
    private final String name;
    private final com.yunke.api.live.model.LivePlatform platform;
    private final String roomId;
    private final String thumbnail;

    public NewRoomInfo(String p2, String p3, com.yunke.api.live.model.LivePlatform p4, String p5)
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

    public final com.yunke.api.live.model.LivePlatform getPlatform()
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
