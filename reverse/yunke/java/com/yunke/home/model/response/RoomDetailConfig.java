package com.yunke.home.model.response;
public final class RoomDetailConfig {
    private final String name;
    private final String platform;
    private final java.util.Map roomConfigMap;
    private final String roomId;
    private final String thumbnail;

    public RoomDetailConfig(String p2, String p3, String p4, String p5, java.util.Map p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "roomConfigMap");
        this.roomId = p2;
        this.name = p3;
        this.platform = p4;
        this.thumbnail = p5;
        this.roomConfigMap = p6;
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

    public final java.util.Map getRoomConfigMap()
    {
        return this.roomConfigMap;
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
