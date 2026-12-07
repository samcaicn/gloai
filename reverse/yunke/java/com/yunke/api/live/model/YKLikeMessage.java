package com.yunke.api.live.model;
public final class YKLikeMessage extends com.yunke.api.live.model.BaseMessageNano {
    private final long totalLike;

    public YKLikeMessage()
    {
        this(0, 1, 0);
        return;
    }

    public YKLikeMessage(long p1)
    {
        this.totalLike = p1;
        return;
    }

    public synthetic YKLikeMessage(long p1, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        this(p1);
        return;
    }

    public final long getTotalLike()
    {
        return this.totalLike;
    }

    public String toString()
    {
        String v0_0 = this.isAnchor();
        String v1 = this.getUserName();
        String v2 = this.getUserId();
        long v3 = this.totalLike;
        String v6_2 = new StringBuilder;
        v6_2();
        v6_2.append("YKLikeMessage(isAnchor=");
        v6_2.append(v0_0);
        v6_2.append(", userName=");
        v6_2.append(v1);
        v6_2.append(", userId=");
        v6_2.append(v2);
        v6_2.append(", totalLike=");
        v6_2.append(v3);
        v6_2.append(")");
        return v6_2.toString();
    }
}
