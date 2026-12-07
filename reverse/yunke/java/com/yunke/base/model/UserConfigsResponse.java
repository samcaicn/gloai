package com.yunke.base.model;
public final class UserConfigsResponse {
    private final java.util.List configs;

    public UserConfigsResponse()
    {
        this(0, 1, 0);
        return;
    }

    public UserConfigsResponse(java.util.List p1)
    {
        this.configs = p1;
        return;
    }

    public synthetic UserConfigsResponse(java.util.List p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.base.model.UserConfigsResponse copy$default(com.yunke.base.model.UserConfigsResponse p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.configs;
        }
        return p0.copy(p1);
    }

    public final java.util.List component1()
    {
        return this.configs;
    }

    public final com.yunke.base.model.UserConfigsResponse copy(java.util.List p1)
    {
        this = new com.yunke.base.model.UserConfigsResponse;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.base.model.UserConfigsResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.configs, ((com.yunke.base.model.UserConfigsResponse) p4).configs)) {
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

    public final java.util.List getConfigs()
    {
        return this.configs;
    }

    public int hashCode()
    {
        int v0_1 = this.configs;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        String v2_1 = this.configs;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("UserConfigsResponse(configs=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
