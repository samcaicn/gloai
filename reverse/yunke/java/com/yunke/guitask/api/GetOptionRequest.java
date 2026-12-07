package com.yunke.guitask.api;
public final class GetOptionRequest {
    private final String optionKey;

    public GetOptionRequest(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "optionKey");
        this.optionKey = p2;
        return;
    }

    public static synthetic com.yunke.guitask.api.GetOptionRequest copy$default(com.yunke.guitask.api.GetOptionRequest p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.optionKey;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.optionKey;
    }

    public final com.yunke.guitask.api.GetOptionRequest copy(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "optionKey");
        com.yunke.guitask.api.GetOptionRequest v0_1 = new com.yunke.guitask.api.GetOptionRequest;
        v0_1(p1);
        return v0_1;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.guitask.api.GetOptionRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.optionKey, ((com.yunke.guitask.api.GetOptionRequest) p4).optionKey)) {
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

    public final String getOptionKey()
    {
        return this.optionKey;
    }

    public int hashCode()
    {
        return this.optionKey.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.optionKey;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("GetOptionRequest(optionKey=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
