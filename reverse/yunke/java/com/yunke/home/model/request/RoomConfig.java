package com.yunke.home.model.request;
public final class RoomConfig {
    private final com.yunke.home.model.request.RoomInfo room;
    private final java.util.Map roomConfigMap;

    public RoomConfig(com.yunke.home.model.request.RoomInfo p2, java.util.Map p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "room");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "roomConfigMap");
        this.room = p2;
        this.roomConfigMap = p3;
        return;
    }

    public final com.yunke.home.model.request.RoomInfo getRoom()
    {
        return this.room;
    }

    public final java.util.Map getRoomConfigMap()
    {
        return this.roomConfigMap;
    }
}
