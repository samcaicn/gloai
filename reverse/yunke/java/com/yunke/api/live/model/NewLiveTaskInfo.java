package com.yunke.api.live.model;
public final class NewLiveTaskInfo {
    private final java.util.List components;
    private final long duration;
    private final long end;
    private final com.yunke.api.live.model.NewRoomInfo roomInfo;
    private final long start;

    public NewLiveTaskInfo(long p2, long p4, long p6, com.yunke.api.live.model.NewRoomInfo p8, java.util.List p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "roomInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "components");
        this.start = p2;
        this.end = p4;
        this.duration = p6;
        this.roomInfo = p8;
        this.components = p9;
        return;
    }

    public final java.util.List getComponents()
    {
        return this.components;
    }

    public final long getDuration()
    {
        return this.duration;
    }

    public final long getEnd()
    {
        return this.end;
    }

    public final com.yunke.api.live.model.NewRoomInfo getRoomInfo()
    {
        return this.roomInfo;
    }

    public final long getStart()
    {
        return this.start;
    }
}
