package com.yunke.home.model.response;
public final class ReplayConfig {
    private final String reply;

    public ReplayConfig(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "reply");
        this.reply = p2;
        return;
    }

    public static synthetic com.yunke.home.model.response.ReplayConfig copy$default(com.yunke.home.model.response.ReplayConfig p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.reply;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.reply;
    }

    public final com.yunke.home.model.response.ReplayConfig copy(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "reply");
        com.yunke.home.model.response.ReplayConfig v0_1 = new com.yunke.home.model.response.ReplayConfig;
        v0_1(p1);
        return v0_1;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.model.response.ReplayConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.reply, ((com.yunke.home.model.response.ReplayConfig) p4).reply)) {
                    return 1;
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

    public final String getReply()
    {
        return this.reply;
    }

    public int hashCode()
    {
        return this.reply.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.reply;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("ReplayConfig(reply=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
