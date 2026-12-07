package com.yunke.home.model.request;
public final class AddRoomInfo {
    private final String id;
    private final String name;
    private final String platform;
    private final String thumbnail;

    public AddRoomInfo(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "platform");
        this.id = p2;
        this.name = p3;
        this.platform = p4;
        this.thumbnail = p5;
        return;
    }

    public synthetic AddRoomInfo(String p1, String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p1 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final String getThumbnail()
    {
        return this.thumbnail;
    }
}
