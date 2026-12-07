package com.yunke.base.model;
public final class GetUserConfigsRequest {
    private final java.util.List keys;

    public GetUserConfigsRequest()
    {
        this(0, 1, 0);
        return;
    }

    public GetUserConfigsRequest(java.util.List p1)
    {
        this.keys = p1;
        return;
    }

    public synthetic GetUserConfigsRequest(java.util.List p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.base.model.GetUserConfigsRequest copy$default(com.yunke.base.model.GetUserConfigsRequest p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.keys;
        }
        return p0.copy(p1);
    }

    public final java.util.List component1()
    {
        return this.keys;
    }

    public final com.yunke.base.model.GetUserConfigsRequest copy(java.util.List p1)
    {
        this = new com.yunke.base.model.GetUserConfigsRequest;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.base.model.GetUserConfigsRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.keys, ((com.yunke.base.model.GetUserConfigsRequest) p4).keys)) {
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

    public final java.util.List getKeys()
    {
        return this.keys;
    }

    public int hashCode()
    {
        int v0_1 = this.keys;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        String v2_1 = this.keys;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("GetUserConfigsRequest(keys=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
