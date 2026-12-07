package com.yunke.api.live.model;
public final class YKEnterRoomMessage extends com.yunke.api.live.model.BaseMessageNano {
    private final long watchCount;

    public YKEnterRoomMessage()
    {
        this(0, 1, 0);
        return;
    }

    public YKEnterRoomMessage(long p1)
    {
        this.watchCount = p1;
        return;
    }

    public synthetic YKEnterRoomMessage(long p1, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        this(p1);
        return;
    }

    public final long getWatchCount()
    {
        return this.watchCount;
    }

    public String toString()
    {
        String v0_0 = this.isAnchor();
        String v1 = this.getUserName();
        String v2 = this.getUserId();
        long v3 = this.watchCount;
        String v6_2 = new StringBuilder;
        v6_2();
        v6_2.append("YKEnterRoomMessage(isAnchor=");
        v6_2.append(v0_0);
        v6_2.append(", userName=");
        v6_2.append(v1);
        v6_2.append(", userId=");
        v6_2.append(v2);
        v6_2.append(", watchCount=");
        v6_2.append(v3);
        v6_2.append(")");
        return v6_2.toString();
    }
}
