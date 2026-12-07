package com.yunke.repository.model;
public final class MsgChannelDetail {
    private final String channel;
    private final int msgCount;
    private final Integer personCount;

    public MsgChannelDetail()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public MsgChannelDetail(String p2, int p3, Integer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "channel");
        this.channel = p2;
        this.msgCount = p3;
        this.personCount = p4;
        return;
    }

    public synthetic MsgChannelDetail(String p1, int p2, Integer p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = "";
        }
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.repository.model.MsgChannelDetail copy$default(com.yunke.repository.model.MsgChannelDetail p0, String p1, int p2, Integer p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.channel;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.msgCount;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.personCount;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.channel;
    }

    public final int component2()
    {
        return this.msgCount;
    }

    public final Integer component3()
    {
        return this.personCount;
    }

    public final com.yunke.repository.model.MsgChannelDetail copy(String p2, int p3, Integer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "channel");
        return new com.yunke.repository.model.MsgChannelDetail(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.MsgChannelDetail)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.channel, ((com.yunke.repository.model.MsgChannelDetail) p5).channel)) {
                    if (this.msgCount == ((com.yunke.repository.model.MsgChannelDetail) p5).msgCount) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.personCount, ((com.yunke.repository.model.MsgChannelDetail) p5).personCount)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getChannel()
    {
        return this.channel;
    }

    public final int getMsgCount()
    {
        return this.msgCount;
    }

    public final Integer getPersonCount()
    {
        return this.personCount;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_5 = (((this.channel.hashCode() * 31) + Integer.hashCode(this.msgCount)) * 31);
        int v1_3 = this.personCount;
        if (v1_3 != 0) {
            v1_0 = v1_3.hashCode();
        } else {
            v1_0 = 0;
        }
        return (v0_5 + v1_0);
    }

    public String toString()
    {
        String v0_0 = this.channel;
        int v1 = this.msgCount;
        Integer v2 = this.personCount;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("MsgChannelDetail(channel=");
        v3_1.append(v0_0);
        v3_1.append(", msgCount=");
        v3_1.append(v1);
        v3_1.append(", personCount=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
