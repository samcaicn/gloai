package com.yunke.home.model.response;
public final class TtsConfigResponse {
    private final String data;

    public TtsConfigResponse(String p1)
    {
        this.data = p1;
        return;
    }

    public static synthetic com.yunke.home.model.response.TtsConfigResponse copy$default(com.yunke.home.model.response.TtsConfigResponse p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.data;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.data;
    }

    public final com.yunke.home.model.response.TtsConfigResponse copy(String p1)
    {
        this = new com.yunke.home.model.response.TtsConfigResponse;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.model.response.TtsConfigResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.home.model.response.TtsConfigResponse) p4).data)) {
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

    public final String getData()
    {
        return this.data;
    }

    public int hashCode()
    {
        int v0_1 = this.data;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        String v2_1 = this.data;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("TtsConfigResponse(data=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
