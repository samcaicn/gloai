package com.yunke.home.model.response;
public final class ApiKeyResponse {
    private final String expires_at;
    private final String key;

    public ApiKeyResponse(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "expires_at");
        this.key = p2;
        this.expires_at = p3;
        return;
    }

    public static synthetic com.yunke.home.model.response.ApiKeyResponse copy$default(com.yunke.home.model.response.ApiKeyResponse p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.key;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.expires_at;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.key;
    }

    public final String component2()
    {
        return this.expires_at;
    }

    public final com.yunke.home.model.response.ApiKeyResponse copy(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "expires_at");
        com.yunke.home.model.response.ApiKeyResponse v0_2 = new com.yunke.home.model.response.ApiKeyResponse;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.ApiKeyResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.key, ((com.yunke.home.model.response.ApiKeyResponse) p5).key)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.expires_at, ((com.yunke.home.model.response.ApiKeyResponse) p5).expires_at)) {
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

    public final String getExpires_at()
    {
        return this.expires_at;
    }

    public final String getKey()
    {
        return this.key;
    }

    public int hashCode()
    {
        return ((this.key.hashCode() * 31) + this.expires_at.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.key;
        String v3_1 = this.expires_at;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ApiKeyResponse(key=");
        v1_1.append(v0_0);
        v1_1.append(", expires_at=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
