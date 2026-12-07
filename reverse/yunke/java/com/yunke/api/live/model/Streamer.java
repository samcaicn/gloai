package com.yunke.api.live.model;
public final class Streamer {
    private final String defaultRoomId;
    private final String userId;

    public Streamer(String p1, String p2)
    {
        this.defaultRoomId = p1;
        this.userId = p2;
        return;
    }

    public static synthetic com.yunke.api.live.model.Streamer copy$default(com.yunke.api.live.model.Streamer p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.defaultRoomId;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.userId;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.defaultRoomId;
    }

    public final String component2()
    {
        return this.userId;
    }

    public final com.yunke.api.live.model.Streamer copy(String p1, String p2)
    {
        this = new com.yunke.api.live.model.Streamer;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.Streamer)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.defaultRoomId, ((com.yunke.api.live.model.Streamer) p5).defaultRoomId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.api.live.model.Streamer) p5).userId)) {
                        return 1;
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getDefaultRoomId()
    {
        return this.defaultRoomId;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.defaultRoomId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2_1 = this.userId;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.defaultRoomId;
        String v3_1 = this.userId;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("Streamer(defaultRoomId=");
        v1_1.append(v0_0);
        v1_1.append(", userId=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
