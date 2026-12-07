package com.yunke.base.model.account;
public final class SessionBindResponse {
    private final String sessionId;

    public SessionBindResponse()
    {
        this(0, 1, 0);
        return;
    }

    public SessionBindResponse(String p1)
    {
        this.sessionId = p1;
        return;
    }

    public synthetic SessionBindResponse(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.base.model.account.SessionBindResponse copy$default(com.yunke.base.model.account.SessionBindResponse p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.sessionId;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.sessionId;
    }

    public final com.yunke.base.model.account.SessionBindResponse copy(String p1)
    {
        this = new com.yunke.base.model.account.SessionBindResponse;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.base.model.account.SessionBindResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sessionId, ((com.yunke.base.model.account.SessionBindResponse) p4).sessionId)) {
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

    public final String getSessionId()
    {
        return this.sessionId;
    }

    public int hashCode()
    {
        int v0_1 = this.sessionId;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        String v2_1 = this.sessionId;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("SessionBindResponse(sessionId=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
