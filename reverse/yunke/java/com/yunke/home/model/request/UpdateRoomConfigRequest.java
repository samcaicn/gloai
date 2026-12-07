package com.yunke.home.model.request;
public final class UpdateRoomConfigRequest {
    private final java.util.Map roomConfigMap;
    private final String roomId;

    public UpdateRoomConfigRequest(String p2, java.util.Map p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "roomConfigMap");
        this.roomId = p2;
        this.roomConfigMap = p3;
        return;
    }

    public final java.util.Map getRoomConfigMap()
    {
        return this.roomConfigMap;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }
}
